package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;

public class GuiListButton extends GuiButton {
   private boolean value;
   private String localizationStr;
   private final GuiPageButtonList.GuiResponder guiResponder;

   public GuiListButton(GuiPageButtonList.GuiResponder responder, int i, int j, int k, String string, boolean bl) {
      super(i, j, k, 150, 20, "");
      this.localizationStr = string;
      this.value = bl;
      this.displayString = this.buildDisplayString();
      this.guiResponder = responder;
   }

   private String buildDisplayString() {
      return I18n.format(this.localizationStr) + ": " + (this.value ? I18n.format("gui.yes") : I18n.format("gui.no"));
   }

   public void setValue(boolean bl) {
      this.value = bl;
      this.displayString = this.buildDisplayString();
      this.guiResponder.setEntryValue(this.id, bl);
   }

   @Override
   public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
      if (super.mousePressed(mc, mouseX, mouseY)) {
         this.value = !this.value;
         this.displayString = this.buildDisplayString();
         this.guiResponder.setEntryValue(this.id, this.value);
         return true;
      } else {
         return false;
      }
   }
}
