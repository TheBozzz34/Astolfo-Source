package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class StructureOceanMonument extends MapGenStructure {
   private int spacing = 32;
   private int separation = 5;
   public static final List<BiomeGenBase> WATER_BIOMES = Arrays.asList(
      BiomeGenBase.ocean, BiomeGenBase.deepOcean, BiomeGenBase.river, BiomeGenBase.frozenOcean, BiomeGenBase.frozenRiver
   );
   private static final List<BiomeGenBase.SpawnListEntry> MONUMENT_ENEMIES = Lists.newArrayList();

   public StructureOceanMonument() {
   }

   public StructureOceanMonument(Map<String, String> map) {
      this();

      for (Entry entry : map.entrySet()) {
         if (((String)entry.getKey()).equals("spacing")) {
            this.spacing = MathHelper.parseIntWithDefaultAndMax((String)entry.getValue(), this.spacing, 1);
         } else if (((String)entry.getKey()).equals("separation")) {
            this.separation = MathHelper.parseIntWithDefaultAndMax((String)entry.getValue(), this.separation, 1);
         }
      }
   }

   @Override
   public String getStructureName() {
      return "Monument";
   }

   @Override
   public boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
      int i = chunkX;
      int j = chunkZ;
      if (chunkX < 0) {
         chunkX -= this.spacing - 1;
      }

      if (chunkZ < 0) {
         chunkZ -= this.spacing - 1;
      }

      int k = chunkX / this.spacing;
      int l = chunkZ / this.spacing;
      Random random = this.worldObj.setRandomSeed(k, l, 10387313);
      k *= this.spacing;
      l *= this.spacing;
      k += (random.nextInt(this.spacing - this.separation) + random.nextInt(this.spacing - this.separation)) / 2;
      l += (random.nextInt(this.spacing - this.separation) + random.nextInt(this.spacing - this.separation)) / 2;
      if (i == k && j == l) {
         if (this.worldObj.getWorldChunkManager().getBiomeGenerator(new BlockPos(i * 16 + 8, 64, j * 16 + 8), (BiomeGenBase)null)
            != BiomeGenBase.deepOcean) {
            return false;
         }

         boolean bl = this.worldObj.getWorldChunkManager().areBiomesViable(i * 16 + 8, j * 16 + 8, 29, WATER_BIOMES);
         if (bl) {
            return true;
         }
      }

      return false;
   }

   @Override
   public StructureStart getStructureStart(int chunkX, int chunkZ) {
      return new StructureOceanMonument.StartMonument(this.worldObj, this.rand, chunkX, chunkZ);
   }

   public List<BiomeGenBase.SpawnListEntry> getScatteredFeatureSpawnList() {
      return MONUMENT_ENEMIES;
   }

   static {
      MONUMENT_ENEMIES.add(new BiomeGenBase.SpawnListEntry(EntityGuardian.class, 1, 2, 4));
   }

   public static class StartMonument extends StructureStart {
      private Set<ChunkCoordIntPair> processed = Sets.newHashSet();
      private boolean wasCreated;

      public StartMonument() {
      }

      public StartMonument(World worldIn, Random random2, int i, int j) {
         super(i, j);
         this.create(worldIn, random2, i, j);
      }

      private void create(World worldIn, Random random2, int i, int j) {
         random2.setSeed(worldIn.getSeed());
         long l = random2.nextLong();
         long m = random2.nextLong();
         long n = i * l;
         long l2 = j * m;
         random2.setSeed(n ^ l2 ^ worldIn.getSeed());
         int k = i * 16 + 8 - 29;
         int i2 = j * 16 + 8 - 29;
         EnumFacing enumFacing = EnumFacing.Plane.HORIZONTAL.random(random2);
         this.components.add(new StructureOceanMonumentPieces.MonumentBuilding(random2, k, i2, enumFacing));
         this.updateBoundingBox();
         this.wasCreated = true;
      }

      @Override
      public void generateStructure(World worldIn, Random randIn, StructureBoundingBox structurebb) {
         if (!this.wasCreated) {
            this.components.clear();
            this.create(worldIn, randIn, this.getChunkPosX(), this.getChunkPosZ());
         }

         super.generateStructure(worldIn, randIn, structurebb);
      }

      @Override
      public boolean isValidForPostProcess(ChunkCoordIntPair pair) {
         return this.processed.contains(pair) ? false : super.isValidForPostProcess(pair);
      }

      @Override
      public void notifyPostProcessAt(ChunkCoordIntPair pair) {
         super.notifyPostProcessAt(pair);
         this.processed.add(pair);
      }

      @Override
      public void writeToNBT(NBTTagCompound tagCompound) {
         super.writeToNBT(tagCompound);
         NBTTagList nbtTagList = new NBTTagList();

         for (ChunkCoordIntPair chunkCoordIntPair : this.processed) {
            NBTTagCompound nbtTagCompound = new NBTTagCompound();
            nbtTagCompound.setInteger("X", chunkCoordIntPair.chunkXPos);
            nbtTagCompound.setInteger("Z", chunkCoordIntPair.chunkZPos);
            nbtTagList.appendTag(nbtTagCompound);
         }

         tagCompound.setTag("Processed", nbtTagList);
      }

      @Override
      public void readFromNBT(NBTTagCompound tagCompound) {
         super.readFromNBT(tagCompound);
         if (tagCompound.hasKey("Processed", 9)) {
            NBTTagList nbtTagList = tagCompound.getTagList("Processed", 10);

            for (int i = 0; i < nbtTagList.tagCount(); i++) {
               NBTTagCompound nbtTagCompound = nbtTagList.getCompoundTagAt(i);
               this.processed.add(new ChunkCoordIntPair(nbtTagCompound.getInteger("X"), nbtTagCompound.getInteger("Z")));
            }
         }
      }
   }
}
