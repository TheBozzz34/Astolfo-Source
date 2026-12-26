package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class CommandSpreadPlayers extends CommandBase {
   @Override
   public String getCommandName() {
      return "spreadplayers";
   }

   @Override
   public int getRequiredPermissionLevel() {
      return 2;
   }

   @Override
   public String getCommandUsage(ICommandSender sender) {
      return "commands.spreadplayers.usage";
   }

   @Override
   public void processCommand(ICommandSender sender, String[] args) throws CommandException {
      if (args.length < 6) {
         throw new WrongUsageException("commands.spreadplayers.usage");
      }

      int i = 0;
      BlockPos blockPos = sender.getPosition();
      double d = parseDouble(blockPos.getX(), args[i++], true);
      double e = parseDouble(blockPos.getZ(), args[i++], true);
      double d2 = parseDouble(args[i++], 0.0);
      double d3 = parseDouble(args[i++], d2 + 1.0);
      boolean bl = parseBoolean(args[i++]);
      ArrayList arrayList = Lists.newArrayList();

      while (i < args.length) {
         String string = args[i++];
         if (PlayerSelector.hasArguments(string)) {
            List list = PlayerSelector.matchEntities(sender, string, Entity.class);
            if (list.size() == 0) {
               throw new EntityNotFoundException();
            }

            arrayList.addAll(list);
         } else {
            EntityPlayerMP entityPlayerMP = MinecraftServer.getServer().getConfigurationManager().getPlayerByUsername(string);
            if (entityPlayerMP == null) {
               throw new PlayerNotFoundException();
            }

            arrayList.add(entityPlayerMP);
         }
      }

      sender.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, arrayList.size());
      if (arrayList.isEmpty()) {
         throw new EntityNotFoundException();
      }

      sender.addChatMessage(
         new ChatComponentTranslation("commands.spreadplayers.spreading." + (bl ? "teams" : "players"), arrayList.size(), d3, d, e, d2)
      );
      this.spread(sender, arrayList, new CommandSpreadPlayers.Position(d, e), d2, d3, ((Entity)arrayList.get(0)).worldObj, bl);
   }

   private void spread(ICommandSender iCommandSender, List<Entity> list, CommandSpreadPlayers.Position position, double d, double e, World worldIn, boolean bl) throws CommandException {
      Random random = new Random();
      double d2 = position.x - e;
      double d3 = position.z - e;
      double d4 = position.x + e;
      double d5 = position.z + e;
      CommandSpreadPlayers.Position[] positions = this.createInitialPositions(random, bl ? this.getNumberOfTeams(list) : list.size(), d2, d3, d4, d5);
      int i = this.spreadPositions(position, d, worldIn, random, d2, d3, d4, d5, positions, bl);
      double d6 = this.setPlayerPositions(list, worldIn, positions, bl);
      notifyOperators(iCommandSender, this, "commands.spreadplayers.success." + (bl ? "teams" : "players"), positions.length, position.x, position.z);
      if (positions.length > 1) {
         iCommandSender.addChatMessage(
            new ChatComponentTranslation("commands.spreadplayers.info." + (bl ? "teams" : "players"), String.format("%.2f", d6), i)
         );
      }
   }

   private int getNumberOfTeams(List<Entity> list) {
      HashSet hashSet = Sets.newHashSet();

      for (Entity entity : list) {
         if (entity instanceof EntityPlayer) {
            hashSet.add(((EntityPlayer)entity).getTeam());
         } else {
            hashSet.add((Team)null);
         }
      }

      return hashSet.size();
   }

   private int spreadPositions(
      CommandSpreadPlayers.Position position,
      double d,
      World worldIn,
      Random random2,
      double e,
      double d2,
      double d3,
      double d4,
      CommandSpreadPlayers.Position[] positions,
      boolean bl
   ) throws CommandException {
      boolean bl2 = true;
      double d5 = Float.MAX_VALUE;

      int i;
      for (i = 0; i < 10000 && bl2; i++) {
         bl2 = false;
         d5 = Float.MAX_VALUE;

         for (int j = 0; j < positions.length; j++) {
            CommandSpreadPlayers.Position position2 = positions[j];
            int k = 0;
            CommandSpreadPlayers.Position position3 = new CommandSpreadPlayers.Position();

            for (int l = 0; l < positions.length; l++) {
               if (j != l) {
                  CommandSpreadPlayers.Position position4 = positions[l];
                  double d6 = position2.dist(position4);
                  d5 = Math.min(d6, d5);
                  if (d6 < d) {
                     k++;
                     position3.x = position3.x + (position4.x - position2.x);
                     position3.z = position3.z + (position4.z - position2.z);
                  }
               }
            }

            if (k > 0) {
               position3.x /= k;
               position3.z /= k;
               double d7 = position3.getLength();
               if (d7 > 0.0) {
                  position3.normalize();
                  position2.moveAway(position3);
               } else {
                  position2.randomize(random2, e, d2, d3, d4);
               }

               bl2 = true;
            }

            if (position2.clamp(e, d2, d3, d4)) {
               bl2 = true;
            }
         }

         if (!bl2) {
            for (CommandSpreadPlayers.Position position5 : positions) {
               if (!position5.isSafe(worldIn)) {
                  position5.randomize(random2, e, d2, d3, d4);
                  bl2 = true;
               }
            }
         }
      }

      if (i >= 10000) {
         throw new CommandException(
            "commands.spreadplayers.failure." + (bl ? "teams" : "players"), positions.length, position.x, position.z, String.format("%.2f", d5)
         );
      } else {
         return i;
      }
   }

   private double setPlayerPositions(List<Entity> list, World worldIn, CommandSpreadPlayers.Position[] positions, boolean bl) {
      double d = 0.0;
      int i = 0;
      HashMap hashMap = Maps.newHashMap();

      for (int j = 0; j < list.size(); j++) {
         Entity entity = (Entity)list.get(j);
         CommandSpreadPlayers.Position position;
         if (bl) {
            Team team = entity instanceof EntityPlayer ? ((EntityPlayer)entity).getTeam() : null;
            if (!hashMap.containsKey(team)) {
               hashMap.put(team, positions[i++]);
            }

            position = (CommandSpreadPlayers.Position)hashMap.get(team);
         } else {
            position = positions[i++];
         }

         entity.setPositionAndUpdate(MathHelper.floor_double(position.x) + 0.5F, position.getSpawnY(worldIn), MathHelper.floor_double(position.z) + 0.5);
         double e = Double.MAX_VALUE;

         for (int k = 0; k < positions.length; k++) {
            if (position != positions[k]) {
               double d2 = position.dist(positions[k]);
               e = Math.min(d2, e);
            }
         }

         d += e;
      }

      return d / list.size();
   }

   private CommandSpreadPlayers.Position[] createInitialPositions(Random random2, int i, double d, double e, double d2, double d3) {
      CommandSpreadPlayers.Position[] positions = new CommandSpreadPlayers.Position[i];

      for (int j = 0; j < positions.length; j++) {
         CommandSpreadPlayers.Position position = new CommandSpreadPlayers.Position();
         position.randomize(random2, d, e, d2, d3);
         positions[j] = position;
      }

      return positions;
   }

   @Override
   public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
      return args.length >= 1 && args.length <= 2 ? getTabCompletionCoordinateXZ(args, 0, pos) : null;
   }

   public static class Position {
      public double x;
      public double z;

      public Position() {
      }

      public Position(double d, double e) {
         this.x = d;
         this.z = e;
      }

      public double dist(CommandSpreadPlayers.Position position) {
         double d = this.x - position.x;
         double e = this.z - position.z;
         return Math.sqrt(d * d + e * e);
      }

      public void normalize() {
         double d = this.getLength();
         this.x /= d;
         this.z /= d;
      }

      public float getLength() {
         return MathHelper.sqrt_double(this.x * this.x + this.z * this.z);
      }

      public void moveAway(CommandSpreadPlayers.Position position) {
         this.x = this.x - position.x;
         this.z = this.z - position.z;
      }

      public boolean clamp(double d, double e, double d2, double d3) {
         boolean bl = false;
         if (this.x < d) {
            this.x = d;
            bl = true;
         } else if (this.x > d2) {
            this.x = d2;
            bl = true;
         }

         if (this.z < e) {
            this.z = e;
            bl = true;
         } else if (this.z > d3) {
            this.z = d3;
            bl = true;
         }

         return bl;
      }

      public int getSpawnY(World worldIn) {
         BlockPos blockPos = new BlockPos(this.x, 256.0, this.z);

         while (blockPos.getY() > 0) {
            blockPos = blockPos.down();
            if (worldIn.getBlockState(blockPos).getBlock().getMaterial() != Material.air) {
               return blockPos.getY() + 1;
            }
         }

         return 257;
      }

      public boolean isSafe(World worldIn) {
         BlockPos blockPos = new BlockPos(this.x, 256.0, this.z);

         while (blockPos.getY() > 0) {
            blockPos = blockPos.down();
            Material material = worldIn.getBlockState(blockPos).getBlock().getMaterial();
            if (material != Material.air) {
               return !material.isLiquid() && material != Material.fire;
            }
         }

         return false;
      }

      public void randomize(Random random2, double d, double e, double d2, double d3) {
         this.x = MathHelper.getRandomDoubleInRange(random2, d, d2);
         this.z = MathHelper.getRandomDoubleInRange(random2, e, d3);
      }
   }
}
