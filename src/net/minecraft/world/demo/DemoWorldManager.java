package net.minecraft.world.demo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class DemoWorldManager extends ItemInWorldManager {
   private boolean displayedIntro;
   private boolean demoTimeExpired;
   private int demoEndedReminder;
   private int gameModeTicks;

   public DemoWorldManager(World worldIn) {
      super(worldIn);
   }

   @Override
   public void updateBlockRemoving() {
      super.updateBlockRemoving();
      this.gameModeTicks++;
      long l = this.theWorld.getTotalWorldTime();
      long m = l / 24000L + 1L;
      if (!this.displayedIntro && this.gameModeTicks > 20) {
         this.displayedIntro = true;
         this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 0.0F));
      }

      this.demoTimeExpired = l > 120500L;
      if (this.demoTimeExpired) {
         this.demoEndedReminder++;
      }

      if (l % 24000L == 500L) {
         if (m <= 6L) {
            this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.day." + m));
         }
      } else if (m == 1L) {
         if (l == 100L) {
            this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 101.0F));
         } else if (l == 175L) {
            this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 102.0F));
         } else if (l == 250L) {
            this.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 103.0F));
         }
      } else if (m == 5L && l % 24000L == 22000L) {
         this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.day.warning"));
      }
   }

   private void sendDemoReminder() {
      if (this.demoEndedReminder > 100) {
         this.thisPlayerMP.addChatMessage(new ChatComponentTranslation("demo.reminder"));
         this.demoEndedReminder = 0;
      }
   }

   @Override
   public void onBlockClicked(BlockPos pos, EnumFacing side) {
      if (this.demoTimeExpired) {
         this.sendDemoReminder();
      } else {
         super.onBlockClicked(pos, side);
      }
   }

   @Override
   public void blockRemoving(BlockPos pos) {
      if (!this.demoTimeExpired) {
         super.blockRemoving(pos);
      }
   }

   @Override
   public boolean tryHarvestBlock(BlockPos pos) {
      return this.demoTimeExpired ? false : super.tryHarvestBlock(pos);
   }

   @Override
   public boolean tryUseItem(EntityPlayer player, World worldIn, ItemStack stack) {
      if (this.demoTimeExpired) {
         this.sendDemoReminder();
         return false;
      } else {
         return super.tryUseItem(player, worldIn, stack);
      }
   }

   @Override
   public boolean activateBlockOrUseItem(
      EntityPlayer player, World worldIn, ItemStack stack, BlockPos pos, EnumFacing side, float offsetX, float offsetY, float offsetZ
   ) {
      if (this.demoTimeExpired) {
         this.sendDemoReminder();
         return false;
      } else {
         return super.activateBlockOrUseItem(player, worldIn, stack, pos, side, offsetX, offsetY, offsetZ);
      }
   }
}
