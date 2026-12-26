package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionsRowList extends GuiListExtended {
   private final List<GuiOptionsRowList.Row> options = Lists.newArrayList();

   public GuiOptionsRowList(Minecraft mcIn, int i, int j, int k, int l, int m, GameSettings.Options... optionss) {
      super(mcIn, i, j, k, l, m);
      this.centerListVertically = false;

      for (int n = 0; n < optionss.length; n += 2) {
         GameSettings.Options options2 = optionss[n];
         GameSettings.Options options3 = n < optionss.length - 1 ? optionss[n + 1] : null;
         GuiButton guiButton = this.createButton(mcIn, i / 2 - 155, 0, options2);
         GuiButton guiButton2 = this.createButton(mcIn, i / 2 - 155 + 160, 0, options3);
         this.options.add(new GuiOptionsRowList.Row(guiButton, guiButton2));
      }
   }

   private GuiButton createButton(Minecraft mcIn, int i, int j, GameSettings.Options options) {
      if (options == null) {
         return null;
      }

      int k = options.returnEnumOrdinal();
      return options.getEnumFloat()
         ? new GuiOptionSlider(k, i, j, options)
         : new GuiOptionButton(k, i, j, options, mcIn.gameSettings.getKeyBinding(options));
   }

   public GuiOptionsRowList.Row getListEntry(int index) {
      return this.options.get(index);
   }

   @Override
   public int getSize() {
      return this.options.size();
   }

   @Override
   public int getListWidth() {
      return 400;
   }

   @Override
   public int getScrollBarX() {
      return super.getScrollBarX() + 32;
   }

   public static class Row implements GuiListExtended.IGuiListEntry {
      private final Minecraft client = Minecraft.getMinecraft();
      private final GuiButton buttonA;
      private final GuiButton buttonB;

      public Row(GuiButton guiButton, GuiButton guiButton2) {
         this.buttonA = guiButton;
         this.buttonB = guiButton2;
      }

      @Override
      public void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeightIn, int mouseXIn, int mouseYIn, boolean isSelected) {
         if (this.buttonA != null) {
            this.buttonA.yPosition = y;
            this.buttonA.drawButton(this.client, mouseXIn, mouseYIn);
         }

         if (this.buttonB != null) {
            this.buttonB.yPosition = y;
            this.buttonB.drawButton(this.client, mouseXIn, mouseYIn);
         }
      }

      @Override
      public boolean mousePressed(int slotIndex, int i, int j, int k, int l, int m) {
         if (this.buttonA.mousePressed(this.client, i, j)) {
            if (this.buttonA instanceof GuiOptionButton) {
               this.client.gameSettings.setOptionValue(((GuiOptionButton)this.buttonA).returnEnumOptions(), 1);
               this.buttonA.displayString = this.client.gameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(this.buttonA.id));
            }

            return true;
         } else if (this.buttonB != null && this.buttonB.mousePressed(this.client, i, j)) {
            if (this.buttonB instanceof GuiOptionButton) {
               this.client.gameSettings.setOptionValue(((GuiOptionButton)this.buttonB).returnEnumOptions(), 1);
               this.buttonB.displayString = this.client.gameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(this.buttonB.id));
            }

            return true;
         } else {
            return false;
         }
      }

      @Override
      public void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY) {
         if (this.buttonA != null) {
            this.buttonA.mouseReleased(x, y);
         }

         if (this.buttonB != null) {
            this.buttonB.mouseReleased(x, y);
         }
      }

      @Override
      public void setSelected(int i, int j, int k) {
      }
   }
}
