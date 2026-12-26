package bypass.gui.resourcepack;

import bypass.gui.screen.CustomResourcePacksScreen;
import net.minecraft.client.resources.ResourcePackListEntryFound;

public abstract class CustomPackEntry extends ResourcePackListEntryFound {
   public CustomPackEntry(CustomResourcePacksScreen customResourcePacksScreen) {
      super(customResourcePacksScreen, null);
   }

   @Override
   public abstract void bindResourcePackIcon();

   @Override
   public abstract String getResourcePackDescription();

   @Override
   public abstract String getResourcePackName();

   @Override
   public boolean showHoverOverlay() {
      return super.showHoverOverlay();
   }

   @Override
   public boolean canMoveDown() {
      return super.canMoveDown();
   }

   @Override
   public boolean canMoveLeft() {
      return super.canMoveLeft();
   }

   @Override
   public boolean canMoveRight() {
      return super.canMoveRight();
   }

   @Override
   public boolean canMoveUp() {
      return super.canMoveUp();
   }
}
