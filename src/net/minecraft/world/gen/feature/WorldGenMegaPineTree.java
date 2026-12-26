package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaPineTree extends WorldGenHugeTrees {
   private static final IBlockState TRUNK = Blocks.log.getDefaultState().withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.SPRUCE);
   private static final IBlockState LEAF = Blocks.leaves
      .getDefaultState()
      .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE)
      .withProperty(BlockLeaves.CHECK_DECAY, false);
   private static final IBlockState PODZOL = Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.PODZOL);
   private boolean useBaseHeight;

   public WorldGenMegaPineTree(boolean bl, boolean bl2) {
      super(bl, 13, 15, TRUNK, LEAF);
      this.useBaseHeight = bl2;
   }

   @Override
   public boolean generate(World worldIn, Random rand, BlockPos position) {
      int i = this.getHeight(rand);
      if (!this.ensureGrowable(worldIn, rand, position, i)) {
         return false;
      }

      this.createCrown(worldIn, position.getX(), position.getZ(), position.getY() + i, 0, rand);

      for (int j = 0; j < i; j++) {
         Block block = worldIn.getBlockState(position.up(j)).getBlock();
         if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves) {
            this.setBlockAndNotifyAdequately(worldIn, position.up(j), this.woodMetadata);
         }

         if (j < i - 1) {
            block = worldIn.getBlockState(position.add(1, j, 0)).getBlock();
            if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves) {
               this.setBlockAndNotifyAdequately(worldIn, position.add(1, j, 0), this.woodMetadata);
            }

            block = worldIn.getBlockState(position.add(1, j, 1)).getBlock();
            if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves) {
               this.setBlockAndNotifyAdequately(worldIn, position.add(1, j, 1), this.woodMetadata);
            }

            block = worldIn.getBlockState(position.add(0, j, 1)).getBlock();
            if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves) {
               this.setBlockAndNotifyAdequately(worldIn, position.add(0, j, 1), this.woodMetadata);
            }
         }
      }

      return true;
   }

   private void createCrown(World worldIn, int i, int j, int k, int l, Random random2) {
      int m = random2.nextInt(5) + (this.useBaseHeight ? this.baseHeight : 3);
      int n = 0;

      for (int i2 = k - m; i2 <= k; i2++) {
         int i3 = k - i2;
         int i4 = l + MathHelper.floor_float((float)i3 / m * 3.5F);
         this.growLeavesLayerStrict(worldIn, new BlockPos(i, i2, j), i4 + (i3 > 0 && i4 == n && (i2 & 1) == 0 ? 1 : 0));
         n = i4;
      }
   }

   @Override
   public void generateSaplings(World worldIn, Random random2, BlockPos blockPos) {
      this.placePodzolCircle(worldIn, blockPos.west().north());
      this.placePodzolCircle(worldIn, blockPos.east(2).north());
      this.placePodzolCircle(worldIn, blockPos.west().south(2));
      this.placePodzolCircle(worldIn, blockPos.east(2).south(2));

      for (int i = 0; i < 5; i++) {
         int j = random2.nextInt(64);
         int k = j % 8;
         int l = j / 8;
         if (k == 0 || k == 7 || l == 0 || l == 7) {
            this.placePodzolCircle(worldIn, blockPos.add(-3 + k, 0, -3 + l));
         }
      }
   }

   private void placePodzolCircle(World worldIn, BlockPos blockPos) {
      for (int i = -2; i <= 2; i++) {
         for (int j = -2; j <= 2; j++) {
            if (Math.abs(i) != 2 || Math.abs(j) != 2) {
               this.placePodzolAt(worldIn, blockPos.add(i, 0, j));
            }
         }
      }
   }

   private void placePodzolAt(World worldIn, BlockPos blockPos) {
      for (int i = 2; i >= -3; i--) {
         BlockPos blockPos2 = blockPos.up(i);
         Block block = worldIn.getBlockState(blockPos2).getBlock();
         if (block == Blocks.grass || block == Blocks.dirt) {
            this.setBlockAndNotifyAdequately(worldIn, blockPos2, PODZOL);
            break;
         }

         if (block.getMaterial() != Material.air && i < 0) {
            break;
         }
      }
   }
}
