package net.minecraft.block;

import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPortal extends BlockBreakable {
   public static final PropertyEnum<EnumFacing.Axis> AXIS = PropertyEnum.create("axis", EnumFacing.Axis.class, EnumFacing.Axis.X, EnumFacing.Axis.Z);

   public BlockPortal() {
      super(Material.portal, false);
      this.setDefaultState(this.blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.X));
      this.setTickRandomly(true);
   }

   @Override
   public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      super.updateTick(worldIn, pos, state, rand);
      if (worldIn.provider.isSurfaceWorld()
         && worldIn.getGameRules().getBoolean("doMobSpawning")
         && rand.nextInt(2000) < worldIn.getDifficulty().getDifficultyId()) {
         int i = pos.getY();
         BlockPos blockPos = pos;

         while (!World.doesBlockHaveSolidTopSurface(worldIn, blockPos) && blockPos.getY() > 0) {
            blockPos = blockPos.down();
         }

         if (i > 0 && !worldIn.getBlockState(blockPos.up()).getBlock().isNormalCube()) {
            Entity entity = ItemMonsterPlacer.spawnCreature(worldIn, 57, blockPos.getX() + 0.5, blockPos.getY() + 1.1, blockPos.getZ() + 0.5);
            if (entity != null) {
               entity.timeUntilPortal = entity.getPortalCooldown();
            }
         }
      }
   }

   @Override
   public AxisAlignedBB getCollisionBoundingBox(World worldIn, BlockPos pos, IBlockState state) {
      return null;
   }

   @Override
   public void setBlockBoundsBasedOnState(IBlockAccess worldIn, BlockPos pos) {
      EnumFacing.Axis axis = worldIn.getBlockState(pos).getValue(AXIS);
      float f = 0.125F;
      float g = 0.125F;
      if (axis == EnumFacing.Axis.X) {
         f = 0.5F;
      }

      if (axis == EnumFacing.Axis.Z) {
         g = 0.5F;
      }

      this.setBlockBounds(0.5F - f, 0.0F, 0.5F - g, 0.5F + f, 1.0F, 0.5F + g);
   }

   public static int getMetaForAxis(EnumFacing.Axis axis) {
      return axis == EnumFacing.Axis.X ? 1 : (axis == EnumFacing.Axis.Z ? 2 : 0);
   }

   @Override
   public boolean isFullCube() {
      return false;
   }

   public boolean trySpawnPortal(World worldIn, BlockPos blockPos) {
      BlockPortal.Size size = new BlockPortal.Size(worldIn, blockPos, EnumFacing.Axis.X);
      if (size.isValid() && size.portalBlockCount == 0) {
         size.placePortalBlocks();
         return true;
      } else {
         BlockPortal.Size size2 = new BlockPortal.Size(worldIn, blockPos, EnumFacing.Axis.Z);
         if (size2.isValid() && size2.portalBlockCount == 0) {
            size2.placePortalBlocks();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void onNeighborBlockChange(World worldIn, BlockPos pos, IBlockState state, Block neighborBlock) {
      EnumFacing.Axis axis = state.getValue(AXIS);
      if (axis == EnumFacing.Axis.X) {
         BlockPortal.Size size = new BlockPortal.Size(worldIn, pos, EnumFacing.Axis.X);
         if (!size.isValid() || size.portalBlockCount < size.width * size.height) {
            worldIn.setBlockState(pos, Blocks.air.getDefaultState());
         }
      } else if (axis == EnumFacing.Axis.Z) {
         BlockPortal.Size size2 = new BlockPortal.Size(worldIn, pos, EnumFacing.Axis.Z);
         if (!size2.isValid() || size2.portalBlockCount < size2.width * size2.height) {
            worldIn.setBlockState(pos, Blocks.air.getDefaultState());
         }
      }
   }

   @Override
   public boolean shouldSideBeRendered(IBlockAccess worldIn, BlockPos pos, EnumFacing side) {
      EnumFacing.Axis axis = null;
      IBlockState iBlockState = worldIn.getBlockState(pos);
      if (worldIn.getBlockState(pos).getBlock() == this) {
         axis = iBlockState.getValue(AXIS);
         if (axis == null) {
            return false;
         }

         if (axis == EnumFacing.Axis.Z && side != EnumFacing.EAST && side != EnumFacing.WEST) {
            return false;
         }

         if (axis == EnumFacing.Axis.X && side != EnumFacing.SOUTH && side != EnumFacing.NORTH) {
            return false;
         }
      }

      boolean bl = worldIn.getBlockState(pos.west()).getBlock() == this && worldIn.getBlockState(pos.west(2)).getBlock() != this;
      boolean bl2 = worldIn.getBlockState(pos.east()).getBlock() == this && worldIn.getBlockState(pos.east(2)).getBlock() != this;
      boolean bl3 = worldIn.getBlockState(pos.north()).getBlock() == this && worldIn.getBlockState(pos.north(2)).getBlock() != this;
      boolean bl4 = worldIn.getBlockState(pos.south()).getBlock() == this && worldIn.getBlockState(pos.south(2)).getBlock() != this;
      boolean bl5 = bl || bl2 || axis == EnumFacing.Axis.X;
      boolean bl6 = bl3 || bl4 || axis == EnumFacing.Axis.Z;
      return bl5 && side == EnumFacing.WEST
         ? true
         : (bl5 && side == EnumFacing.EAST ? true : (bl6 && side == EnumFacing.NORTH ? true : bl6 && side == EnumFacing.SOUTH));
   }

   @Override
   public int quantityDropped(Random randomIn) {
      return 0;
   }

   @Override
   public EnumWorldBlockLayer getBlockLayer() {
      return EnumWorldBlockLayer.TRANSLUCENT;
   }

   @Override
   public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      if (entityIn.ridingEntity == null && entityIn.riddenByEntity == null) {
         entityIn.setPortal(pos);
      }
   }

   @Override
   public void randomDisplayTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if (rand.nextInt(100) == 0) {
         worldIn.playSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, "portal.portal", 0.5F, rand.nextFloat() * 0.4F + 0.8F, false);
      }

      for (int i = 0; i < 4; i++) {
         double d = pos.getX() + rand.nextFloat();
         double e = pos.getY() + rand.nextFloat();
         double d2 = pos.getZ() + rand.nextFloat();
         double d3 = (rand.nextFloat() - 0.5) * 0.5;
         double d4 = (rand.nextFloat() - 0.5) * 0.5;
         double d5 = (rand.nextFloat() - 0.5) * 0.5;
         int j = rand.nextInt(2) * 2 - 1;
         if (worldIn.getBlockState(pos.west()).getBlock() != this && worldIn.getBlockState(pos.east()).getBlock() != this) {
            d = pos.getX() + 0.5 + 0.25 * j;
            d3 = rand.nextFloat() * 2.0F * j;
         } else {
            d2 = pos.getZ() + 0.5 + 0.25 * j;
            d5 = rand.nextFloat() * 2.0F * j;
         }

         worldIn.spawnParticle(EnumParticleTypes.PORTAL, d, e, d2, d3, d4, d5);
      }
   }

   @Override
   public Item getItem(World worldIn, BlockPos pos) {
      return null;
   }

   @Override
   public IBlockState getStateFromMeta(int meta) {
      return this.getDefaultState().withProperty(AXIS, (meta & 3) == 2 ? EnumFacing.Axis.Z : EnumFacing.Axis.X);
   }

   @Override
   public int getMetaFromState(IBlockState state) {
      return getMetaForAxis(state.getValue(AXIS));
   }

   @Override
   public BlockState createBlockState() {
      return new BlockState(this, AXIS);
   }

   public BlockPattern.PatternHelper createPatternHelper(World world, BlockPos blockPos) {
      EnumFacing.Axis axis = EnumFacing.Axis.Z;
      BlockPortal.Size size = new BlockPortal.Size(world, blockPos, EnumFacing.Axis.X);
      LoadingCache loadingCache = BlockPattern.createLoadingCache(world, true);
      if (!size.isValid()) {
         axis = EnumFacing.Axis.X;
         size = new BlockPortal.Size(world, blockPos, EnumFacing.Axis.Z);
      }

      if (!size.isValid()) {
         return new BlockPattern.PatternHelper(blockPos, EnumFacing.NORTH, EnumFacing.UP, loadingCache, 1, 1, 1);
      }

      int[] ints = new int[EnumFacing.AxisDirection.values().length];
      EnumFacing enumFacing = size.rightDir.rotateYCCW();
      BlockPos blockPos2 = size.bottomLeft.up(size.getHeight() - 1);

      for (EnumFacing.AxisDirection axisDirection : EnumFacing.AxisDirection.values()) {
         BlockPattern.PatternHelper patternHelper = new BlockPattern.PatternHelper(
            enumFacing.getAxisDirection() == axisDirection ? blockPos2 : blockPos2.offset(size.rightDir, size.getWidth() - 1),
            EnumFacing.getFacingFromAxis(axisDirection, axis),
            EnumFacing.UP,
            loadingCache,
            size.getWidth(),
            size.getHeight(),
            1
         );

         for (int i = 0; i < size.getWidth(); i++) {
            for (int j = 0; j < size.getHeight(); j++) {
               BlockWorldState blockWorldState = patternHelper.translateOffset(i, j, 1);
               if (blockWorldState.getBlockState() != null && blockWorldState.getBlockState().getBlock().getMaterial() != Material.air) {
                  ints[axisDirection.ordinal()]++;
               }
            }
         }
      }

      EnumFacing.AxisDirection axisDirection2 = EnumFacing.AxisDirection.POSITIVE;

      for (EnumFacing.AxisDirection axisDirection3 : EnumFacing.AxisDirection.values()) {
         if (ints[axisDirection3.ordinal()] < ints[axisDirection2.ordinal()]) {
            axisDirection2 = axisDirection3;
         }
      }

      return new BlockPattern.PatternHelper(
         enumFacing.getAxisDirection() == axisDirection2 ? blockPos2 : blockPos2.offset(size.rightDir, size.getWidth() - 1),
         EnumFacing.getFacingFromAxis(axisDirection2, axis),
         EnumFacing.UP,
         loadingCache,
         size.getWidth(),
         size.getHeight(),
         1
      );
   }

   public static class Size {
      private final World world;
      private final EnumFacing.Axis axis;
      private final EnumFacing rightDir;
      private final EnumFacing leftDir;
      private int portalBlockCount = 0;
      private BlockPos bottomLeft;
      private int height;
      private int width;

      public Size(World worldIn, BlockPos blockPos, EnumFacing.Axis axis) {
         this.world = worldIn;
         this.axis = axis;
         if (axis == EnumFacing.Axis.X) {
            this.leftDir = EnumFacing.EAST;
            this.rightDir = EnumFacing.WEST;
         } else {
            this.leftDir = EnumFacing.NORTH;
            this.rightDir = EnumFacing.SOUTH;
         }

         BlockPos blockPos2 = blockPos;

         while (blockPos.getY() > blockPos2.getY() - 21 && blockPos.getY() > 0 && this.isEmptyBlock(worldIn.getBlockState(blockPos.down()).getBlock())) {
            blockPos = blockPos.down();
         }

         int i = this.getDistanceUntilEdge(blockPos, this.leftDir) - 1;
         if (i >= 0) {
            this.bottomLeft = blockPos.offset(this.leftDir, i);
            this.width = this.getDistanceUntilEdge(this.bottomLeft, this.rightDir);
            if (this.width < 2 || this.width > 21) {
               this.bottomLeft = null;
               this.width = 0;
            }
         }

         if (this.bottomLeft != null) {
            this.height = this.calculatePortalHeight();
         }
      }

      public int getDistanceUntilEdge(BlockPos blockPos, EnumFacing enumFacing) {
         int i;
         for (i = 0; i < 22; i++) {
            BlockPos blockPos2 = blockPos.offset(enumFacing, i);
            if (!this.isEmptyBlock(this.world.getBlockState(blockPos2).getBlock()) || this.world.getBlockState(blockPos2.down()).getBlock() != Blocks.obsidian) {
               break;
            }
         }

         Block block = this.world.getBlockState(blockPos.offset(enumFacing, i)).getBlock();
         return block == Blocks.obsidian ? i : 0;
      }

      public int getHeight() {
         return this.height;
      }

      public int getWidth() {
         return this.width;
      }

      public int calculatePortalHeight() {
         label56:
         for (this.height = 0; this.height < 21; this.height++) {
            for (int i = 0; i < this.width; i++) {
               BlockPos blockPos = this.bottomLeft.offset(this.rightDir, i).up(this.height);
               Block block = this.world.getBlockState(blockPos).getBlock();
               if (!this.isEmptyBlock(block)) {
                  break label56;
               }

               if (block == Blocks.portal) {
                  this.portalBlockCount++;
               }

               if (i == 0) {
                  block = this.world.getBlockState(blockPos.offset(this.leftDir)).getBlock();
                  if (block != Blocks.obsidian) {
                     break label56;
                  }
               } else if (i == this.width - 1) {
                  block = this.world.getBlockState(blockPos.offset(this.rightDir)).getBlock();
                  if (block != Blocks.obsidian) {
                     break label56;
                  }
               }
            }
         }

         for (int j = 0; j < this.width; j++) {
            if (this.world.getBlockState(this.bottomLeft.offset(this.rightDir, j).up(this.height)).getBlock() != Blocks.obsidian) {
               this.height = 0;
               break;
            }
         }

         if (this.height <= 21 && this.height >= 3) {
            return this.height;
         }

         this.bottomLeft = null;
         this.width = 0;
         this.height = 0;
         return 0;
      }

      public boolean isEmptyBlock(Block block) {
         return block.blockMaterial == Material.air || block == Blocks.fire || block == Blocks.portal;
      }

      public boolean isValid() {
         return this.bottomLeft != null && this.width >= 2 && this.width <= 21 && this.height >= 3 && this.height <= 21;
      }

      public void placePortalBlocks() {
         for (int i = 0; i < this.width; i++) {
            BlockPos blockPos = this.bottomLeft.offset(this.rightDir, i);

            for (int j = 0; j < this.height; j++) {
               this.world.setBlockState(blockPos.up(j), Blocks.portal.getDefaultState().withProperty(BlockPortal.AXIS, this.axis), 2);
            }
         }
      }
   }
}
