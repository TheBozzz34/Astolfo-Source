package net.minecraft.client.resources;

import com.google.gson.JsonParseException;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackListEntryDefault extends ResourcePackListEntry {
   private static final Logger logger = LogManager.getLogger();
   private final IResourcePack resourcePack = this.mc.getResourcePackRepository().rprDefaultResourcePack;
   private final ResourceLocation resourcePackIcon;

   public ResourcePackListEntryDefault(GuiScreenResourcePacks resourcePacksGUIIn) {
      super(resourcePacksGUIIn);

      DynamicTexture dynamicTexture;
      try {
         dynamicTexture = new DynamicTexture(this.resourcePack.getPackImage());
      } catch (IOException ioException) {
         dynamicTexture = TextureUtil.missingTexture;
      }

      this.resourcePackIcon = this.mc.getTextureManager().getDynamicTextureLocation("texturepackicon", dynamicTexture);
   }

   @Override
   public int getResourcePackFormat() {
      return 1;
   }

   @Override
   public String getResourcePackDescription() {
      try {
         PackMetadataSection packMetadataSection = this.resourcePack.getPackMetadata(this.mc.getResourcePackRepository().rprMetadataSerializer, "pack");
         if (packMetadataSection != null) {
            return packMetadataSection.getPackDescription().getFormattedText();
         }
      } catch (JsonParseException jsonParseException) {
         logger.error("Couldn't load metadata info", jsonParseException);
      } catch (IOException ioException) {
         logger.error("Couldn't load metadata info", ioException);
      }

      return EnumChatFormatting.RED + "Missing pack.mcmeta :(";
   }

   @Override
   public boolean canMoveRight() {
      return false;
   }

   @Override
   public boolean canMoveLeft() {
      return false;
   }

   @Override
   public boolean canMoveUp() {
      return false;
   }

   @Override
   public boolean canMoveDown() {
      return false;
   }

   @Override
   public String getResourcePackName() {
      return "Default";
   }

   @Override
   public void bindResourcePackIcon() {
      this.mc.getTextureManager().bindTexture(this.resourcePackIcon);
   }

   @Override
   public boolean showHoverOverlay() {
      return false;
   }
}
