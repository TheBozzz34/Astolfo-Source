package net.minecraft.client.resources;

import net.minecraft.client.gui.GuiScreenResourcePacks;

public class ResourcePackListEntryFound extends ResourcePackListEntry {
   private final ResourcePackRepository.Entry resourcePackEntry;

   public ResourcePackListEntryFound(GuiScreenResourcePacks resourcePacksGUIIn, ResourcePackRepository.Entry entry) {
      super(resourcePacksGUIIn);
      this.resourcePackEntry = entry;
   }

   @Override
   public void bindResourcePackIcon() {
      this.resourcePackEntry.bindTexturePackIcon(this.mc.getTextureManager());
   }

   @Override
   public int getResourcePackFormat() {
      return this.resourcePackEntry.getPackFormat();
   }

   @Override
   public String getResourcePackDescription() {
      return this.resourcePackEntry.getTexturePackDescription();
   }

   @Override
   public String getResourcePackName() {
      return this.resourcePackEntry.getResourcePackName();
   }

   public ResourcePackRepository.Entry getResourcePackEntry() {
      return this.resourcePackEntry;
   }
}
