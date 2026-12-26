package net.minecraft.client.gui.spectator;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class SpectatorMenu {
   private static final ISpectatorMenuObject CLOSE_ITEM = new SpectatorMenu.EndSpectatorObject();
   private static final ISpectatorMenuObject SCROLL_LEFT = new SpectatorMenu.MoveMenuObject(-1, true);
   private static final ISpectatorMenuObject SCROLL_RIGHT_ENABLED = new SpectatorMenu.MoveMenuObject(1, true);
   private static final ISpectatorMenuObject SCROLL_RIGHT_DISABLED = new SpectatorMenu.MoveMenuObject(1, false);
   public static final ISpectatorMenuObject EMPTY_SLOT = new ISpectatorMenuObject() {
      @Override
      public void selectItem(SpectatorMenu menu) {
      }

      @Override
      public IChatComponent getSpectatorName() {
         return new ChatComponentText("");
      }

      @Override
      public void renderIcon(float f, int alpha) {
      }

      @Override
      public boolean isEnabled() {
         return false;
      }
   };
   private final ISpectatorMenuRecipient listener;
   private final List<SpectatorDetails> previousCategories = Lists.newArrayList();
   private ISpectatorMenuView category = new BaseSpectatorGroup();
   private int selectedSlot = -1;
   private int page;

   public SpectatorMenu(ISpectatorMenuRecipient iSpectatorMenuRecipient) {
      this.listener = iSpectatorMenuRecipient;
   }

   public ISpectatorMenuObject getItem(int i) {
      int j = i + this.page * 6;
      return this.page > 0 && i == 0
         ? SCROLL_LEFT
         : (
            i == 7
               ? (j < this.category.getItems().size() ? SCROLL_RIGHT_ENABLED : SCROLL_RIGHT_DISABLED)
               : (
                  i == 8
                     ? CLOSE_ITEM
                     : (j >= 0 && j < this.category.getItems().size() ? Objects.firstNonNull(this.category.getItems().get(j), EMPTY_SLOT) : EMPTY_SLOT)
               )
         );
   }

   public List<ISpectatorMenuObject> getItems() {
      ArrayList arrayList = Lists.newArrayList();

      for (int i = 0; i <= 8; i++) {
         arrayList.add(this.getItem(i));
      }

      return arrayList;
   }

   public ISpectatorMenuObject getSelectedItem() {
      return this.getItem(this.selectedSlot);
   }

   public ISpectatorMenuView getSelectedCategory() {
      return this.category;
   }

   public void selectSlot(int i) {
      ISpectatorMenuObject iSpectatorMenuObject = this.getItem(i);
      if (iSpectatorMenuObject != EMPTY_SLOT) {
         if (this.selectedSlot == i && iSpectatorMenuObject.isEnabled()) {
            iSpectatorMenuObject.selectItem(this);
         } else {
            this.selectedSlot = i;
         }
      }
   }

   public void exit() {
      this.listener.onSpectatorMenuClosed(this);
   }

   public int getSelectedSlot() {
      return this.selectedSlot;
   }

   public void selectCategory(ISpectatorMenuView iSpectatorMenuView) {
      this.previousCategories.add(this.getCurrentPage());
      this.category = iSpectatorMenuView;
      this.selectedSlot = -1;
      this.page = 0;
   }

   public SpectatorDetails getCurrentPage() {
      return new SpectatorDetails(this.category, this.getItems(), this.selectedSlot);
   }

   public static class EndSpectatorObject implements ISpectatorMenuObject {
      public EndSpectatorObject() {
      }

      @Override
      public void selectItem(SpectatorMenu menu) {
         menu.exit();
      }

      @Override
      public IChatComponent getSpectatorName() {
         return new ChatComponentText("Close menu");
      }

      @Override
      public void renderIcon(float f, int alpha) {
         Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.SPECTATOR_WIDGETS);
         Gui.drawModalRectWithCustomSizedTexture(0, 0, 128.0F, 0.0F, 16, 16, 256.0F, 256.0F);
      }

      @Override
      public boolean isEnabled() {
         return true;
      }
   }

   public static class MoveMenuObject implements ISpectatorMenuObject {
      private final int direction;
      private final boolean enabled;

      public MoveMenuObject(int i, boolean bl) {
         this.direction = i;
         this.enabled = bl;
      }

      @Override
      public void selectItem(SpectatorMenu menu) {
         menu.page = this.direction;
      }

      @Override
      public IChatComponent getSpectatorName() {
         return this.direction < 0 ? new ChatComponentText("Previous Page") : new ChatComponentText("Next Page");
      }

      @Override
      public void renderIcon(float f, int alpha) {
         Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.SPECTATOR_WIDGETS);
         if (this.direction < 0) {
            Gui.drawModalRectWithCustomSizedTexture(0, 0, 144.0F, 0.0F, 16, 16, 256.0F, 256.0F);
         } else {
            Gui.drawModalRectWithCustomSizedTexture(0, 0, 160.0F, 0.0F, 16, 16, 256.0F, 256.0F);
         }
      }

      @Override
      public boolean isEnabled() {
         return this.enabled;
      }
   }
}
