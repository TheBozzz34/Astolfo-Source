package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class GuiLabel extends Gui {
   public int width = 200;
   public int height = 20;
   public int x;
   public int y;
   private List<String> labels;
   public int id;
   private boolean centered;
   public boolean visible = true;
   private boolean labelBgEnabled;
   private int textColor;
   private int backColor;
   private int ulColor;
   private int brColor;
   private FontRenderer fontRenderer;
   private int border;

   public GuiLabel(FontRenderer fontRendererObj, int i, int j, int k, int l, int m, int n) {
      this.fontRenderer = fontRendererObj;
      this.id = i;
      this.x = j;
      this.y = k;
      this.width = l;
      this.height = m;
      this.labels = Lists.newArrayList();
      this.centered = false;
      this.labelBgEnabled = false;
      this.textColor = n;
      this.backColor = -1;
      this.ulColor = -1;
      this.brColor = -1;
      this.border = 0;
   }

   public void addLine(String string) {
      this.labels.add(I18n.format(string));
   }

   public GuiLabel setCentered() {
      this.centered = true;
      return this;
   }

   public void drawLabel(Minecraft mc, int mouseX, int mouseY) {
      if (this.visible) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         this.drawLabelBackground(mc, mouseX, mouseY);
         int i = this.y + this.height / 2 + this.border / 2;
         int j = i - this.labels.size() * 10 / 2;

         for (int k = 0; k < this.labels.size(); k++) {
            if (this.centered) {
               this.drawCenteredString(this.fontRenderer, this.labels.get(k), this.x + this.width / 2, j + k * 10, this.textColor);
            } else {
               this.drawString(this.fontRenderer, this.labels.get(k), this.x, j + k * 10, this.textColor);
            }
         }
      }
   }

   public void drawLabelBackground(Minecraft mcIn, int i, int j) {
      if (this.labelBgEnabled) {
         int k = this.width + this.border * 2;
         int l = this.height + this.border * 2;
         int m = this.x - this.border;
         int n = this.y - this.border;
         drawRect(m, n, m + k, n + l, this.backColor);
         drawHorizontalLine(m, m + k, n, this.ulColor);
         drawHorizontalLine(m, m + k, n + l, this.brColor);
         drawVerticalLine(m, n, n + l, this.ulColor);
         drawVerticalLine(m + k, n, n + l, this.brColor);
      }
   }
}
