package net.minecraft.client.renderer.chunk;

import bypass.Astolfo;
import bypass.event.render.SetupTerrainEvent;
import bypass.module.ModuleManager;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IntegerCache;

public class VisGraph {
   private static final int DX = (int)Math.pow(16.0, 0.0);
   private static final int DZ = (int)Math.pow(16.0, 1.0);
   private static final int DY = (int)Math.pow(16.0, 2.0);
   private final BitSet bitSet = new BitSet(4096);
   private static final int[] INDEX_OF_EDGES = new int[1352];
   private int empty = 4096;

   public void setOpaqueCube(BlockPos pos) {
      SetupTerrainEvent setupTerrainEvent = new SetupTerrainEvent();
      Astolfo.INSTANCE.getEventBus().post(setupTerrainEvent);
      if (!setupTerrainEvent.isCancelled()) {
         this.bitSet.set(getIndex(pos), true);
         this.empty--;
      }
   }

   private static int getIndex(BlockPos pos) {
      return getIndex(pos.getX() & 15, pos.getY() & 15, pos.getZ() & 15);
   }

   private static int getIndex(int x, int y, int z) {
      return x << 0 | y << 8 | z << 4;
   }

   public SetVisibility computeVisibility() {
      SetVisibility setVisibility = new SetVisibility();
      if (4096 - this.empty < 256 || ModuleManager.xray.isEnabled() || ModuleManager.caveFinder.isEnabled()) {
         setVisibility.setAllVisible(true);
      } else if (this.empty == 0) {
         setVisibility.setAllVisible(false);
      } else {
         for (int i : INDEX_OF_EDGES) {
            if (!this.bitSet.get(i)) {
               setVisibility.setManyVisible(this.floodFill(i));
            }
         }
      }

      return setVisibility;
   }

   public Set<EnumFacing> getVisibleFacings(BlockPos pos) {
      return this.floodFill(getIndex(pos));
   }

   private Set<EnumFacing> floodFill(int i) {
      EnumSet enumSet = EnumSet.noneOf(EnumFacing.class);
      ArrayDeque arrayDeque = new ArrayDeque(384);
      arrayDeque.add(IntegerCache.getInteger(i));
      this.bitSet.set(i, true);

      while (!arrayDeque.isEmpty()) {
         int j = (Integer)arrayDeque.poll();
         this.addEdges(j, enumSet);

         for (EnumFacing enumFacing : EnumFacing.VALUES) {
            int k = this.getNeighborIndexAtFace(j, enumFacing);
            if (k >= 0 && !this.bitSet.get(k)) {
               this.bitSet.set(k, true);
               arrayDeque.add(IntegerCache.getInteger(k));
            }
         }
      }

      return enumSet;
   }

   private void addEdges(int i, Set<EnumFacing> set) {
      int j = i >> 0 & 15;
      if (j == 0) {
         set.add(EnumFacing.WEST);
      } else if (j == 15) {
         set.add(EnumFacing.EAST);
      }

      int k = i >> 8 & 15;
      if (k == 0) {
         set.add(EnumFacing.DOWN);
      } else if (k == 15) {
         set.add(EnumFacing.UP);
      }

      int l = i >> 4 & 15;
      if (l == 0) {
         set.add(EnumFacing.NORTH);
      } else if (l == 15) {
         set.add(EnumFacing.SOUTH);
      }
   }

   private int getNeighborIndexAtFace(int i, EnumFacing enumFacing) {
      switch (enumFacing) {
         case DOWN:
            if ((i >> 8 & 15) == 0) {
               return -1;
            }

            return i - DY;
         case UP:
            if ((i >> 8 & 15) == 15) {
               return -1;
            }

            return i + DY;
         case NORTH:
            if ((i >> 4 & 15) == 0) {
               return -1;
            }

            return i - DZ;
         case SOUTH:
            if ((i >> 4 & 15) == 15) {
               return -1;
            }

            return i + DZ;
         case WEST:
            if ((i >> 0 & 15) == 0) {
               return -1;
            }

            return i - DX;
         case EAST:
            if ((i >> 0 & 15) == 15) {
               return -1;
            }

            return i + DX;
         default:
            return -1;
      }
   }

   static {
      int i = 0;

      for (int j = 0; j < 16; j++) {
         for (int k = 0; k < 16; k++) {
            for (int l = 0; l < 16; l++) {
               if (j == 0 || j == 15 || k == 0 || k == 15 || l == 0 || l == 15) {
                  INDEX_OF_EDGES[i++] = getIndex(j, k, l);
               }
            }
         }
      }
   }
}
