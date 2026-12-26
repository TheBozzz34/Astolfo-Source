package net.minecraft.client.util;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.JsonUtils;
import org.lwjgl.opengl.GL14;

public class JsonBlendingMode {
   private static JsonBlendingMode lastApplied = null;
   private final int srcColorFactor;
   private final int srcAlphaFactor;
   private final int destColorFactor;
   private final int destAlphaFactor;
   private final int blendFunction;
   private final boolean separateBlend;
   private final boolean opaque;

   private JsonBlendingMode(boolean bl, boolean bl2, int i, int j, int k, int l, int m) {
      this.separateBlend = bl;
      this.srcColorFactor = i;
      this.destColorFactor = j;
      this.srcAlphaFactor = k;
      this.destAlphaFactor = l;
      this.opaque = bl2;
      this.blendFunction = m;
   }

   public JsonBlendingMode() {
      this(false, true, 1, 0, 1, 0, 32774);
   }

   public JsonBlendingMode(int i, int j, int k) {
      this(false, false, i, j, i, j, k);
   }

   public JsonBlendingMode(int i, int j, int k, int l, int m) {
      this(true, false, i, j, k, l, m);
   }

   public void apply() {
      if (!this.equals(lastApplied)) {
         if (lastApplied == null || this.opaque != lastApplied.isOpaque()) {
            lastApplied = this;
            if (this.opaque) {
               GlStateManager.disableBlend();
               return;
            }

            GlStateManager.enableBlend();
         }

         GL14.glBlendEquation(this.blendFunction);
         if (this.separateBlend) {
            GlStateManager.tryBlendFuncSeparate(this.srcColorFactor, this.destColorFactor, this.srcAlphaFactor, this.destAlphaFactor);
         } else {
            GlStateManager.blendFunc(this.srcColorFactor, this.destColorFactor);
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof JsonBlendingMode)) {
         return false;
      }

      JsonBlendingMode jsonBlendingMode = (JsonBlendingMode)object;
      return this.blendFunction != jsonBlendingMode.blendFunction
         ? false
         : (
            this.destAlphaFactor != jsonBlendingMode.destAlphaFactor
               ? false
               : (
                  this.destColorFactor != jsonBlendingMode.destColorFactor
                     ? false
                     : (
                        this.opaque != jsonBlendingMode.opaque
                           ? false
                           : (
                              this.separateBlend != jsonBlendingMode.separateBlend
                                 ? false
                                 : (this.srcAlphaFactor != jsonBlendingMode.srcAlphaFactor ? false : this.srcColorFactor == jsonBlendingMode.srcColorFactor)
                           )
                     )
               )
         );
   }

   @Override
   public int hashCode() {
      int i = this.srcColorFactor;
      i = 31 * i + this.srcAlphaFactor;
      i = 31 * i + this.destColorFactor;
      i = 31 * i + this.destAlphaFactor;
      i = 31 * i + this.blendFunction;
      i = 31 * i + (this.separateBlend ? 1 : 0);
      return 31 * i + (this.opaque ? 1 : 0);
   }

   public boolean isOpaque() {
      return this.opaque;
   }

   public static JsonBlendingMode parseBlendNode(JsonObject jsonObject) {
      if (jsonObject == null) {
         return new JsonBlendingMode();
      }

      int i = 32774;
      int j = 1;
      int k = 0;
      int l = 1;
      int m = 0;
      boolean bl = true;
      boolean bl2 = false;
      if (JsonUtils.isString(jsonObject, "func")) {
         i = stringToBlendFunction(jsonObject.get("func").getAsString());
         if (i != 32774) {
            bl = false;
         }
      }

      if (JsonUtils.isString(jsonObject, "srcrgb")) {
         j = stringToBlendFactor(jsonObject.get("srcrgb").getAsString());
         if (j != 1) {
            bl = false;
         }
      }

      if (JsonUtils.isString(jsonObject, "dstrgb")) {
         k = stringToBlendFactor(jsonObject.get("dstrgb").getAsString());
         if (k != 0) {
            bl = false;
         }
      }

      if (JsonUtils.isString(jsonObject, "srcalpha")) {
         l = stringToBlendFactor(jsonObject.get("srcalpha").getAsString());
         if (l != 1) {
            bl = false;
         }

         bl2 = true;
      }

      if (JsonUtils.isString(jsonObject, "dstalpha")) {
         m = stringToBlendFactor(jsonObject.get("dstalpha").getAsString());
         if (m != 0) {
            bl = false;
         }

         bl2 = true;
      }

      return bl ? new JsonBlendingMode() : (bl2 ? new JsonBlendingMode(j, k, l, m, i) : new JsonBlendingMode(j, k, i));
   }

   private static int stringToBlendFunction(String string) {
      String string2 = string.trim().toLowerCase();
      return string2.equals("add")
         ? 32774
         : (
            string2.equals("subtract")
               ? 32778
               : (
                  string2.equals("reversesubtract")
                     ? 32779
                     : (string2.equals("reverse_subtract") ? 32779 : (string2.equals("min") ? 32775 : (string2.equals("max") ? 32776 : 32774)))
               )
         );
   }

   private static int stringToBlendFactor(String string) {
      String string2 = string.trim().toLowerCase();
      string2 = string2.replaceAll("_", "");
      string2 = string2.replaceAll("one", "1");
      string2 = string2.replaceAll("zero", "0");
      string2 = string2.replaceAll("minus", "-");
      return string2.equals("0")
         ? 0
         : (
            string2.equals("1")
               ? 1
               : (
                  string2.equals("srccolor")
                     ? 768
                     : (
                        string2.equals("1-srccolor")
                           ? 769
                           : (
                              string2.equals("dstcolor")
                                 ? 774
                                 : (
                                    string2.equals("1-dstcolor")
                                       ? 775
                                       : (
                                          string2.equals("srcalpha")
                                             ? 770
                                             : (string2.equals("1-srcalpha") ? 771 : (string2.equals("dstalpha") ? 772 : (string2.equals("1-dstalpha") ? 773 : -1)))
                                       )
                                 )
                           )
                     )
               )
         );
   }
}
