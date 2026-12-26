package net.minecraft.client.gui;

import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.IntHashMap;

public class GuiPageButtonList extends GuiListExtended {
   private final List<GuiPageButtonList.GuiEntry> entries = Lists.newArrayList();
   private final IntHashMap<Gui> componentMap = new IntHashMap<>();
   private final List<GuiTextField> editBoxes = Lists.newArrayList();
   private final GuiPageButtonList.GuiListEntry[][] pages;
   private int page;
   private GuiPageButtonList.GuiResponder responder;
   private Gui focusedControl;

   public GuiPageButtonList(
      Minecraft mcIn,
      int widthIn,
      int heightIn,
      int topIn,
      int bottomIn,
      int slotHeightIn,
      GuiPageButtonList.GuiResponder guiResponder,
      GuiPageButtonList.GuiListEntry[]... guiListEntrys
   ) {
      super(mcIn, widthIn, heightIn, topIn, bottomIn, slotHeightIn);
      this.responder = guiResponder;
      this.pages = guiListEntrys;
      this.centerListVertically = false;
      this.populateComponents();
      this.populateEntries();
   }

   private void populateComponents() {
      for (GuiPageButtonList.GuiListEntry[] guiListEntrys : this.pages) {
         for (int i = 0; i < guiListEntrys.length; i += 2) {
            GuiPageButtonList.GuiListEntry guiListEntry = guiListEntrys[i];
            GuiPageButtonList.GuiListEntry guiListEntry2 = i < guiListEntrys.length - 1 ? guiListEntrys[i + 1] : null;
            Gui gui = this.createEntry(guiListEntry, 0, guiListEntry2 == null);
            Gui gui2 = this.createEntry(guiListEntry2, 160, guiListEntry == null);
            GuiPageButtonList.GuiEntry guiEntry = new GuiPageButtonList.GuiEntry(gui, gui2);
            this.entries.add(guiEntry);
            if (guiListEntry != null && gui != null) {
               this.componentMap.addKey(guiListEntry.getId(), gui);
               if (gui instanceof GuiTextField) {
                  this.editBoxes.add((GuiTextField)gui);
               }
            }

            if (guiListEntry2 != null && gui2 != null) {
               this.componentMap.addKey(guiListEntry2.getId(), gui2);
               if (gui2 instanceof GuiTextField) {
                  this.editBoxes.add((GuiTextField)gui2);
               }
            }
         }
      }
   }

   private void populateEntries() {
      this.entries.clear();

      for (int i = 0; i < this.pages[this.page].length; i += 2) {
         GuiPageButtonList.GuiListEntry guiListEntry = this.pages[this.page][i];
         GuiPageButtonList.GuiListEntry guiListEntry2 = i < this.pages[this.page].length - 1 ? this.pages[this.page][i + 1] : null;
         Gui gui = this.componentMap.lookup(guiListEntry.getId());
         Gui gui2 = guiListEntry2 != null ? this.componentMap.lookup(guiListEntry2.getId()) : null;
         GuiPageButtonList.GuiEntry guiEntry = new GuiPageButtonList.GuiEntry(gui, gui2);
         this.entries.add(guiEntry);
      }
   }

   public void setPage(int i) {
      if (i != this.page) {
         int j = this.page;
         this.page = i;
         this.populateEntries();
         this.markVisibility(j, i);
         this.amountScrolled = 0.0F;
      }
   }

   public int getPage() {
      return this.page;
   }

   public int getPageCount() {
      return this.pages.length;
   }

   public Gui getFocusedControl() {
      return this.focusedControl;
   }

   public void previousPage() {
      if (this.page > 0) {
         this.setPage(this.page - 1);
      }
   }

   public void nextPage() {
      if (this.page < this.pages.length - 1) {
         this.setPage(this.page + 1);
      }
   }

   public Gui getComponent(int i) {
      return this.componentMap.lookup(i);
   }

   private void markVisibility(int i, int j) {
      for (GuiPageButtonList.GuiListEntry guiListEntry : this.pages[i]) {
         if (guiListEntry != null) {
            this.setComponentVisibility(this.componentMap.lookup(guiListEntry.getId()), false);
         }
      }

      for (GuiPageButtonList.GuiListEntry guiListEntry2 : this.pages[j]) {
         if (guiListEntry2 != null) {
            this.setComponentVisibility(this.componentMap.lookup(guiListEntry2.getId()), true);
         }
      }
   }

   private void setComponentVisibility(Gui gui, boolean bl) {
      if (gui instanceof GuiButton) {
         ((GuiButton)gui).visible = bl;
      } else if (gui instanceof GuiTextField) {
         ((GuiTextField)gui).setVisible(bl);
      } else if (gui instanceof GuiLabel) {
         ((GuiLabel)gui).visible = bl;
      }
   }

   private Gui createEntry(GuiPageButtonList.GuiListEntry guiListEntry, int i, boolean bl) {
      return guiListEntry instanceof GuiPageButtonList.GuiSlideEntry
         ? this.createSlider(this.width / 2 - 155 + i, 0, (GuiPageButtonList.GuiSlideEntry)guiListEntry)
         : (
            guiListEntry instanceof GuiPageButtonList.GuiButtonEntry
               ? this.createButton(this.width / 2 - 155 + i, 0, (GuiPageButtonList.GuiButtonEntry)guiListEntry)
               : (
                  guiListEntry instanceof GuiPageButtonList.EditBoxEntry
                     ? this.createTextField(this.width / 2 - 155 + i, 0, (GuiPageButtonList.EditBoxEntry)guiListEntry)
                     : (
                        guiListEntry instanceof GuiPageButtonList.GuiLabelEntry
                           ? this.createLabel(this.width / 2 - 155 + i, 0, (GuiPageButtonList.GuiLabelEntry)guiListEntry, bl)
                           : null
                     )
               )
         );
   }

   public void setActive(boolean bl) {
      for (GuiPageButtonList.GuiEntry guiEntry : this.entries) {
         if (guiEntry.component1 instanceof GuiButton) {
            ((GuiButton)guiEntry.component1).enabled = bl;
         }

         if (guiEntry.component2 instanceof GuiButton) {
            ((GuiButton)guiEntry.component2).enabled = bl;
         }
      }
   }

   @Override
   public boolean mouseClicked(int mouseX, int mouseY, int mouseEvent) {
      boolean bl = super.mouseClicked(mouseX, mouseY, mouseEvent);
      int i = this.getSlotIndexFromScreenCoords(mouseX, mouseY);
      if (i >= 0) {
         GuiPageButtonList.GuiEntry guiEntry = this.getListEntry(i);
         if (this.focusedControl != guiEntry.focusedControl && this.focusedControl != null && this.focusedControl instanceof GuiTextField) {
            ((GuiTextField)this.focusedControl).setFocused(false);
         }

         this.focusedControl = guiEntry.focusedControl;
      }

      return bl;
   }

   private GuiSlider createSlider(int i, int j, GuiPageButtonList.GuiSlideEntry guiSlideEntry) {
      GuiSlider guiSlider = new GuiSlider(
         this.responder,
         guiSlideEntry.getId(),
         i,
         j,
         guiSlideEntry.getCaption(),
         guiSlideEntry.getMinValue(),
         guiSlideEntry.getMaxValue(),
         guiSlideEntry.getInitalValue(),
         guiSlideEntry.getFormatter()
      );
      guiSlider.visible = guiSlideEntry.shouldStartVisible();
      return guiSlider;
   }

   private GuiListButton createButton(int i, int j, GuiPageButtonList.GuiButtonEntry guiButtonEntry) {
      GuiListButton guiListButton = new GuiListButton(this.responder, guiButtonEntry.getId(), i, j, guiButtonEntry.getCaption(), guiButtonEntry.getInitialValue());
      guiListButton.visible = guiButtonEntry.shouldStartVisible();
      return guiListButton;
   }

   private GuiTextField createTextField(int i, int j, GuiPageButtonList.EditBoxEntry editBoxEntry) {
      GuiTextField guiTextField = new GuiTextField(editBoxEntry.getId(), this.mc.fontRendererObj, i, j, 150, 20);
      guiTextField.setText(editBoxEntry.getCaption());
      guiTextField.setGuiResponder(this.responder);
      guiTextField.setVisible(editBoxEntry.shouldStartVisible());
      guiTextField.setValidator(editBoxEntry.getFilter());
      return guiTextField;
   }

   private GuiLabel createLabel(int i, int j, GuiPageButtonList.GuiLabelEntry guiLabelEntry, boolean bl) {
      GuiLabel guiLabel;
      if (bl) {
         guiLabel = new GuiLabel(this.mc.fontRendererObj, guiLabelEntry.getId(), i, j, this.width - i * 2, 20, -1);
      } else {
         guiLabel = new GuiLabel(this.mc.fontRendererObj, guiLabelEntry.getId(), i, j, 150, 20, -1);
      }

      guiLabel.visible = guiLabelEntry.shouldStartVisible();
      guiLabel.addLine(guiLabelEntry.getCaption());
      guiLabel.setCentered();
      return guiLabel;
   }

   public void onKeyPressed(char c, int i) {
      if (this.focusedControl instanceof GuiTextField) {
         GuiTextField guiTextField = (GuiTextField)this.focusedControl;
         if (!GuiScreen.isKeyComboCtrlV(i)) {
            if (i == 15) {
               guiTextField.setFocused(false);
               int j = this.editBoxes.indexOf(this.focusedControl);
               if (GuiScreen.isShiftKeyDown()) {
                  if (j == 0) {
                     j = this.editBoxes.size() - 1;
                  } else {
                     j--;
                  }
               } else if (j == this.editBoxes.size() - 1) {
                  j = 0;
               } else {
                  j++;
               }

               this.focusedControl = this.editBoxes.get(j);
               guiTextField = (GuiTextField)this.focusedControl;
               guiTextField.setFocused(true);
               int k = guiTextField.yPosition + this.slotHeight;
               int l = guiTextField.yPosition;
               if (k > this.bottom) {
                  this.amountScrolled = this.amountScrolled + (k - this.bottom);
               } else if (l < this.top) {
                  this.amountScrolled = l;
               }
            } else {
               guiTextField.textboxKeyTyped(c, i);
            }
         } else {
            String string = GuiScreen.getClipboardString();
            String[] strings = string.split(";");
            int m = this.editBoxes.indexOf(this.focusedControl);
            int n = m;

            for (String string2 : strings) {
               this.editBoxes.get(n).setText(string2);
               if (n == this.editBoxes.size() - 1) {
                  n = 0;
               } else {
                  n++;
               }

               if (n == m) {
                  break;
               }
            }
         }
      }
   }

   public GuiPageButtonList.GuiEntry getListEntry(int index) {
      return this.entries.get(index);
   }

   @Override
   public int getSize() {
      return this.entries.size();
   }

   @Override
   public int getListWidth() {
      return 400;
   }

   @Override
   public int getScrollBarX() {
      return super.getScrollBarX() + 32;
   }

   public static class EditBoxEntry extends GuiPageButtonList.GuiListEntry {
      private final Predicate<String> filter;

      public EditBoxEntry(int i, String string, boolean bl, Predicate<String> predicate) {
         super(i, string, bl);
         this.filter = Objects.firstNonNull(predicate, Predicates.alwaysTrue());
      }

      public Predicate<String> getFilter() {
         return this.filter;
      }
   }

   public static class GuiButtonEntry extends GuiPageButtonList.GuiListEntry {
      private final boolean initialValue;

      public GuiButtonEntry(int i, String string, boolean bl, boolean bl2) {
         super(i, string, bl);
         this.initialValue = bl2;
      }

      public boolean getInitialValue() {
         return this.initialValue;
      }
   }

   public static class GuiEntry implements GuiListExtended.IGuiListEntry {
      private final Minecraft client = Minecraft.getMinecraft();
      private final Gui component1;
      private final Gui component2;
      private Gui focusedControl;

      public GuiEntry(Gui gui, Gui gui2) {
         this.component1 = gui;
         this.component2 = gui2;
      }

      public Gui getComponent1() {
         return this.component1;
      }

      public Gui getComponent2() {
         return this.component2;
      }

      @Override
      public void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeightIn, int mouseXIn, int mouseYIn, boolean isSelected) {
         this.renderComponent(this.component1, y, mouseXIn, mouseYIn, false);
         this.renderComponent(this.component2, y, mouseXIn, mouseYIn, false);
      }

      private void renderComponent(Gui gui, int i, int j, int k, boolean bl) {
         if (gui != null) {
            if (gui instanceof GuiButton) {
               this.renderButton((GuiButton)gui, i, j, k, bl);
            } else if (gui instanceof GuiTextField) {
               this.renderTextField((GuiTextField)gui, i, bl);
            } else if (gui instanceof GuiLabel) {
               this.renderLabel((GuiLabel)gui, i, j, k, bl);
            }
         }
      }

      private void renderButton(GuiButton guiButton, int i, int j, int k, boolean bl) {
         guiButton.yPosition = i;
         if (!bl) {
            guiButton.drawButton(this.client, j, k);
         }
      }

      private void renderTextField(GuiTextField guiTextField, int i, boolean bl) {
         guiTextField.yPosition = i;
         if (!bl) {
            guiTextField.drawTextBox();
         }
      }

      private void renderLabel(GuiLabel guiLabel, int i, int j, int k, boolean bl) {
         guiLabel.y = i;
         if (!bl) {
            guiLabel.drawLabel(this.client, j, k);
         }
      }

      @Override
      public void setSelected(int i, int j, int k) {
         this.renderComponent(this.component1, k, 0, 0, true);
         this.renderComponent(this.component2, k, 0, 0, true);
      }

      @Override
      public boolean mousePressed(int slotIndex, int i, int j, int k, int l, int m) {
         boolean bl = this.clickComponent(this.component1, i, j, k);
         boolean bl2 = this.clickComponent(this.component2, i, j, k);
         return bl || bl2;
      }

      private boolean clickComponent(Gui gui, int i, int j, int k) {
         if (gui == null) {
            return false;
         }

         if (gui instanceof GuiButton) {
            return this.clickButton((GuiButton)gui, i, j, k);
         }

         if (gui instanceof GuiTextField) {
            this.clickTextField((GuiTextField)gui, i, j, k);
         }

         return false;
      }

      private boolean clickButton(GuiButton guiButton, int i, int j, int k) {
         boolean bl = guiButton.mousePressed(this.client, i, j);
         if (bl) {
            this.focusedControl = guiButton;
         }

         return bl;
      }

      private void clickTextField(GuiTextField guiTextField, int i, int j, int k) {
         guiTextField.mouseClicked(i, j, k);
         if (guiTextField.isFocused()) {
            this.focusedControl = guiTextField;
         }
      }

      @Override
      public void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY) {
         this.releaseComponent(this.component1, x, y, mouseEvent);
         this.releaseComponent(this.component2, x, y, mouseEvent);
      }

      private void releaseComponent(Gui gui, int i, int j, int k) {
         if (gui != null && gui instanceof GuiButton) {
            this.releaseButton((GuiButton)gui, i, j, k);
         }
      }

      private void releaseButton(GuiButton guiButton, int i, int j, int k) {
         guiButton.mouseReleased(i, j);
      }
   }

   public static class GuiLabelEntry extends GuiPageButtonList.GuiListEntry {
      public GuiLabelEntry(int i, String string, boolean bl) {
         super(i, string, bl);
      }
   }

   public static class GuiListEntry {
      private final int id;
      private final String caption;
      private final boolean startVisible;

      public GuiListEntry(int i, String string, boolean bl) {
         this.id = i;
         this.caption = string;
         this.startVisible = bl;
      }

      public int getId() {
         return this.id;
      }

      public String getCaption() {
         return this.caption;
      }

      public boolean shouldStartVisible() {
         return this.startVisible;
      }
   }

   public interface GuiResponder {
      void setEntryValue(int i, boolean bl);

      void onTick(int id, float value);

      void setEntryValue(int i, String string);
   }

   public static class GuiSlideEntry extends GuiPageButtonList.GuiListEntry {
      private final GuiSlider.FormatHelper formatter;
      private final float minValue;
      private final float maxValue;
      private final float initialValue;

      public GuiSlideEntry(int i, String string, boolean bl, GuiSlider.FormatHelper formatHelper, float f, float g, float h) {
         super(i, string, bl);
         this.formatter = formatHelper;
         this.minValue = f;
         this.maxValue = g;
         this.initialValue = h;
      }

      public GuiSlider.FormatHelper getFormatter() {
         return this.formatter;
      }

      public float getMinValue() {
         return this.minValue;
      }

      public float getMaxValue() {
         return this.maxValue;
      }

      public float getInitalValue() {
         return this.initialValue;
      }
   }
}
