package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class StructureOceanMonumentPieces {
   public static void registerOceanMonumentPieces() {
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentBuilding.class, "OMB");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentCoreRoom.class, "OMCR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXRoom.class, "OMDXR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXYRoom.class, "OMDXYR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYRoom.class, "OMDYR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYZRoom.class, "OMDYZR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleZRoom.class, "OMDZR");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.EntryRoom.class, "OMEntry");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.Penthouse.class, "OMPenthouse");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleRoom.class, "OMSimple");
      MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleTopRoom.class, "OMSimpleT");
   }

   public static class DoubleXRoom extends StructureOceanMonumentPieces.Piece {
      public DoubleXRoom() {
      }

      public DoubleXRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 2, 1, 1);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = this.roomDefinition.connections[EnumFacing.EAST.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3 = this.roomDefinition;
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 8, 0, roomDefinition2.hasOpening[EnumFacing.DOWN.getIndex()]);
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, roomDefinition3.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (roomDefinition3.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 4, 1, 7, 4, 6, ROUGH_PRISMARINE);
         }

         if (roomDefinition2.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 8, 4, 1, 14, 4, 6, ROUGH_PRISMARINE);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 3, 0, 15, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 15, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 14, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 2, 0, 15, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 15, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 14, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 1, 0, 15, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 15, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 14, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 10, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 2, 0, 9, 2, 3, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 10, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(worldIn, SEA_LANTERN, 6, 2, 3, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 9, 2, 3, structureBoundingBoxIn);
         if (roomDefinition3.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 1, 0, 12, 2, 0, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 1, 7, 12, 2, 7, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 15, 1, 3, 15, 2, 4, false);
         }

         return true;
      }
   }

   public static class DoubleXYRoom extends StructureOceanMonumentPieces.Piece {
      public DoubleXYRoom() {
      }

      public DoubleXYRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 2, 2, 1);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = this.roomDefinition.connections[EnumFacing.EAST.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3 = this.roomDefinition;
         StructureOceanMonumentPieces.RoomDefinition roomDefinition4 = roomDefinition3.connections[EnumFacing.UP.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition5 = roomDefinition2.connections[EnumFacing.UP.getIndex()];
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 8, 0, roomDefinition2.hasOpening[EnumFacing.DOWN.getIndex()]);
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, roomDefinition3.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (roomDefinition4.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 8, 1, 7, 8, 6, ROUGH_PRISMARINE);
         }

         if (roomDefinition5.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 8, 8, 1, 14, 8, 6, ROUGH_PRISMARINE);
         }

         for (int i = 1; i <= 7; i++) {
            IBlockState iBlockState = BRICKS_PRISMARINE;
            if (i == 2 || i == 6) {
               iBlockState = ROUGH_PRISMARINE;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, 0, 0, i, 7, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, i, 0, 15, i, 7, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 15, i, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 7, 14, i, 7, iBlockState, iBlockState, false);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 3, 2, 7, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 2, 4, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 5, 4, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 3, 13, 7, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 11, 1, 2, 12, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 11, 1, 5, 12, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 3, 5, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 3, 10, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 2, 10, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 5, 2, 5, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 5, 2, 10, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 5, 5, 5, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 5, 5, 10, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 6, 6, 2, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 9, 6, 2, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 6, 6, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 9, 6, 5, structureBoundingBoxIn);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 3, 6, 4, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 4, 3, 10, 4, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(worldIn, SEA_LANTERN, 5, 4, 2, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 5, 4, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 10, 4, 2, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 10, 4, 5, structureBoundingBoxIn);
         if (roomDefinition3.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 1, 0, 12, 2, 0, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 1, 7, 12, 2, 7, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 15, 1, 3, 15, 2, 4, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 5, 0, 4, 6, 0, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 5, 7, 4, 6, 7, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 5, 3, 0, 6, 4, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 5, 0, 12, 6, 0, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 11, 5, 7, 12, 6, 7, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 15, 5, 3, 15, 6, 4, false);
         }

         return true;
      }
   }

   public static class DoubleYRoom extends StructureOceanMonumentPieces.Piece {
      public DoubleYRoom() {
      }

      public DoubleYRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 1, 2, 1);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = this.roomDefinition.connections[EnumFacing.UP.getIndex()];
         if (roomDefinition2.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 8, 1, 6, 8, 6, ROUGH_PRISMARINE);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 4, 0, 0, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 4, 0, 7, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 0, 6, 4, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 7, 6, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 4, 1, 2, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 2, 1, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 1, 5, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 4, 2, 6, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 4, 5, 2, 4, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 5, 1, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 5, 5, 4, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 4, 5, 6, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3 = this.roomDefinition;

         for (int i = 1; i <= 5; i += 4) {
            byte b = 0;
            if (roomDefinition3.hasOpening[EnumFacing.SOUTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, i, b, 2, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, i, b, 5, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, i + 2, b, 4, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, b, 7, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i + 1, b, 7, i + 1, b, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            }

            b = 7;
            if (roomDefinition3.hasOpening[EnumFacing.NORTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, i, b, 2, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, i, b, 5, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, i + 2, b, 4, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, b, 7, i + 2, b, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i + 1, b, 7, i + 1, b, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            }

            byte b2 = 0;
            if (roomDefinition3.hasOpening[EnumFacing.WEST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 2, b2, i + 2, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 5, b2, i + 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i + 2, 3, b2, i + 2, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 0, b2, i + 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i + 1, 0, b2, i + 1, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            }

            b2 = 7;
            if (roomDefinition3.hasOpening[EnumFacing.EAST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 2, b2, i + 2, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 5, b2, i + 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i + 2, 3, b2, i + 2, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i, 0, b2, i + 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b2, i + 1, 0, b2, i + 1, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            }

            roomDefinition3 = roomDefinition2;
         }

         return true;
      }
   }

   public static class DoubleYZRoom extends StructureOceanMonumentPieces.Piece {
      public DoubleYZRoom() {
      }

      public DoubleYZRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 1, 2, 2);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = this.roomDefinition.connections[EnumFacing.NORTH.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3 = this.roomDefinition;
         StructureOceanMonumentPieces.RoomDefinition roomDefinition4 = roomDefinition2.connections[EnumFacing.UP.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition5 = roomDefinition3.connections[EnumFacing.UP.getIndex()];
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 8, roomDefinition2.hasOpening[EnumFacing.DOWN.getIndex()]);
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, roomDefinition3.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (roomDefinition5.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 8, 1, 6, 8, 7, ROUGH_PRISMARINE);
         }

         if (roomDefinition4.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 8, 8, 6, 8, 14, ROUGH_PRISMARINE);
         }

         for (int i = 1; i <= 7; i++) {
            IBlockState iBlockState = BRICKS_PRISMARINE;
            if (i == 2 || i == 6) {
               iBlockState = ROUGH_PRISMARINE;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, i, 0, 0, i, 15, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, i, 0, 7, i, 15, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 6, i, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 15, 6, i, 15, iBlockState, iBlockState, false);
         }

         for (int j = 1; j <= 7; j++) {
            IBlockState iBlockState2 = DARK_PRISMARINE;
            if (j == 2 || j == 6) {
               iBlockState2 = SEA_LANTERN;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, j, 7, 4, j, 8, iBlockState2, iBlockState2, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 15, 4, 2, 15, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 11, 0, 2, 12, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 1, 11, 7, 2, 12, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 5, 0, 4, 6, 0, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 5, 3, 7, 6, 4, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 2, 6, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 2, 6, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 5, 6, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (roomDefinition5.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 5, 3, 0, 6, 4, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 2, 2, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 2, 1, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 5, 1, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 5, 15, 4, 6, 15, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 5, 11, 0, 6, 12, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 4, 10, 2, 4, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 10, 1, 3, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 13, 1, 3, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (roomDefinition4.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 5, 11, 7, 6, 12, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 4, 10, 6, 4, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 10, 6, 3, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 13, 6, 3, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         return true;
      }
   }

   public static class DoubleZRoom extends StructureOceanMonumentPieces.Piece {
      public DoubleZRoom() {
      }

      public DoubleZRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 1, 1, 2);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = this.roomDefinition.connections[EnumFacing.NORTH.getIndex()];
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3 = this.roomDefinition;
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 8, roomDefinition2.hasOpening[EnumFacing.DOWN.getIndex()]);
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, roomDefinition3.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (roomDefinition3.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 7, ROUGH_PRISMARINE);
         }

         if (roomDefinition2.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 4, 8, 6, 4, 14, ROUGH_PRISMARINE);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 7, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 15, 6, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 7, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 15, 6, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 7, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 15, 6, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 1, 1, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 1, 6, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 1, 1, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 1, 6, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 13, 1, 1, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 13, 6, 1, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 13, 1, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 13, 6, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 6, 2, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 6, 5, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 9, 2, 3, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 9, 5, 3, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 6, 4, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 9, 4, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 2, 7, 2, 2, 8, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 7, 5, 2, 8, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(worldIn, SEA_LANTERN, 2, 2, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 5, 2, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 2, 2, 10, structureBoundingBoxIn);
         this.setBlockState(worldIn, SEA_LANTERN, 5, 2, 10, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 2, 3, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 5, 3, 5, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 2, 3, 10, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 5, 3, 10, structureBoundingBoxIn);
         if (roomDefinition3.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
         }

         if (roomDefinition3.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 15, 4, 2, 15, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 11, 0, 2, 12, false);
         }

         if (roomDefinition2.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 1, 11, 7, 2, 12, false);
         }

         return true;
      }
   }

   public static class EntryRoom extends StructureOceanMonumentPieces.Piece {
      public EntryRoom() {
      }

      public EntryRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         super(1, enumFacing, roomDefinition, 1, 1, 1);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 2, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 1, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 2, 0, 7, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 7, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 2, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         if (this.roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
         }

         if (this.roomDefinition.hasOpening[EnumFacing.WEST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 1, 2, 4, false);
         }

         if (this.roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 6, 1, 3, 7, 2, 4, false);
         }

         return true;
      }
   }

   public static class FitSimpleRoomHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public FitSimpleRoomHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         return true;
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         return new StructureOceanMonumentPieces.SimpleRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class FitSimpleRoomTopHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public FitSimpleRoomTopHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         return !roomDefinition.hasOpening[EnumFacing.WEST.getIndex()]
            && !roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]
            && !roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]
            && !roomDefinition.hasOpening[EnumFacing.SOUTH.getIndex()]
            && !roomDefinition.hasOpening[EnumFacing.UP.getIndex()];
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         return new StructureOceanMonumentPieces.SimpleTopRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class MonumentBuilding extends StructureOceanMonumentPieces.Piece {
      private StructureOceanMonumentPieces.RoomDefinition sourceRoom;
      private StructureOceanMonumentPieces.RoomDefinition coreRoom;
      private List<StructureOceanMonumentPieces.Piece> childPieces = Lists.newArrayList();

      public MonumentBuilding() {
      }

      public MonumentBuilding(Random random2, int i, int j, EnumFacing enumFacing) {
         super(0);
         this.coordBaseMode = enumFacing;
         switch (this.coordBaseMode) {
            case NORTH:
            case SOUTH:
               this.boundingBox = new StructureBoundingBox(i, 39, j, i + 58 - 1, 61, j + 58 - 1);
               break;
            default:
               this.boundingBox = new StructureBoundingBox(i, 39, j, i + 58 - 1, 61, j + 58 - 1);
         }

         List list = this.generateRoomGraph(random2);
         this.sourceRoom.claimed = true;
         this.childPieces.add(new StructureOceanMonumentPieces.EntryRoom(this.coordBaseMode, this.sourceRoom));
         this.childPieces.add(new StructureOceanMonumentPieces.MonumentCoreRoom(this.coordBaseMode, this.coreRoom, random2));
         ArrayList arrayList = Lists.newArrayList();
         arrayList.add(new StructureOceanMonumentPieces.XYDoubleRoomFitHelper());
         arrayList.add(new StructureOceanMonumentPieces.YZDoubleRoomFitHelper());
         arrayList.add(new StructureOceanMonumentPieces.ZDoubleRoomFitHelper());
         arrayList.add(new StructureOceanMonumentPieces.XDoubleRoomFitHelper());
         arrayList.add(new StructureOceanMonumentPieces.YDoubleRoomFitHelper());
         arrayList.add(new StructureOceanMonumentPieces.FitSimpleRoomTopHelper());
         arrayList.add(new StructureOceanMonumentPieces.FitSimpleRoomHelper());

         for (Object object : list) {
            StructureOceanMonumentPieces.RoomDefinition roomDefinition = (StructureOceanMonumentPieces.RoomDefinition)object;
            if (!roomDefinition.claimed && !roomDefinition.isSpecial()) {
               for (Object object2 : arrayList) {
                  StructureOceanMonumentPieces.MonumentRoomFitHelper monumentRoomFitHelper = (StructureOceanMonumentPieces.MonumentRoomFitHelper)object2;
                  if (monumentRoomFitHelper.fits(roomDefinition)) {
                     this.childPieces.add(monumentRoomFitHelper.create(this.coordBaseMode, roomDefinition, random2));
                     break;
                  }
               }
            }
         }

         int k = this.boundingBox.minY;
         int l = this.getXWithOffset(9, 22);
         int m = this.getZWithOffset(9, 22);

         for (StructureOceanMonumentPieces.Piece piece : this.childPieces) {
            piece.getBoundingBox().offset(l, k, m);
         }

         StructureBoundingBox structureBoundingBox = StructureBoundingBox.createProper(
            this.getXWithOffset(1, 1),
            this.getYWithOffset(1),
            this.getZWithOffset(1, 1),
            this.getXWithOffset(23, 21),
            this.getYWithOffset(8),
            this.getZWithOffset(23, 21)
         );
         StructureBoundingBox structureBoundingBox2 = StructureBoundingBox.createProper(
            this.getXWithOffset(34, 1),
            this.getYWithOffset(1),
            this.getZWithOffset(34, 1),
            this.getXWithOffset(56, 21),
            this.getYWithOffset(8),
            this.getZWithOffset(56, 21)
         );
         StructureBoundingBox structureBoundingBox3 = StructureBoundingBox.createProper(
            this.getXWithOffset(22, 22),
            this.getYWithOffset(13),
            this.getZWithOffset(22, 22),
            this.getXWithOffset(35, 35),
            this.getYWithOffset(17),
            this.getZWithOffset(35, 35)
         );
         int n = random2.nextInt();
         this.childPieces.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, structureBoundingBox, n++));
         this.childPieces.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, structureBoundingBox2, n++));
         this.childPieces.add(new StructureOceanMonumentPieces.Penthouse(this.coordBaseMode, structureBoundingBox3));
      }

      private List<StructureOceanMonumentPieces.RoomDefinition> generateRoomGraph(Random random2) {
         StructureOceanMonumentPieces.RoomDefinition[] roomDefinitions = new StructureOceanMonumentPieces.RoomDefinition[75];

         for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
               byte b = 0;
               int k = getRoomIndex(i, b, j);
               roomDefinitions[k] = new StructureOceanMonumentPieces.RoomDefinition(k);
            }
         }

         for (int l = 0; l < 5; l++) {
            for (int m = 0; m < 4; m++) {
               byte b2 = 1;
               int n = getRoomIndex(l, b2, m);
               roomDefinitions[n] = new StructureOceanMonumentPieces.RoomDefinition(n);
            }
         }

         for (int i2 = 1; i2 < 4; i2++) {
            for (int i3 = 0; i3 < 2; i3++) {
               byte b3 = 2;
               int i4 = getRoomIndex(i2, b3, i3);
               roomDefinitions[i4] = new StructureOceanMonumentPieces.RoomDefinition(i4);
            }
         }

         this.sourceRoom = roomDefinitions[GRIDROOM_SOURCE_INDEX];

         for (int i5 = 0; i5 < 5; i5++) {
            for (int i6 = 0; i6 < 5; i6++) {
               for (int i7 = 0; i7 < 3; i7++) {
                  int i8 = getRoomIndex(i5, i7, i6);
                  if (roomDefinitions[i8] != null) {
                     for (EnumFacing enumFacing : EnumFacing.values()) {
                        int i9 = i5 + enumFacing.getFrontOffsetX();
                        int i10 = i7 + enumFacing.getFrontOffsetY();
                        int i11 = i6 + enumFacing.getFrontOffsetZ();
                        if (i9 >= 0 && i9 < 5 && i11 >= 0 && i11 < 5 && i10 >= 0 && i10 < 3) {
                           int i12 = getRoomIndex(i9, i10, i11);
                           if (roomDefinitions[i12] != null) {
                              if (i11 != i6) {
                                 roomDefinitions[i8].setConnection(enumFacing.getOpposite(), roomDefinitions[i12]);
                              } else {
                                 roomDefinitions[i8].setConnection(enumFacing, roomDefinitions[i12]);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         StructureOceanMonumentPieces.RoomDefinition roomDefinition;
         roomDefinitions[GRIDROOM_TOP_CONNECT_INDEX].setConnection(EnumFacing.UP, roomDefinition = new StructureOceanMonumentPieces.RoomDefinition(1003));
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2;
         roomDefinitions[GRIDROOM_LEFTWING_CONNECT_INDEX].setConnection(EnumFacing.SOUTH, roomDefinition2 = new StructureOceanMonumentPieces.RoomDefinition(1001));
         StructureOceanMonumentPieces.RoomDefinition roomDefinition3;
         roomDefinitions[GRIDROOM_RIGHTWING_CONNECT_INDEX].setConnection(EnumFacing.SOUTH, roomDefinition3 = new StructureOceanMonumentPieces.RoomDefinition(1002));
         roomDefinition.claimed = true;
         roomDefinition2.claimed = true;
         roomDefinition3.claimed = true;
         this.sourceRoom.isSource = true;
         this.coreRoom = roomDefinitions[getRoomIndex(random2.nextInt(4), 0, 2)];
         this.coreRoom.claimed = true;
         this.coreRoom.connections[EnumFacing.EAST.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.NORTH.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.EAST.getIndex()].connections[EnumFacing.NORTH.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.UP.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.EAST.getIndex()].connections[EnumFacing.UP.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.NORTH.getIndex()].connections[EnumFacing.UP.getIndex()].claimed = true;
         this.coreRoom.connections[EnumFacing.EAST.getIndex()].connections[EnumFacing.NORTH.getIndex()].connections[EnumFacing.UP.getIndex()].claimed = true;
         ArrayList arrayList = Lists.newArrayList();

         for (StructureOceanMonumentPieces.RoomDefinition roomDefinition4 : roomDefinitions) {
            if (roomDefinition4 != null) {
               roomDefinition4.updateOpenings();
               arrayList.add(roomDefinition4);
            }
         }

         roomDefinition.updateOpenings();
         Collections.shuffle(arrayList, random2);
         int i13 = 1;

         for (Object object : arrayList) {
            StructureOceanMonumentPieces.RoomDefinition roomDefinition5 = (StructureOceanMonumentPieces.RoomDefinition)object;
            int i14 = 0;
            int i15 = 0;

            while (i14 < 2 && i15 < 5) {
               i15++;
               int i16 = random2.nextInt(6);
               if (roomDefinition5.hasOpening[i16]) {
                  int i17 = EnumFacing.getFront(i16).getOpposite().getIndex();
                  roomDefinition5.hasOpening[i16] = false;
                  roomDefinition5.connections[i16].hasOpening[i17] = false;
                  if (roomDefinition5.findSource(i13++) && roomDefinition5.connections[i16].findSource(i13++)) {
                     i14++;
                  } else {
                     roomDefinition5.hasOpening[i16] = true;
                     roomDefinition5.connections[i16].hasOpening[i17] = true;
                  }
               }
            }
         }

         arrayList.add(roomDefinition);
         arrayList.add(roomDefinition2);
         arrayList.add(roomDefinition3);
         return arrayList;
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         int i = Math.max(worldIn.getSeaLevel(), 64) - this.boundingBox.minY;
         this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 0, 0, 58, i, 58, false);
         this.generateWing(false, 0, worldIn, randomIn, structureBoundingBoxIn);
         this.generateWing(true, 33, worldIn, randomIn, structureBoundingBoxIn);
         this.generateEntranceArchs(worldIn, randomIn, structureBoundingBoxIn);
         this.generateEntranceWall(worldIn, randomIn, structureBoundingBoxIn);
         this.generateRoofPiece(worldIn, randomIn, structureBoundingBoxIn);
         this.generateLowerWall(worldIn, randomIn, structureBoundingBoxIn);
         this.generateMiddleWall(worldIn, randomIn, structureBoundingBoxIn);
         this.generateUpperWall(worldIn, randomIn, structureBoundingBoxIn);

         for (int j = 0; j < 7; j++) {
            int k = 0;

            while (k < 7) {
               if (k == 0 && j == 3) {
                  k = 6;
               }

               int l = j * 9;
               int m = k * 9;

               for (int n = 0; n < 4; n++) {
                  for (int i2 = 0; i2 < 4; i2++) {
                     this.setBlockState(worldIn, BRICKS_PRISMARINE, l + n, 0, m + i2, structureBoundingBoxIn);
                     this.replaceAirAndLiquidDownwards(worldIn, BRICKS_PRISMARINE, l + n, -1, m + i2, structureBoundingBoxIn);
                  }
               }

               if (j != 0 && j != 6) {
                  k += 6;
               } else {
                  k++;
               }
            }
         }

         for (int i3 = 0; i3 < 5; i3++) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, -1 - i3, 0 + i3 * 2, -1 - i3, -1 - i3, 23, 58 + i3, false);
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 58 + i3, 0 + i3 * 2, -1 - i3, 58 + i3, 23, 58 + i3, false);
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0 - i3, 0 + i3 * 2, -1 - i3, 57 + i3, 23, -1 - i3, false);
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 0 - i3, 0 + i3 * 2, 58 + i3, 57 + i3, 23, 58 + i3, false);
         }

         for (StructureOceanMonumentPieces.Piece piece : this.childPieces) {
            if (piece.getBoundingBox().intersectsWith(structureBoundingBoxIn)) {
               piece.addComponentParts(worldIn, randomIn, structureBoundingBoxIn);
            }
         }

         return true;
      }

      private void generateWing(boolean bl, int i, World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, i, 0, i + 23, 20)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 0, 0, 0, i + 24, 0, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, i + 0, 1, 0, i + 24, 10, 20, false);

            for (int j = 0; j < 4; j++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, i + j, j + 1, j, i + j, j + 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, i + j + 7, j + 5, j + 7, i + j + 7, j + 5, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn,
                  structureBoundingBox,
                  i + 17 - j,
                  j + 5,
                  j + 7,
                  i + 17 - j,
                  j + 5,
                  20,
                  BRICKS_PRISMARINE,
                  BRICKS_PRISMARINE,
                  false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, i + 24 - j, j + 1, j, i + 24 - j, j + 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, i + j + 1, j + 1, j, i + 23 - j, j + 1, j, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn,
                  structureBoundingBox,
                  i + j + 8,
                  j + 5,
                  j + 7,
                  i + 16 - j,
                  j + 5,
                  j + 7,
                  BRICKS_PRISMARINE,
                  BRICKS_PRISMARINE,
                  false
               );
            }

            this.fillWithBlocks(worldIn, structureBoundingBox, i + 4, 4, 4, i + 6, 4, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 7, 4, 4, i + 17, 4, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 18, 4, 4, i + 20, 4, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 11, 8, 11, i + 13, 8, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.setBlockState(worldIn, DOT_DECO_DATA, i + 12, 9, 12, structureBoundingBox);
            this.setBlockState(worldIn, DOT_DECO_DATA, i + 12, 9, 15, structureBoundingBox);
            this.setBlockState(worldIn, DOT_DECO_DATA, i + 12, 9, 18, structureBoundingBox);
            int k = bl ? i + 19 : i + 5;
            int l = bl ? i + 5 : i + 19;

            for (int m = 20; m >= 5; m -= 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, k, 5, m, structureBoundingBox);
            }

            for (int n = 19; n >= 7; n -= 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, l, 5, n, structureBoundingBox);
            }

            for (int i2 = 0; i2 < 4; i2++) {
               int i3 = bl ? i + (24 - (17 - i2 * 3)) : i + 17 - i2 * 3;
               this.setBlockState(worldIn, DOT_DECO_DATA, i3, 5, 5, structureBoundingBox);
            }

            this.setBlockState(worldIn, DOT_DECO_DATA, l, 5, 5, structureBoundingBox);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 11, 1, 12, i + 13, 7, 12, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 12, 1, 11, i + 12, 7, 13, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }
      }

      private void generateEntranceArchs(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 22, 5, 35, 17)) {
            this.generateWaterBox(worldIn, structureBoundingBox, 25, 0, 0, 32, 8, 20, false);

            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(worldIn, structureBoundingBox, 24, 2, 5 + i * 4, 24, 4, 5 + i * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBox, 22, 4, 5 + i * 4, 23, 4, 5 + i * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.setBlockState(worldIn, BRICKS_PRISMARINE, 25, 5, 5 + i * 4, structureBoundingBox);
               this.setBlockState(worldIn, BRICKS_PRISMARINE, 26, 6, 5 + i * 4, structureBoundingBox);
               this.setBlockState(worldIn, SEA_LANTERN, 26, 5, 5 + i * 4, structureBoundingBox);
               this.fillWithBlocks(worldIn, structureBoundingBox, 33, 2, 5 + i * 4, 33, 4, 5 + i * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBox, 34, 4, 5 + i * 4, 35, 4, 5 + i * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.setBlockState(worldIn, BRICKS_PRISMARINE, 32, 5, 5 + i * 4, structureBoundingBox);
               this.setBlockState(worldIn, BRICKS_PRISMARINE, 31, 6, 5 + i * 4, structureBoundingBox);
               this.setBlockState(worldIn, SEA_LANTERN, 31, 5, 5 + i * 4, structureBoundingBox);
               this.fillWithBlocks(worldIn, structureBoundingBox, 27, 6, 5 + i * 4, 30, 6, 5 + i * 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            }
         }
      }

      private void generateEntranceWall(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 15, 20, 42, 21)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 15, 0, 21, 42, 0, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 26, 1, 21, 31, 3, 21, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 21, 12, 21, 36, 12, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 17, 11, 21, 40, 11, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 16, 10, 21, 41, 10, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 15, 7, 21, 42, 9, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 16, 6, 21, 41, 6, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 17, 5, 21, 40, 5, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 21, 4, 21, 36, 4, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 22, 3, 21, 26, 3, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 31, 3, 21, 35, 3, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 23, 2, 21, 25, 2, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 32, 2, 21, 34, 2, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 28, 4, 20, 29, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 27, 3, 21, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 30, 3, 21, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 26, 2, 21, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 31, 2, 21, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 25, 1, 21, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 32, 1, 21, structureBoundingBox);

            for (int i = 0; i < 7; i++) {
               this.setBlockState(worldIn, DARK_PRISMARINE, 28 - i, 6 + i, 21, structureBoundingBox);
               this.setBlockState(worldIn, DARK_PRISMARINE, 29 + i, 6 + i, 21, structureBoundingBox);
            }

            for (int j = 0; j < 4; j++) {
               this.setBlockState(worldIn, DARK_PRISMARINE, 28 - j, 9 + j, 21, structureBoundingBox);
               this.setBlockState(worldIn, DARK_PRISMARINE, 29 + j, 9 + j, 21, structureBoundingBox);
            }

            this.setBlockState(worldIn, DARK_PRISMARINE, 28, 12, 21, structureBoundingBox);
            this.setBlockState(worldIn, DARK_PRISMARINE, 29, 12, 21, structureBoundingBox);

            for (int k = 0; k < 3; k++) {
               this.setBlockState(worldIn, DARK_PRISMARINE, 22 - k * 2, 8, 21, structureBoundingBox);
               this.setBlockState(worldIn, DARK_PRISMARINE, 22 - k * 2, 9, 21, structureBoundingBox);
               this.setBlockState(worldIn, DARK_PRISMARINE, 35 + k * 2, 8, 21, structureBoundingBox);
               this.setBlockState(worldIn, DARK_PRISMARINE, 35 + k * 2, 9, 21, structureBoundingBox);
            }

            this.generateWaterBox(worldIn, structureBoundingBox, 15, 13, 21, 42, 15, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 15, 1, 21, 15, 6, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 16, 1, 21, 16, 5, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 17, 1, 21, 20, 4, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 21, 1, 21, 21, 3, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 22, 1, 21, 22, 2, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 23, 1, 21, 24, 1, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 42, 1, 21, 42, 6, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 41, 1, 21, 41, 5, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 37, 1, 21, 40, 4, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 36, 1, 21, 36, 3, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 33, 1, 21, 34, 1, 21, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 35, 1, 21, 35, 2, 21, false);
         }
      }

      private void generateRoofPiece(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 21, 21, 36, 36)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 21, 0, 22, 36, 0, 36, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 21, 1, 22, 36, 23, 36, false);

            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 21 + i, 13 + i, 21 + i, 36 - i, 13 + i, 21 + i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 21 + i, 13 + i, 36 - i, 36 - i, 13 + i, 36 - i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 21 + i, 13 + i, 22 + i, 21 + i, 13 + i, 35 - i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 36 - i, 13 + i, 22 + i, 36 - i, 13 + i, 35 - i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
            }

            this.fillWithBlocks(worldIn, structureBoundingBox, 25, 16, 25, 32, 16, 32, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 25, 17, 25, 25, 19, 25, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 32, 17, 25, 32, 19, 25, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 25, 17, 32, 25, 19, 32, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 32, 17, 32, 32, 19, 32, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 26, 20, 26, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 27, 21, 27, structureBoundingBox);
            this.setBlockState(worldIn, SEA_LANTERN, 27, 20, 27, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 26, 20, 31, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 27, 21, 30, structureBoundingBox);
            this.setBlockState(worldIn, SEA_LANTERN, 27, 20, 30, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 31, 20, 31, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 30, 21, 30, structureBoundingBox);
            this.setBlockState(worldIn, SEA_LANTERN, 30, 20, 30, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 31, 20, 26, structureBoundingBox);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 30, 21, 27, structureBoundingBox);
            this.setBlockState(worldIn, SEA_LANTERN, 30, 20, 27, structureBoundingBox);
            this.fillWithBlocks(worldIn, structureBoundingBox, 28, 21, 27, 29, 21, 27, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 27, 21, 28, 27, 21, 29, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 28, 21, 30, 29, 21, 30, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 30, 21, 28, 30, 21, 29, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }
      }

      private void generateLowerWall(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 0, 21, 6, 58)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 0, 0, 21, 6, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 0, 1, 21, 6, 7, 57, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 4, 4, 21, 6, 4, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(worldIn, structureBoundingBox, i, i + 1, 21, i, i + 1, 57 - i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            for (int j = 23; j < 53; j += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 5, 5, j, structureBoundingBox);
            }

            this.setBlockState(worldIn, DOT_DECO_DATA, 5, 5, 52, structureBoundingBox);

            for (int k = 0; k < 4; k++) {
               this.fillWithBlocks(worldIn, structureBoundingBox, k, k + 1, 21, k, k + 1, 57 - k, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            this.fillWithBlocks(worldIn, structureBoundingBox, 4, 1, 52, 6, 3, 52, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 5, 1, 51, 5, 3, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         if (this.doesChunkIntersect(structureBoundingBox, 51, 21, 58, 58)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 51, 0, 21, 57, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 51, 1, 21, 57, 7, 57, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 51, 4, 21, 53, 4, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

            for (int l = 0; l < 4; l++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 57 - l, l + 1, 21, 57 - l, l + 1, 57 - l, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
            }

            for (int m = 23; m < 53; m += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 52, 5, m, structureBoundingBox);
            }

            this.setBlockState(worldIn, DOT_DECO_DATA, 52, 5, 52, structureBoundingBox);
            this.fillWithBlocks(worldIn, structureBoundingBox, 51, 1, 52, 53, 3, 52, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 52, 1, 51, 52, 3, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         if (this.doesChunkIntersect(structureBoundingBox, 0, 51, 57, 57)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 7, 0, 51, 50, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 7, 1, 51, 50, 10, 57, false);

            for (int n = 0; n < 4; n++) {
               this.fillWithBlocks(
                  worldIn,
                  structureBoundingBox,
                  n + 1,
                  n + 1,
                  57 - n,
                  56 - n,
                  n + 1,
                  57 - n,
                  BRICKS_PRISMARINE,
                  BRICKS_PRISMARINE,
                  false
               );
            }
         }
      }

      private void generateMiddleWall(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 7, 21, 13, 50)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 7, 0, 21, 13, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 7, 1, 21, 13, 10, 50, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 11, 8, 21, 13, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(worldIn, structureBoundingBox, i + 7, i + 5, 21, i + 7, i + 5, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            for (int j = 21; j <= 45; j += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 12, 9, j, structureBoundingBox);
            }
         }

         if (this.doesChunkIntersect(structureBoundingBox, 44, 21, 50, 54)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 44, 0, 21, 50, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 44, 1, 21, 50, 10, 50, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 44, 8, 21, 46, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

            for (int k = 0; k < 4; k++) {
               this.fillWithBlocks(worldIn, structureBoundingBox, 50 - k, k + 5, 21, 50 - k, k + 5, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            for (int l = 21; l <= 45; l += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 45, 9, l, structureBoundingBox);
            }
         }

         if (this.doesChunkIntersect(structureBoundingBox, 8, 44, 49, 54)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 14, 0, 44, 43, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 14, 1, 44, 43, 10, 50, false);

            for (int m = 12; m <= 45; m += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, m, 9, 45, structureBoundingBox);
               this.setBlockState(worldIn, DOT_DECO_DATA, m, 9, 52, structureBoundingBox);
               if (m == 12 || m == 18 || m == 24 || m == 33 || m == 39 || m == 45) {
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 9, 47, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 9, 50, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 10, 45, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 10, 46, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 10, 51, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 10, 52, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 11, 47, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 11, 50, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 12, 48, structureBoundingBox);
                  this.setBlockState(worldIn, DOT_DECO_DATA, m, 12, 49, structureBoundingBox);
               }
            }

            for (int n = 0; n < 3; n++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 8 + n, 5 + n, 54, 49 - n, 5 + n, 54, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false
               );
            }

            this.fillWithBlocks(worldIn, structureBoundingBox, 11, 8, 54, 46, 8, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 14, 8, 44, 43, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }
      }

      private void generateUpperWall(World worldIn, Random random2, StructureBoundingBox structureBoundingBox) {
         if (this.doesChunkIntersect(structureBoundingBox, 14, 21, 20, 43)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 14, 0, 21, 20, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 14, 1, 22, 20, 14, 43, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 18, 12, 22, 20, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 18, 12, 21, 20, 12, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, i + 14, i + 9, 21, i + 14, i + 9, 43 - i, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
            }

            for (int j = 23; j <= 39; j += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 19, 13, j, structureBoundingBox);
            }
         }

         if (this.doesChunkIntersect(structureBoundingBox, 37, 21, 43, 43)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 37, 0, 21, 43, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 37, 1, 22, 43, 14, 43, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 37, 12, 22, 39, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 37, 12, 21, 39, 12, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

            for (int k = 0; k < 4; k++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBox, 43 - k, k + 9, 21, 43 - k, k + 9, 43 - k, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
            }

            for (int l = 23; l <= 39; l += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, 38, 13, l, structureBoundingBox);
            }
         }

         if (this.doesChunkIntersect(structureBoundingBox, 15, 37, 42, 43)) {
            this.fillWithBlocks(worldIn, structureBoundingBox, 21, 0, 37, 36, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.generateWaterBox(worldIn, structureBoundingBox, 21, 1, 37, 36, 14, 43, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, 21, 12, 37, 36, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

            for (int m = 0; m < 4; m++) {
               this.fillWithBlocks(
                  worldIn,
                  structureBoundingBox,
                  15 + m,
                  m + 9,
                  43 - m,
                  42 - m,
                  m + 9,
                  43 - m,
                  BRICKS_PRISMARINE,
                  BRICKS_PRISMARINE,
                  false
               );
            }

            for (int n = 21; n <= 36; n += 3) {
               this.setBlockState(worldIn, DOT_DECO_DATA, n, 13, 38, structureBoundingBox);
            }
         }
      }
   }

   public static class MonumentCoreRoom extends StructureOceanMonumentPieces.Piece {
      public MonumentCoreRoom() {
      }

      public MonumentCoreRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 2, 2, 2);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 8, 0, 14, 8, 14, ROUGH_PRISMARINE);
         byte b = 7;
         IBlockState iBlockState = BRICKS_PRISMARINE;
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, b, 0, 0, b, 15, iBlockState, iBlockState, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, b, 0, 15, b, 15, iBlockState, iBlockState, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, b, 0, 15, b, 0, iBlockState, iBlockState, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, b, 15, 14, b, 15, iBlockState, iBlockState, false);

         for (int i = 1; i <= 6; i++) {
            iBlockState = BRICKS_PRISMARINE;
            if (i == 2 || i == 6) {
               iBlockState = ROUGH_PRISMARINE;
            }

            for (int j = 0; j <= 15; j += 15) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 0, j, i, 1, iBlockState, iBlockState, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 6, j, i, 9, iBlockState, iBlockState, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, j, i, 14, j, i, 15, iBlockState, iBlockState, false);
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 0, 1, i, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, i, 0, 9, i, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, i, 0, 14, i, 0, iBlockState, iBlockState, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, i, 15, 14, i, 15, iBlockState, iBlockState, false);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 6, 9, 6, 9, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 4, 7, 8, 5, 8, Blocks.gold_block.getDefaultState(), Blocks.gold_block.getDefaultState(), false);

         for (int k = 3; k <= 6; k += 3) {
            for (int l = 6; l <= 9; l += 3) {
               this.setBlockState(worldIn, SEA_LANTERN, l, k, 6, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, l, k, 9, structureBoundingBoxIn);
            }
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 6, 5, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 9, 5, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 6, 10, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 1, 9, 10, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 5, 6, 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 1, 5, 9, 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 10, 6, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 1, 10, 9, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 5, 5, 6, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 10, 5, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 2, 5, 10, 6, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 2, 10, 10, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 1, 5, 7, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 7, 1, 10, 7, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 7, 9, 5, 7, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 7, 9, 10, 7, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 7, 5, 6, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 7, 10, 6, 7, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 7, 5, 14, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 7, 10, 14, 7, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 2, 2, 1, 3, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 2, 3, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 2, 13, 1, 3, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, 1, 2, 12, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 12, 2, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 13, 3, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 12, 13, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, 1, 13, 12, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         return true;
      }
   }

   public interface MonumentRoomFitHelper {
      boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition);

      StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2);
   }

   public static class Penthouse extends StructureOceanMonumentPieces.Piece {
      public Penthouse() {
      }

      public Penthouse(EnumFacing enumFacing, StructureBoundingBox structureBoundingBox) {
         super(enumFacing, structureBoundingBox);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 2, 11, -1, 11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, -1, 0, 1, -1, 11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 12, -1, 0, 13, -1, 11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 0, 11, -1, 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, -1, 12, 11, -1, 13, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 0, 0, 0, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 0, 0, 13, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 0, 0, 12, 0, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 0, 13, 12, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

         for (int i = 2; i <= 11; i += 3) {
            this.setBlockState(worldIn, SEA_LANTERN, 0, 0, i, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 13, 0, i, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, i, 0, 0, structureBoundingBoxIn);
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 0, 3, 4, 0, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 3, 11, 0, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 4, 0, 9, 9, 0, 11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 5, 0, 8, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 8, 0, 8, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 10, 0, 10, structureBoundingBoxIn);
         this.setBlockState(worldIn, BRICKS_PRISMARINE, 3, 0, 10, structureBoundingBoxIn);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 0, 3, 3, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 0, 3, 10, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 10, 7, 0, 10, DARK_PRISMARINE, DARK_PRISMARINE, false);
         byte b = 3;

         for (int j = 0; j < 2; j++) {
            for (int k = 2; k <= 8; k += 3) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b, 0, k, b, 2, k, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            b = 10;
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 0, 10, 5, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 0, 10, 8, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, -1, 7, 7, -1, 8, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.generateWaterBox(worldIn, structureBoundingBoxIn, 6, -1, 3, 7, -1, 4, false);
         this.spawnElder(worldIn, structureBoundingBoxIn, 6, 1, 6);
         return true;
      }
   }

   public abstract static class Piece extends StructureComponent {
      public static final IBlockState ROUGH_PRISMARINE = Blocks.prismarine.getStateFromMeta(BlockPrismarine.ROUGH_META);
      public static final IBlockState BRICKS_PRISMARINE = Blocks.prismarine.getStateFromMeta(BlockPrismarine.BRICKS_META);
      public static final IBlockState DARK_PRISMARINE = Blocks.prismarine.getStateFromMeta(BlockPrismarine.DARK_META);
      public static final IBlockState DOT_DECO_DATA = BRICKS_PRISMARINE;
      public static final IBlockState SEA_LANTERN = Blocks.sea_lantern.getDefaultState();
      public static final IBlockState WATER = Blocks.water.getDefaultState();
      public static final int GRIDROOM_SOURCE_INDEX = getRoomIndex(2, 0, 0);
      public static final int GRIDROOM_TOP_CONNECT_INDEX = getRoomIndex(2, 2, 0);
      public static final int GRIDROOM_LEFTWING_CONNECT_INDEX = getRoomIndex(0, 1, 0);
      public static final int GRIDROOM_RIGHTWING_CONNECT_INDEX = getRoomIndex(4, 1, 0);
      public StructureOceanMonumentPieces.RoomDefinition roomDefinition;

      public static final int getRoomIndex(int i, int j, int k) {
         return j * 25 + k * 5 + i;
      }

      public Piece() {
         super(0);
      }

      public Piece(int i) {
         super(i);
      }

      public Piece(EnumFacing enumFacing, StructureBoundingBox structureBoundingBox) {
         super(1);
         this.coordBaseMode = enumFacing;
         this.boundingBox = structureBoundingBox;
      }

      public Piece(int i, EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, int j, int k, int l) {
         super(i);
         this.coordBaseMode = enumFacing;
         this.roomDefinition = roomDefinition;
         int m = roomDefinition.index;
         int n = m % 5;
         int i2 = m / 5 % 5;
         int i3 = m / 25;
         if (enumFacing != EnumFacing.NORTH && enumFacing != EnumFacing.SOUTH) {
            this.boundingBox = new StructureBoundingBox(0, 0, 0, l * 8 - 1, k * 4 - 1, j * 8 - 1);
         } else {
            this.boundingBox = new StructureBoundingBox(0, 0, 0, j * 8 - 1, k * 4 - 1, l * 8 - 1);
         }

         switch (enumFacing) {
            case NORTH:
               this.boundingBox.offset(n * 8, i3 * 4, -(i2 + l) * 8 + 1);
               break;
            case SOUTH:
               this.boundingBox.offset(n * 8, i3 * 4, i2 * 8);
               break;
            case WEST:
               this.boundingBox.offset(-(i2 + l) * 8 + 1, i3 * 4, n * 8);
               break;
            default:
               this.boundingBox.offset(i2 * 8, i3 * 4, n * 8);
         }
      }

      @Override
      public void writeStructureToNBT(NBTTagCompound tagCompound) {
      }

      @Override
      public void readStructureFromNBT(NBTTagCompound tagCompound) {
      }

      public void generateWaterBox(World world, StructureBoundingBox structureBoundingBox, int i, int j, int k, int l, int m, int n, boolean bl) {
         for (int i2 = j; i2 <= m; i2++) {
            for (int i3 = i; i3 <= l; i3++) {
               for (int i4 = k; i4 <= n; i4++) {
                  if (!bl || this.getBlockStateFromPos(world, i3, i2, i4, structureBoundingBox).getBlock().getMaterial() != Material.air) {
                     if (this.getYWithOffset(i2) >= world.getSeaLevel()) {
                        this.setBlockState(world, Blocks.air.getDefaultState(), i3, i2, i4, structureBoundingBox);
                     } else {
                        this.setBlockState(world, WATER, i3, i2, i4, structureBoundingBox);
                     }
                  }
               }
            }
         }
      }

      public void generateDefaultFloor(World worldIn, StructureBoundingBox structureBoundingBox, int i, int j, boolean bl) {
         if (bl) {
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 0, 0, j + 0, i + 2, 0, j + 8 - 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 5, 0, j + 0, i + 8 - 1, 0, j + 8 - 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 3, 0, j + 0, i + 4, 0, j + 2, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 3, 0, j + 5, i + 4, 0, j + 8 - 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 3, 0, j + 2, i + 4, 0, j + 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 3, 0, j + 5, i + 4, 0, j + 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 2, 0, j + 3, i + 2, 0, j + 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 5, 0, j + 3, i + 5, 0, j + 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(worldIn, structureBoundingBox, i + 0, 0, j + 0, i + 8 - 1, 0, j + 8 - 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }
      }

      public void generateBoxOnFillOnly(
         World worldIn, StructureBoundingBox structureBoundingBox, int i, int j, int k, int l, int m, int n, IBlockState iBlockState
      ) {
         for (int i2 = j; i2 <= m; i2++) {
            for (int i3 = i; i3 <= l; i3++) {
               for (int i4 = k; i4 <= n; i4++) {
                  if (this.getBlockStateFromPos(worldIn, i3, i2, i4, structureBoundingBox) == WATER) {
                     this.setBlockState(worldIn, iBlockState, i3, i2, i4, structureBoundingBox);
                  }
               }
            }
         }
      }

      public boolean doesChunkIntersect(StructureBoundingBox structureBoundingBox, int i, int j, int k, int l) {
         int m = this.getXWithOffset(i, j);
         int n = this.getZWithOffset(i, j);
         int i2 = this.getXWithOffset(k, l);
         int i3 = this.getZWithOffset(k, l);
         return structureBoundingBox.intersectsWith(Math.min(m, i2), Math.min(n, i3), Math.max(m, i2), Math.max(n, i3));
      }

      public boolean spawnElder(World worldIn, StructureBoundingBox structureBoundingBox, int i, int j, int k) {
         int l = this.getXWithOffset(i, k);
         int m = this.getYWithOffset(j);
         int n = this.getZWithOffset(i, k);
         if (structureBoundingBox.isVecInside(new BlockPos(l, m, n))) {
            EntityGuardian entityGuardian = new EntityGuardian(worldIn);
            entityGuardian.setElder(true);
            entityGuardian.heal(entityGuardian.getMaxHealth());
            entityGuardian.setLocationAndAngles(l + 0.5, m, n + 0.5, 0.0F, 0.0F);
            entityGuardian.onInitialSpawn(worldIn.getDifficultyForLocation(new BlockPos(entityGuardian)), (IEntityLivingData)null);
            worldIn.spawnEntityInWorld(entityGuardian);
            return true;
         } else {
            return false;
         }
      }
   }

   public static class RoomDefinition {
      public int index;
      public StructureOceanMonumentPieces.RoomDefinition[] connections = new StructureOceanMonumentPieces.RoomDefinition[6];
      public boolean[] hasOpening = new boolean[6];
      public boolean claimed;
      public boolean isSource;
      public int scanIndex;

      public RoomDefinition(int i) {
         this.index = i;
      }

      public void setConnection(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         this.connections[enumFacing.getIndex()] = roomDefinition;
         roomDefinition.connections[enumFacing.getOpposite().getIndex()] = this;
      }

      public void updateOpenings() {
         for (int i = 0; i < 6; i++) {
            this.hasOpening[i] = this.connections[i] != null;
         }
      }

      public boolean findSource(int i) {
         if (this.isSource) {
            return true;
         }

         this.scanIndex = i;

         for (int j = 0; j < 6; j++) {
            if (this.connections[j] != null && this.hasOpening[j] && this.connections[j].scanIndex != i && this.connections[j].findSource(i)) {
               return true;
            }
         }

         return false;
      }

      public boolean isSpecial() {
         return this.index >= 75;
      }

      public int countOpenings() {
         int i = 0;

         for (int j = 0; j < 6; j++) {
            if (this.hasOpening[j]) {
               i++;
            }
         }

         return i;
      }
   }

   public static class SimpleRoom extends StructureOceanMonumentPieces.Piece {
      private int mainDesign;

      public SimpleRoom() {
      }

      public SimpleRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 1, 1, 1);
         this.mainDesign = random2.nextInt(3);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (this.roomDefinition.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 6, ROUGH_PRISMARINE);
         }

         boolean bl = this.mainDesign != 0
            && randomIn.nextBoolean()
            && !this.roomDefinition.hasOpening[EnumFacing.DOWN.getIndex()]
            && !this.roomDefinition.hasOpening[EnumFacing.UP.getIndex()]
            && this.roomDefinition.countOpenings() > 1;
         if (this.mainDesign == 0) {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 2, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 2, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 2, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 2, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.setBlockState(worldIn, SEA_LANTERN, 1, 2, 1, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 0, 7, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 0, 7, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 2, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 0, 6, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.setBlockState(worldIn, SEA_LANTERN, 6, 2, 1, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 5, 2, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 5, 2, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 5, 0, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 2, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.setBlockState(worldIn, SEA_LANTERN, 1, 2, 6, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 5, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 3, 5, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 5, 7, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 2, 7, 6, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.setBlockState(worldIn, SEA_LANTERN, 6, 2, 6, structureBoundingBoxIn);
            if (this.roomDefinition.hasOpening[EnumFacing.SOUTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 0, 4, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 0, 4, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 0, 4, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 1, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 7, 4, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 6, 4, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 7, 4, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 6, 4, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.WEST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 3, 0, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 3, 1, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 3, 0, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 1, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 3, 7, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            } else {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 3, 3, 7, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 3, 7, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 3, 7, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }
         } else if (this.mainDesign == 1) {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 2, 2, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 2, 1, 5, 2, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 5, 5, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 5, 1, 2, 5, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(worldIn, SEA_LANTERN, 2, 2, 2, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 2, 2, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 5, 2, 5, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 5, 2, 2, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 1, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 1, 0, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 7, 1, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 6, 0, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 7, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 6, 7, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 1, 0, 7, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 1, 7, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 1, 2, 0, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 0, 2, 1, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 1, 2, 7, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 0, 2, 6, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 6, 2, 7, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 7, 2, 6, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 6, 2, 0, structureBoundingBoxIn);
            this.setBlockState(worldIn, ROUGH_PRISMARINE, 7, 2, 1, structureBoundingBoxIn);
            if (!this.roomDefinition.hasOpening[EnumFacing.SOUTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (!this.roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (!this.roomDefinition.hasOpening[EnumFacing.WEST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 1, 0, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 1, 0, 2, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 1, 0, 1, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }

            if (!this.roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 1, 7, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 1, 7, 2, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 1, 7, 1, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            }
         } else if (this.mainDesign == 2) {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
            if (this.roomDefinition.hasOpening[EnumFacing.SOUTH.getIndex()]) {
               this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]) {
               this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.WEST.getIndex()]) {
               this.generateWaterBox(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, false);
            }

            if (this.roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]) {
               this.generateWaterBox(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, false);
            }
         }

         if (bl) {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 3, 4, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 2, 3, 4, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 3, 3, 4, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         return true;
      }
   }

   public static class SimpleTopRoom extends StructureOceanMonumentPieces.Piece {
      public SimpleTopRoom() {
      }

      public SimpleTopRoom(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         super(1, enumFacing, roomDefinition, 1, 1, 1);
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         if (this.roomDefinition.index / 25 > 0) {
            this.generateDefaultFloor(worldIn, structureBoundingBoxIn, 0, 0, this.roomDefinition.hasOpening[EnumFacing.DOWN.getIndex()]);
         }

         if (this.roomDefinition.connections[EnumFacing.UP.getIndex()] == null) {
            this.generateBoxOnFillOnly(worldIn, structureBoundingBoxIn, 1, 4, 1, 6, 4, 6, ROUGH_PRISMARINE);
         }

         for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= 6; j++) {
               if (randomIn.nextInt(3) != 0) {
                  int k = 2 + (randomIn.nextInt(4) == 0 ? 0 : 1);
                  this.fillWithBlocks(
                     worldIn,
                     structureBoundingBoxIn,
                     i,
                     k,
                     j,
                     i,
                     3,
                     j,
                     Blocks.sponge.getStateFromMeta(1),
                     Blocks.sponge.getStateFromMeta(1),
                     false
                  );
               }
            }
         }

         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 0, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 0, 6, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 1, 7, 6, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 2, 0, 0, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 2, 0, 7, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 0, 6, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 2, 7, 6, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 3, 0, 0, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 0, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 1, 3, 7, 6, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 0, 1, 3, 0, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 3, 7, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(worldIn, structureBoundingBoxIn, 3, 1, 7, 4, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         if (this.roomDefinition.hasOpening[EnumFacing.SOUTH.getIndex()]) {
            this.generateWaterBox(worldIn, structureBoundingBoxIn, 3, 1, 0, 4, 2, 0, false);
         }

         return true;
      }
   }

   public static class WingRoom extends StructureOceanMonumentPieces.Piece {
      private int mainDesign;

      public WingRoom() {
      }

      public WingRoom(EnumFacing enumFacing, StructureBoundingBox structureBoundingBox, int i) {
         super(enumFacing, structureBoundingBox);
         this.mainDesign = i & 1;
      }

      @Override
      public boolean addComponentParts(World worldIn, Random randomIn, StructureBoundingBox structureBoundingBoxIn) {
         if (this.mainDesign == 0) {
            for (int i = 0; i < 4; i++) {
               this.fillWithBlocks(
                  worldIn, structureBoundingBoxIn, 10 - i, 3 - i, 20 - i, 12 + i, 3 - i, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
               );
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 0, 6, 15, 0, 16, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 6, 6, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 16, 0, 6, 16, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 7, 7, 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 1, 7, 15, 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 1, 6, 9, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 6, 15, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 1, 7, 9, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 1, 7, 14, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 5, 13, 0, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 10, 0, 7, 12, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 0, 10, 8, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, 0, 10, 14, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);

            for (int j = 18; j >= 7; j -= 3) {
               this.setBlockState(worldIn, SEA_LANTERN, 6, 3, j, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, 16, 3, j, structureBoundingBoxIn);
            }

            this.setBlockState(worldIn, SEA_LANTERN, 10, 0, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 12, 0, 10, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 10, 0, 12, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 12, 0, 12, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 8, 3, 6, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 14, 3, 6, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 4, 2, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 4, 1, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 4, 0, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 18, 2, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 18, 1, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 18, 0, 4, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 4, 2, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 4, 1, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 4, 0, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 18, 2, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, SEA_LANTERN, 18, 1, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 18, 0, 18, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 9, 7, 20, structureBoundingBoxIn);
            this.setBlockState(worldIn, BRICKS_PRISMARINE, 13, 7, 20, structureBoundingBoxIn);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 6, 0, 21, 7, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 15, 0, 21, 16, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.spawnElder(worldIn, structureBoundingBoxIn, 11, 2, 16);
         } else if (this.mainDesign == 1) {
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 3, 18, 13, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 9, 0, 18, 9, 2, 18, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 13, 0, 18, 13, 2, 18, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            byte b = 9;
            byte b2 = 20;
            byte b3 = 5;

            for (int k = 0; k < 2; k++) {
               this.setBlockState(worldIn, BRICKS_PRISMARINE, b, b3 + 1, b2, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, b, b3, b2, structureBoundingBoxIn);
               this.setBlockState(worldIn, BRICKS_PRISMARINE, b, b3 - 1, b2, structureBoundingBoxIn);
               b = 13;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 7, 3, 7, 15, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            b = 10;

            for (int l = 0; l < 2; l++) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b, 0, 10, b, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b, 0, 12, b, 6, 12, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.setBlockState(worldIn, SEA_LANTERN, b, 0, 10, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, b, 0, 12, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, b, 4, 10, structureBoundingBoxIn);
               this.setBlockState(worldIn, SEA_LANTERN, b, 4, 12, structureBoundingBoxIn);
               b = 12;
            }

            b = 8;

            for (int m = 0; m < 2; m++) {
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b, 0, 7, b, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               this.fillWithBlocks(worldIn, structureBoundingBoxIn, b, 0, 14, b, 2, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
               b = 14;
            }

            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 8, 3, 8, 8, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.fillWithBlocks(worldIn, structureBoundingBoxIn, 14, 3, 8, 14, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
            this.spawnElder(worldIn, structureBoundingBoxIn, 11, 5, 13);
         }

         return true;
      }
   }

   public static class XDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public XDoubleRoomFitHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         return roomDefinition.hasOpening[EnumFacing.EAST.getIndex()] && !roomDefinition.connections[EnumFacing.EAST.getIndex()].claimed;
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         roomDefinition.connections[EnumFacing.EAST.getIndex()].claimed = true;
         return new StructureOceanMonumentPieces.DoubleXRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class XYDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public XYDoubleRoomFitHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         if (roomDefinition.hasOpening[EnumFacing.EAST.getIndex()]
            && !roomDefinition.connections[EnumFacing.EAST.getIndex()].claimed
            && roomDefinition.hasOpening[EnumFacing.UP.getIndex()]
            && !roomDefinition.connections[EnumFacing.UP.getIndex()].claimed) {
            StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = roomDefinition.connections[EnumFacing.EAST.getIndex()];
            return roomDefinition2.hasOpening[EnumFacing.UP.getIndex()] && !roomDefinition2.connections[EnumFacing.UP.getIndex()].claimed;
         } else {
            return false;
         }
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         roomDefinition.connections[EnumFacing.EAST.getIndex()].claimed = true;
         roomDefinition.connections[EnumFacing.UP.getIndex()].claimed = true;
         roomDefinition.connections[EnumFacing.EAST.getIndex()].connections[EnumFacing.UP.getIndex()].claimed = true;
         return new StructureOceanMonumentPieces.DoubleXYRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class YDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public YDoubleRoomFitHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         return roomDefinition.hasOpening[EnumFacing.UP.getIndex()] && !roomDefinition.connections[EnumFacing.UP.getIndex()].claimed;
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         roomDefinition.connections[EnumFacing.UP.getIndex()].claimed = true;
         return new StructureOceanMonumentPieces.DoubleYRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class YZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public YZDoubleRoomFitHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         if (roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()]
            && !roomDefinition.connections[EnumFacing.NORTH.getIndex()].claimed
            && roomDefinition.hasOpening[EnumFacing.UP.getIndex()]
            && !roomDefinition.connections[EnumFacing.UP.getIndex()].claimed) {
            StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = roomDefinition.connections[EnumFacing.NORTH.getIndex()];
            return roomDefinition2.hasOpening[EnumFacing.UP.getIndex()] && !roomDefinition2.connections[EnumFacing.UP.getIndex()].claimed;
         } else {
            return false;
         }
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         roomDefinition.claimed = true;
         roomDefinition.connections[EnumFacing.NORTH.getIndex()].claimed = true;
         roomDefinition.connections[EnumFacing.UP.getIndex()].claimed = true;
         roomDefinition.connections[EnumFacing.NORTH.getIndex()].connections[EnumFacing.UP.getIndex()].claimed = true;
         return new StructureOceanMonumentPieces.DoubleYZRoom(enumFacing, roomDefinition, random2);
      }
   }

   public static class ZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
      public ZDoubleRoomFitHelper() {
      }

      @Override
      public boolean fits(StructureOceanMonumentPieces.RoomDefinition roomDefinition) {
         return roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()] && !roomDefinition.connections[EnumFacing.NORTH.getIndex()].claimed;
      }

      @Override
      public StructureOceanMonumentPieces.Piece create(EnumFacing enumFacing, StructureOceanMonumentPieces.RoomDefinition roomDefinition, Random random2) {
         StructureOceanMonumentPieces.RoomDefinition roomDefinition2 = roomDefinition;
         if (!roomDefinition.hasOpening[EnumFacing.NORTH.getIndex()] || roomDefinition.connections[EnumFacing.NORTH.getIndex()].claimed) {
            roomDefinition2 = roomDefinition.connections[EnumFacing.SOUTH.getIndex()];
         }

         roomDefinition2.claimed = true;
         roomDefinition2.connections[EnumFacing.NORTH.getIndex()].claimed = true;
         return new StructureOceanMonumentPieces.DoubleZRoom(enumFacing, roomDefinition2, random2);
      }
   }
}
