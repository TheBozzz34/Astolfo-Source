package net.minecraft.client.network;

import bypass.module.ModuleManager;
import bypass.module.visuals.StreamerMode;
import bypass.util.Stopwatch;
import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings;

public class NetworkPlayerInfo {
   private final GameProfile gameProfile;
   private WorldSettings.GameType gameType;
   private int responseTime;
   private boolean playerTexturesLoaded = false;
   private ResourceLocation locationSkin;
   private ResourceLocation locationCape;
   private String skinType;
   private IChatComponent displayName;
   private int lastHealth = 0;
   private int displayHealth = 0;
   private long lastHealthTime = 0L;
   private long healthBlinkTime = 0L;
   private long renderVisibilityId = 0L;
   public Stopwatch lookupTimer = new Stopwatch();
   public int nickedTicks;

   public NetworkPlayerInfo(GameProfile gameProfile) {
      this.gameProfile = gameProfile;
   }

   public NetworkPlayerInfo(S38PacketPlayerListItem.AddPlayerData addPlayerData) {
      this.gameProfile = addPlayerData.getProfile();
      this.gameType = addPlayerData.getGameMode();
      this.responseTime = addPlayerData.getPing();
      this.displayName = addPlayerData.getDisplayName();
   }

   public GameProfile getGameProfile() {
      return this.gameProfile;
   }

   public WorldSettings.GameType getGameType() {
      return this.gameType;
   }

   public int getResponseTime() {
      return this.responseTime;
   }

   public void setGameType(WorldSettings.GameType gameType) {
      this.gameType = gameType;
   }

   public void setResponseTime(int i) {
      this.responseTime = i;
   }

   public boolean hasLocationSkin() {
      return this.locationSkin != null;
   }

   public String getSkinType() {
      return this.skinType == null ? DefaultPlayerSkin.getSkinType(this.gameProfile.getId()) : this.skinType;
   }

   public ResourceLocation getDisplayedSkin() {
      boolean bl = ModuleManager.streamerMode.isEnabled();
      boolean bl2 = bl && StreamerMode.hideSkins.getValue();
      if (this.locationSkin == null) {
         this.loadPlayerTextures();
      }

      return Objects.firstNonNull(bl2 ? null : (!bl ? this.locationSkin : this.locationSkin), DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId()));
   }

   public ResourceLocation getLocationSkin() {
      if (this.locationSkin == null) {
         this.loadPlayerTextures();
      }

      return Objects.firstNonNull(this.locationSkin, DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId()));
   }

   public ResourceLocation getLocationCape() {
      if (this.locationCape == null) {
         this.loadPlayerTextures();
      }

      return this.locationCape;
   }

   public ScorePlayerTeam getPlayerTeam() {
      return Minecraft.getMinecraft().theWorld.getScoreboard().getPlayersTeam(this.getGameProfile().getName());
   }

   public void loadPlayerTextures() {
      synchronized (this) {
         if (!this.playerTexturesLoaded) {
            this.playerTexturesLoaded = true;
            Minecraft.getMinecraft().getSkinManager().loadProfileTextures(this.gameProfile, (type, resourceLocation, minecraftProfileTexture) -> {
               switch (type) {
                  case SKIN:
                     this.locationSkin = resourceLocation;
                     this.skinType = minecraftProfileTexture.getMetadata("model");
                     if (this.skinType == null) {
                        this.skinType = "default";
                     }
                     break;
                  case CAPE:
                     this.locationCape = resourceLocation;
               }
            }, true);
         }
      }
   }

   public void setLocationSkin(ResourceLocation resourceLocation) {
      this.locationSkin = resourceLocation;
   }

   public void setDisplayName(IChatComponent displayNameIn) {
      this.displayName = displayNameIn;
   }

   public IChatComponent getDisplayName() {
      return this.displayName;
   }

   public int getLastHealth() {
      return this.lastHealth;
   }

   public void setLastHealth(int i) {
      this.lastHealth = i;
   }

   public int getDisplayHealth() {
      return this.displayHealth;
   }

   public void setDisplayHealth(int i) {
      this.displayHealth = i;
   }

   public long getLastHealthTime() {
      return this.lastHealthTime;
   }

   public void setLastHealthTime(long l) {
      this.lastHealthTime = l;
   }

   public long getHealthBlinkTime() {
      return this.healthBlinkTime;
   }

   public void setHealthBlinkTime(long l) {
      this.healthBlinkTime = l;
   }

   public long getRenderVisibilityId() {
      return this.renderVisibilityId;
   }

   public void setRenderVisibilityId(long l) {
      this.renderVisibilityId = l;
   }
}
