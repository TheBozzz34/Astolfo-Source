package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TeleportToTeam implements ISpectatorMenuView, ISpectatorMenuObject {
   private final List<ISpectatorMenuObject> items = Lists.newArrayList();

   public TeleportToTeam() {
      Minecraft minecraft = Minecraft.getMinecraft();

      for (ScorePlayerTeam scorePlayerTeam : minecraft.theWorld.getScoreboard().getTeams()) {
         this.items.add(new TeleportToTeam.TeamSelectionObject(scorePlayerTeam));
      }
   }

   @Override
   public List<ISpectatorMenuObject> getItems() {
      return this.items;
   }

   @Override
   public IChatComponent getPrompt() {
      return new ChatComponentText("Select a team to teleport to");
   }

   @Override
   public void selectItem(SpectatorMenu menu) {
      menu.selectCategory(this);
   }

   @Override
   public IChatComponent getSpectatorName() {
      return new ChatComponentText("Teleport to team member");
   }

   @Override
   public void renderIcon(float f, int alpha) {
      Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.SPECTATOR_WIDGETS);
      Gui.drawModalRectWithCustomSizedTexture(0, 0, 16.0F, 0.0F, 16, 16, 256.0F, 256.0F);
   }

   @Override
   public boolean isEnabled() {
      for (ISpectatorMenuObject iSpectatorMenuObject : this.items) {
         if (iSpectatorMenuObject.isEnabled()) {
            return true;
         }
      }

      return false;
   }

   public class TeamSelectionObject implements ISpectatorMenuObject {
      private final ScorePlayerTeam team;
      private final ResourceLocation location;
      private final List<NetworkPlayerInfo> players;

      public TeamSelectionObject(ScorePlayerTeam scorePlayerTeam) {
         this.team = scorePlayerTeam;
         this.players = Lists.newArrayList();

         for (String string : scorePlayerTeam.getMembershipCollection()) {
            NetworkPlayerInfo networkPlayerInfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(string);
            if (networkPlayerInfo != null) {
               this.players.add(networkPlayerInfo);
            }
         }

         if (!this.players.isEmpty()) {
            String string2 = this.players.get(new Random().nextInt(this.players.size())).getGameProfile().getName();
            this.location = AbstractClientPlayer.getLocationSkin(string2);
            AbstractClientPlayer.getDownloadImageSkin(this.location, string2);
         } else {
            this.location = DefaultPlayerSkin.getDefaultSkinLegacy();
         }
      }

      @Override
      public void selectItem(SpectatorMenu menu) {
         menu.selectCategory(new TeleportToPlayer(this.players));
      }

      @Override
      public IChatComponent getSpectatorName() {
         return new ChatComponentText(this.team.getTeamName());
      }

      @Override
      public void renderIcon(float f, int alpha) {
         int i = -1;
         String string = FontRenderer.getFormatFromString(this.team.getColorPrefix());
         if (string.length() >= 2) {
            i = Minecraft.getMinecraft().fontRendererObj.getColorCode(string.charAt(1));
         }

         if (i >= 0) {
            float g = (i >> 16 & 0xFF) / 255.0F;
            float h = (i >> 8 & 0xFF) / 255.0F;
            float f2 = (i & 0xFF) / 255.0F;
            Gui.drawRect(1, 1, 15, 15, MathHelper.rgb(g * f, h * f, f2 * f) | alpha << 24);
         }

         Minecraft.getMinecraft().getTextureManager().bindTexture(this.location);
         GlStateManager.color(f, f, f, alpha / 255.0F);
         Gui.drawScaledCustomSizeModalRect(2, 2, 8.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
         Gui.drawScaledCustomSizeModalRect(2, 2, 40.0F, 8.0F, 8, 8, 12, 12, 64.0F, 64.0F);
      }

      @Override
      public boolean isEnabled() {
         return !this.players.isEmpty();
      }
   }
}
