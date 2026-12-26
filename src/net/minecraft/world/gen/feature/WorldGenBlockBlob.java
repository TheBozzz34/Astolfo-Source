package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenBlockBlob extends WorldGenerator {
   private final Block block;
   private final int startRadius;

   public WorldGenBlockBlob(Block block, int i) {
      super(false);
      this.block = block;
      this.startRadius = i;
   }

   @Override
   public boolean generate(World worldIn, Random rand, BlockPos position) {
      while (true) {
         label50: {
            if (position.getY() > 3) {
               if (worldIn.isAirBlock(position.down())) {
                  break label50;
               }

               Block block2 = worldIn.getBlockState(position.down()).getBlock();
               if (block2 != Blocks.grass && block2 != Blocks.dirt && block2 != Blocks.stone) {
                  break label50;
               }
            }

            if (position.getY() <= 3) {
               return false;
            }

            int i = this.startRadius;

            for (int j = 0; i >= 0 && j < 3; j++) {
               int k = i + rand.nextInt(2);
               int l = i + rand.nextInt(2);
               int m = i + rand.nextInt(2);
               float f = (k + l + m) * 0.333F + 0.5F;

               for (BlockPos blockPos : BlockPos.getAllInBox(position.add(-k, -l, -m), position.add(k, l, m))) {
                  if (blockPos.distanceSq(position) <= f * f) {
                     worldIn.setBlockState(blockPos, this.block.getDefaultState(), 4);
                  }
               }

               position = position.add(-(i + 1) + rand.nextInt(2 + i * 2), 0 - rand.nextInt(2), -(i + 1) + rand.nextInt(2 + i * 2));
            }

            return true;
         }

         position = position.down();
      }
   }
}
