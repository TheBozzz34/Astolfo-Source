package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Vector3f;

public class ItemModelGenerator {
   public static final List<String> LAYERS = Lists.newArrayList("layer0", "layer1", "layer2", "layer3", "layer4");

   public ModelBlock makeItemModel(TextureMap textureMapIn, ModelBlock blockModel) {
      HashMap hashMap = Maps.newHashMap();
      ArrayList arrayList = Lists.newArrayList();

      for (int i = 0; i < LAYERS.size(); i++) {
         String string = LAYERS.get(i);
         if (!blockModel.isTexturePresent(string)) {
            break;
         }

         String string2 = blockModel.resolveTextureName(string);
         hashMap.put(string, string2);
         TextureAtlasSprite textureAtlasSprite = textureMapIn.getAtlasSprite(new ResourceLocation(string2).toString());
         arrayList.addAll(this.getBlockParts(i, string, textureAtlasSprite));
      }

      if (arrayList.isEmpty()) {
         return null;
      }

      hashMap.put("particle", blockModel.isTexturePresent("particle") ? blockModel.resolveTextureName("particle") : (String)hashMap.get("layer0"));
      return new ModelBlock(arrayList, hashMap, false, false, blockModel.getAllTransforms());
   }

   private List<BlockPart> getBlockParts(int i, String string, TextureAtlasSprite textureAtlasSprite) {
      HashMap hashMap = Maps.newHashMap();
      hashMap.put(EnumFacing.SOUTH, new BlockPartFace((EnumFacing)null, i, string, new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)));
      hashMap.put(EnumFacing.NORTH, new BlockPartFace((EnumFacing)null, i, string, new BlockFaceUV(new float[]{16.0F, 0.0F, 0.0F, 16.0F}, 0)));
      ArrayList arrayList = Lists.newArrayList();
      arrayList.add(new BlockPart(new Vector3f(0.0F, 0.0F, 7.5F), new Vector3f(16.0F, 16.0F, 8.5F), hashMap, (BlockPartRotation)null, true));
      arrayList.addAll(this.getBlockParts(textureAtlasSprite, string, i));
      return arrayList;
   }

   private List<BlockPart> getBlockParts(TextureAtlasSprite textureAtlasSprite, String string, int i) {
      float f = textureAtlasSprite.getIconWidth();
      float g = textureAtlasSprite.getIconHeight();
      ArrayList arrayList = Lists.newArrayList();

      for (ItemModelGenerator.Span span : this.getSpans(textureAtlasSprite)) {
         float h = 0.0F;
         float f2 = 0.0F;
         float f3 = 0.0F;
         float f4 = 0.0F;
         float f5 = 0.0F;
         float f6 = 0.0F;
         float f7 = 0.0F;
         float f8 = 0.0F;
         float f9 = 0.0F;
         float f10 = 0.0F;
         float f11 = span.getMin();
         float f12 = span.getMax();
         float f13 = span.getAnchor();
         ItemModelGenerator.SpanFacing spanFacing = span.getFacing();
         switch (spanFacing) {
            case UP:
               f5 = f11;
               h = f11;
               f3 = f6 = f12 + 1.0F;
               f7 = f13;
               f2 = f13;
               f8 = f13;
               f4 = f13;
               f9 = 16.0F / f;
               f10 = 16.0F / (g - 1.0F);
               break;
            case DOWN:
               f8 = f13;
               f7 = f13;
               f5 = f11;
               h = f11;
               f3 = f6 = f12 + 1.0F;
               f2 = f13 + 1.0F;
               f4 = f13 + 1.0F;
               f9 = 16.0F / f;
               f10 = 16.0F / (g - 1.0F);
               break;
            case LEFT:
               f5 = f13;
               h = f13;
               f6 = f13;
               f3 = f13;
               f8 = f11;
               f2 = f11;
               f4 = f7 = f12 + 1.0F;
               f9 = 16.0F / (f - 1.0F);
               f10 = 16.0F / g;
               break;
            case RIGHT:
               f6 = f13;
               f5 = f13;
               h = f13 + 1.0F;
               f3 = f13 + 1.0F;
               f8 = f11;
               f2 = f11;
               f4 = f7 = f12 + 1.0F;
               f9 = 16.0F / (f - 1.0F);
               f10 = 16.0F / g;
         }

         float f14 = 16.0F / f;
         float f15 = 16.0F / g;
         h *= f14;
         f3 *= f14;
         f2 *= f15;
         f4 *= f15;
         f2 = 16.0F - f2;
         f4 = 16.0F - f4;
         f5 *= f9;
         f6 *= f9;
         f7 *= f10;
         f8 *= f10;
         HashMap hashMap = Maps.newHashMap();
         hashMap.put(spanFacing.getFacing(), new BlockPartFace((EnumFacing)null, i, string, new BlockFaceUV(new float[]{f5, f7, f6, f8}, 0)));
         switch (spanFacing) {
            case UP:
               arrayList.add(new BlockPart(new Vector3f(h, f2, 7.5F), new Vector3f(f3, f2, 8.5F), hashMap, (BlockPartRotation)null, true));
               break;
            case DOWN:
               arrayList.add(new BlockPart(new Vector3f(h, f4, 7.5F), new Vector3f(f3, f4, 8.5F), hashMap, (BlockPartRotation)null, true));
               break;
            case LEFT:
               arrayList.add(new BlockPart(new Vector3f(h, f2, 7.5F), new Vector3f(h, f4, 8.5F), hashMap, (BlockPartRotation)null, true));
               break;
            case RIGHT:
               arrayList.add(new BlockPart(new Vector3f(f3, f2, 7.5F), new Vector3f(f3, f4, 8.5F), hashMap, (BlockPartRotation)null, true));
         }
      }

      return arrayList;
   }

   private List<ItemModelGenerator.Span> getSpans(TextureAtlasSprite textureAtlasSprite) {
      int i = textureAtlasSprite.getIconWidth();
      int j = textureAtlasSprite.getIconHeight();
      ArrayList arrayList = Lists.newArrayList();

      for (int k = 0; k < textureAtlasSprite.getFrameCount(); k++) {
         int[] ints = textureAtlasSprite.getFrameTextureData(k)[0];

         for (int l = 0; l < j; l++) {
            for (int m = 0; m < i; m++) {
               boolean bl = !this.isTransparent(ints, m, l, i, j);
               this.checkTransition(ItemModelGenerator.SpanFacing.UP, arrayList, ints, m, l, i, j, bl);
               this.checkTransition(ItemModelGenerator.SpanFacing.DOWN, arrayList, ints, m, l, i, j, bl);
               this.checkTransition(ItemModelGenerator.SpanFacing.LEFT, arrayList, ints, m, l, i, j, bl);
               this.checkTransition(ItemModelGenerator.SpanFacing.RIGHT, arrayList, ints, m, l, i, j, bl);
            }
         }
      }

      return arrayList;
   }

   private void checkTransition(
      ItemModelGenerator.SpanFacing spanFacing, List<ItemModelGenerator.Span> list, int[] ints, int i, int j, int k, int l, boolean bl
   ) {
      boolean bl2 = this.isTransparent(ints, i + spanFacing.getXOffset(), j + spanFacing.getYOffset(), k, l) && bl;
      if (bl2) {
         this.createOrExpandSpan(list, spanFacing, i, j);
      }
   }

   private void createOrExpandSpan(List<ItemModelGenerator.Span> list, ItemModelGenerator.SpanFacing spanFacing, int i, int j) {
      ItemModelGenerator.Span span = null;

      for (ItemModelGenerator.Span span2 : list) {
         if (span2.getFacing() == spanFacing) {
            int k = spanFacing.isHorizontal() ? j : i;
            if (span2.getAnchor() == k) {
               span = span2;
               break;
            }
         }
      }

      int l = spanFacing.isHorizontal() ? j : i;
      int m = spanFacing.isHorizontal() ? i : j;
      if (span == null) {
         list.add(new ItemModelGenerator.Span(spanFacing, m, l));
      } else {
         span.expand(m);
      }
   }

   private boolean isTransparent(int[] ints, int i, int j, int k, int l) {
      return i >= 0 && j >= 0 && i < k && j < l ? (ints[j * k + i] >> 24 & 0xFF) == 0 : true;
   }

   public static class Span {
      private final ItemModelGenerator.SpanFacing spanFacing;
      private int min;
      private int max;
      private final int anchor;

      public Span(ItemModelGenerator.SpanFacing spanFacingIn, int i, int j) {
         this.spanFacing = spanFacingIn;
         this.min = i;
         this.max = i;
         this.anchor = j;
      }

      public void expand(int i) {
         if (i < this.min) {
            this.min = i;
         } else if (i > this.max) {
            this.max = i;
         }
      }

      public ItemModelGenerator.SpanFacing getFacing() {
         return this.spanFacing;
      }

      public int getMin() {
         return this.min;
      }

      public int getMax() {
         return this.max;
      }

      public int getAnchor() {
         return this.anchor;
      }
   }

   public enum SpanFacing {
      UP(EnumFacing.UP, 0, -1),
      DOWN(EnumFacing.DOWN, 0, 1),
      LEFT(EnumFacing.EAST, -1, 0),
      RIGHT(EnumFacing.WEST, 1, 0);

      private final EnumFacing facing;
      private final int xOffset;
      private final int yOffset;

      SpanFacing(EnumFacing facing, int j, int k) {
         this.facing = facing;
         this.xOffset = j;
         this.yOffset = k;
      }

      public EnumFacing getFacing() {
         return this.facing;
      }

      public int getXOffset() {
         return this.xOffset;
      }

      public int getYOffset() {
         return this.yOffset;
      }

      private boolean isHorizontal() {
         return this == DOWN || this == UP;
      }
   }
}
