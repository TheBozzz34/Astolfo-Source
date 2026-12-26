package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuRecipient;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiSpectator extends Gui implements ISpectatorMenuRecipient {
   private static final ResourceLocation WIDGETS = new ResourceLocation("textures/gui/widgets.png");
   public static final ResourceLocation SPECTATOR_WIDGETS = new ResourceLocation("textures/gui/spectator_widgets.png");
   private final Minecraft mc;
   private long lastSelectionTime;
   private SpectatorMenu menu;

   public GuiSpectator(Minecraft mcIn) {
      this.mc = mcIn;
   }

   public void onHotbarSelected(int i) {
      this.lastSelectionTime = Minecraft.getSystemTime();
      if (this.menu != null) {
         this.menu.selectSlot(i);
      } else {
         this.menu = new SpectatorMenu(this);
      }
   }

   private float getHotbarAlpha() {
      long l = this.lastSelectionTime - Minecraft.getSystemTime() + 5000L;
      return MathHelper.clamp_float((float)l / 2000.0F, 0.0F, 1.0F);
   }

   public void renderTooltip(ScaledResolution scaledResolution, float f) {
      if (this.menu != null) {
         float g = this.getHotbarAlpha();
         if (g <= 0.0F) {
            this.menu.exit();
         } else {
            int i = scaledResolution.getScaledWidth() / 2;
            float h = this.zLevel;
            this.zLevel = -90.0F;
            float f2 = scaledResolution.getScaledHeight() - 22.0F * g;
            SpectatorDetails spectatorDetails = this.menu.getCurrentPage();
            this.renderPage(scaledResolution, g, i, f2, spectatorDetails);
            this.zLevel = h;
         }
      }
   }

   public void renderPage(ScaledResolution scaledResolution, float f, int i, float g, SpectatorDetails spectatorDetails) {
      GlStateManager.enableRescaleNormal();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(1.0F, 1.0F, 1.0F, f);
      this.mc.getTextureManager().bindTexture(WIDGETS);
      this.drawTexturedModalRect(i - 91, g, 0, 0, 182, 22);
      if (spectatorDetails.getSelectedSlot() >= 0) {
         this.drawTexturedModalRect(i - 91 - 1 + spectatorDetails.getSelectedSlot() * 20, g - 1.0F, 0, 22, 24, 22);
      }

      RenderHelper.enableGUIStandardItemLighting();

      for (int j = 0; j < 9; j++) {
         this.renderSlot(j, scaledResolution.getScaledWidth() / 2 - 90 + j * 20 + 2, g + 3.0F, f, spectatorDetails.getObject(j));
      }

      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableRescaleNormal();
      GlStateManager.disableBlend();
   }

   private void renderSlot(int i, int j, float f, float g, ISpectatorMenuObject iSpectatorMenuObject) {
      this.mc.getTextureManager().bindTexture(SPECTATOR_WIDGETS);
      if (iSpectatorMenuObject != SpectatorMenu.EMPTY_SLOT) {
         int k = (int)(g * 255.0F);
         GlStateManager.pushMatrix();
         GlStateManager.translate(j, f, 0.0F);
         float h = iSpectatorMenuObject.isEnabled() ? 1.0F : 0.25F;
         GlStateManager.color(h, h, h, g);
         iSpectatorMenuObject.renderIcon(h, k);
         GlStateManager.popMatrix();
         String string = String.valueOf(GameSettings.getKeyDisplayString(this.mc.gameSettings.keyBindsHotbar[i].getKeyCode()));
         if (k > 3 && iSpectatorMenuObject.isEnabled()) {
            this.mc
               .fontRendererObj
               .drawStringWithShadow(string, j + 19 - 2 - this.mc.fontRendererObj.getStringWidth(string), f + 6.0F + 3.0F, 16777215 + (k << 24));
         }
      }
   }

   public void renderSelectedItem(ScaledResolution scaledResolution) {
      int i = (int)(this.getHotbarAlpha() * 255.0F);
      if (i > 3 && this.menu != null) {
         ISpectatorMenuObject iSpectatorMenuObject = this.menu.getSelectedItem();
         String string = iSpectatorMenuObject != SpectatorMenu.EMPTY_SLOT
            ? iSpectatorMenuObject.getSpectatorName().getFormattedText()
            : this.menu.getSelectedCategory().getPrompt().getFormattedText();
         if (string != null) {
            int j = (scaledResolution.getScaledWidth() - this.mc.fontRendererObj.getStringWidth(string)) / 2;
            int k = scaledResolution.getScaledHeight() - 35;
            GlStateManager.pushMatrix();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            this.mc.fontRendererObj.drawStringWithShadow(string, j, k, 16777215 + (i << 24));
            GlStateManager.disableBlend();
            GlStateManager.popMatrix();
         }
      }
   }

   @Override
   public void onSpectatorMenuClosed(SpectatorMenu spectatorMenu) {
      this.menu = null;
      this.lastSelectionTime = 0L;
   }

   public boolean isMenuActive() {
      return this.menu != null;
   }

   public void onMouseScroll(int i) {
      int j = this.menu.getSelectedSlot() + i;

      while (j >= 0 && j <= 8 && (this.menu.getItem(j) == SpectatorMenu.EMPTY_SLOT || !this.menu.getItem(j).isEnabled())) {
         j += i;
      }

      if (j >= 0 && j <= 8) {
         this.menu.selectSlot(j);
         this.lastSelectionTime = Minecraft.getSystemTime();
      }
   }

   public void onMiddleClick() {
      this.lastSelectionTime = Minecraft.getSystemTime();
      if (this.isMenuActive()) {
         int i = this.menu.getSelectedSlot();
         if (i != -1) {
            this.menu.selectSlot(i);
         }
      } else {
         this.menu = new SpectatorMenu(this);
      }
   }
}
