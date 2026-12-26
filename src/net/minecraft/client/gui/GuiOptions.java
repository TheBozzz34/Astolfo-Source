package net.minecraft.client.gui;

import bypass.gui.screen.CapeSettingsScreen;
import bypass.gui.screen.CustomResourcePacksScreen;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.EnumDifficulty;

public class GuiOptions extends GuiScreen implements GuiYesNoCallback {
   private static final GameSettings.Options[] SCREEN_OPTIONS = new GameSettings.Options[]{GameSettings.Options.FOV};
   private final GuiScreen lastScreen;
   private final GameSettings game_settings_1;
   private GuiButton difficultyButton;
   private GuiButton optifineCapeButton;
   private GuiLockIconButton lockButton;
   public String title = "Options";

   public GuiOptions(GuiScreen guiScreen, GameSettings gameSettings) {
      this.lastScreen = guiScreen;
      this.game_settings_1 = gameSettings;
   }

   @Override
   public void initGui() {
      int i = 0;
      this.title = I18n.format("options.title");

      for (GameSettings.Options options2 : SCREEN_OPTIONS) {
         if (options2.getEnumFloat()) {
            this.buttonList
               .add(new GuiOptionSlider(options2.returnEnumOrdinal(), this.width / 2 - 155 + i % 2 * 160, this.height / 6 - 12 + 24 * (i >> 1), options2));
         } else {
            GuiOptionButton guiOptionButton = new GuiOptionButton(
               options2.returnEnumOrdinal(),
               this.width / 2 - 155 + i % 2 * 160,
               this.height / 6 - 12 + 24 * (i >> 1),
               options2,
               this.game_settings_1.getKeyBinding(options2)
            );
            this.buttonList.add(guiOptionButton);
         }

         i++;
      }

      if (this.mc.theWorld != null) {
         EnumDifficulty enumDifficulty = this.mc.theWorld.getDifficulty();
         this.difficultyButton = new GuiButton(
            108, this.width / 2 - 155 + i % 2 * 160, this.height / 6 - 12 + 24 * (i >> 1), 150, 20, this.getDifficultyText(enumDifficulty)
         );
         this.buttonList.add(this.difficultyButton);
         if (this.mc.isSingleplayer() && !this.mc.theWorld.getWorldInfo().isHardcoreModeEnabled()) {
            this.difficultyButton.setWidth(this.difficultyButton.getButtonWidth() - 20);
            this.lockButton = new GuiLockIconButton(
               109, this.difficultyButton.xPosition + this.difficultyButton.getButtonWidth(), this.difficultyButton.yPosition
            );
            this.buttonList.add(this.lockButton);
            this.lockButton.setLocked(this.mc.theWorld.getWorldInfo().isDifficultyLocked());
            this.lockButton.enabled = !this.lockButton.isLocked();
            this.difficultyButton.enabled = !this.lockButton.isLocked();
         } else {
            this.difficultyButton.enabled = false;
         }
      }

      this.buttonList.add(new GuiButton(110, this.width / 2 - 155, this.height / 6 + 48 - 6, 150, 20, I18n.format("options.skinCustomisation")));
      this.buttonList
         .add(
            new GuiButton(8675309, this.width / 2 + 5, this.height / 6 + 48 - 6, 150, 20, "Super Secret Settings...") {
               @Override
               public void playPressSound(SoundHandler soundHandlerIn) {
                  SoundEventAccessorComposite soundEventAccessorComposite = soundHandlerIn.getRandomSoundFromCategories(
                     SoundCategory.ANIMALS, SoundCategory.BLOCKS, SoundCategory.MOBS, SoundCategory.PLAYERS, SoundCategory.WEATHER
                  );
                  if (soundEventAccessorComposite != null) {
                     soundHandlerIn.playSound(PositionedSoundRecord.create(soundEventAccessorComposite.getSoundEventLocation(), 0.5F));
                  }
               }
            }
         );
      this.buttonList.add(new GuiButton(106, this.width / 2 - 155, this.height / 6 + 72 - 6, 150, 20, I18n.format("options.sounds")));
      this.buttonList.add(new GuiButton(107, this.width / 2 + 5, this.height / 6 + 72 - 6, 150, 20, I18n.format("options.stream")));
      this.buttonList.add(new GuiButton(101, this.width / 2 - 155, this.height / 6 + 96 - 6, 150, 20, I18n.format("options.video")));
      this.buttonList.add(new GuiButton(100, this.width / 2 + 5, this.height / 6 + 96 - 6, 150, 20, I18n.format("options.controls")));
      this.buttonList.add(new GuiButton(102, this.width / 2 - 155, this.height / 6 + 120 - 6, 150, 20, I18n.format("options.language")));
      this.buttonList.add(new GuiButton(103, this.width / 2 + 5, this.height / 6 + 120 - 6, 150, 20, I18n.format("options.chat.title")));
      this.buttonList.add(new GuiButton(105, this.width / 2 - 155, this.height / 6 + 144 - 6, 150, 20, I18n.format("options.resourcepack")));
      this.buttonList.add(new GuiButton(104, this.width / 2 + 5, this.height / 6 + 144 - 6, 150, 20, I18n.format("options.snooper.view")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.format("gui.done")));
      this.buttonList.add(this.optifineCapeButton = new GuiButton(62727568, 2, this.height - 20, 100, 20, "Optifine Cape"));
      if (Minecraft.getMinecraft().theWorld == null) {
         this.optifineCapeButton.visible = false;
      }
   }

   public String getDifficultyText(EnumDifficulty enumDifficulty) {
      ChatComponentText chatComponentText = new ChatComponentText("");
      chatComponentText.appendSibling(new ChatComponentTranslation("options.difficulty"));
      chatComponentText.appendText(": ");
      chatComponentText.appendSibling(new ChatComponentTranslation(enumDifficulty.getDifficultyResourceKey()));
      return chatComponentText.getFormattedText();
   }

   @Override
   public void confirmClicked(boolean result, int id) {
      this.mc.displayGuiScreen(this);
      if (id == 109 && result && this.mc.theWorld != null) {
         this.mc.theWorld.getWorldInfo().setDifficultyLocked(true);
         this.lockButton.setLocked(true);
         this.lockButton.enabled = false;
         this.difficultyButton.enabled = false;
      }
   }

   @Override
   public void actionPerformed(GuiButton button) throws IOException {
      if (button.enabled) {
         if (button.id < 100 && button instanceof GuiOptionButton) {
            GameSettings.Options options = ((GuiOptionButton)button).returnEnumOptions();
            this.game_settings_1.setOptionValue(options, 1);
            button.displayString = this.game_settings_1.getKeyBinding(GameSettings.Options.getEnumOptions(button.id));
         }

         if (button.id == 108) {
            this.mc.theWorld.getWorldInfo().setDifficulty(EnumDifficulty.getDifficultyEnum(this.mc.theWorld.getDifficulty().getDifficultyId() + 1));
            this.difficultyButton.displayString = this.getDifficultyText(this.mc.theWorld.getDifficulty());
         }

         if (button.id == 109) {
            this.mc
               .displayGuiScreen(
                  new GuiYesNo(
                     this,
                     new ChatComponentTranslation("difficulty.lock.title").getFormattedText(),
                     new ChatComponentTranslation(
                           "difficulty.lock.question", new ChatComponentTranslation(this.mc.theWorld.getWorldInfo().getDifficulty().getDifficultyResourceKey())
                        )
                        .getFormattedText(),
                     109
                  )
               );
         }

         if (button.id == 110) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiCustomizeSkin(this));
         }

         if (button.id == 8675309) {
            this.mc.entityRenderer.activateNextShader();
         }

         if (button.id == 101) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiVideoSettings(this, this.game_settings_1));
         }

         if (button.id == 100) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiControls(this, this.game_settings_1));
         }

         if (button.id == 102) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiLanguage(this, this.game_settings_1, this.mc.getLanguageManager()));
         }

         if (button.id == 103) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new ScreenChatOptions(this, this.game_settings_1));
         }

         if (button.id == 104) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiSnooper(this, this.game_settings_1));
         }

         if (button.id == 200) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(this.lastScreen);
         }

         if (button.id == 105) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new CustomResourcePacksScreen(this));
         }

         if (button.id == 106) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(new GuiScreenOptionsSounds(this, this.game_settings_1));
         }
      }

      if (button.id == 62727568 && this instanceof GuiOptions) {
         Minecraft.getMinecraft().displayGuiScreen(new CapeSettingsScreen(this));
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }
}
