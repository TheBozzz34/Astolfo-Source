package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsScreen;

public class GuiScreenRealmsProxy extends GuiScreen {
   private RealmsScreen proxy;

   public GuiScreenRealmsProxy(RealmsScreen realmsScreen) {
      this.proxy = realmsScreen;
      super.buttonList = Collections.synchronizedList(Lists.newArrayList());
   }

   public RealmsScreen getProxy() {
      return this.proxy;
   }

   @Override
   public void initGui() {
      this.proxy.init();
      super.initGui();
   }

   public void drawCenteredString(String string, int i, int j, int k) {
      super.drawCenteredString(this.fontRendererObj, string, i, j, k);
   }

   public void drawStringNoShadow(String string, int i, int j, int k) {
      super.drawString(this.fontRendererObj, string, i, j, k);
   }

   @Override
   public void drawTexturedModalRect(int x, int y, int textureX, int textureY, int width, int height) {
      this.proxy.blit(x, y, textureX, textureY, width, height);
      super.drawTexturedModalRect(x, y, textureX, textureY, width, height);
   }

   @Override
   public void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor) {
      super.drawGradientRect(left, top, right, bottom, startColor, endColor);
   }

   @Override
   public void drawDefaultBackground() {
      super.drawDefaultBackground();
   }

   @Override
   public boolean doesGuiPauseGame() {
      return super.doesGuiPauseGame();
   }

   @Override
   public void drawWorldBackground(int tint) {
      super.drawWorldBackground(tint);
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.proxy.render(mouseX, mouseY, partialTicks);
   }

   @Override
   public void renderToolTip(ItemStack stack, int x, int y) {
      super.renderToolTip(stack, x, y);
   }

   @Override
   public void drawCreativeTabHoveringText(String tabName, int mouseX, int mouseY) {
      super.drawCreativeTabHoveringText(tabName, mouseX, mouseY);
   }

   @Override
   public void drawHoveringText(List<String> textLines, int x, int y) {
      super.drawHoveringText(textLines, x, y);
   }

   @Override
   public void updateScreen() {
      this.proxy.tick();
      super.updateScreen();
   }

   public int getFontHeight() {
      return this.fontRendererObj.FONT_HEIGHT;
   }

   public int getStringWidth(String string) {
      return this.fontRendererObj.getStringWidth(string);
   }

   public void drawStringWithShadow(String string, int i, int j, int k) {
      this.fontRendererObj.drawStringWithShadow(string, i, j, k);
   }

   public List<String> fontSplit(String string, int i) {
      return this.fontRendererObj.listFormattedStringToWidth(string, i);
   }

   @Override
   public final void actionPerformed(GuiButton button) throws IOException {
      this.proxy.buttonClicked(((GuiButtonRealmsProxy)button).getRealmsButton());
   }

   public void buttonsClear() {
      super.buttonList.clear();
   }

   public void buttonsAdd(RealmsButton realmsButton) {
      super.buttonList.add(realmsButton.getProxy());
   }

   public List<RealmsButton> buttons() {
      ArrayList arrayList = Lists.newArrayListWithExpectedSize(super.buttonList.size());

      for (GuiButton guiButton : super.buttonList) {
         arrayList.add(((GuiButtonRealmsProxy)guiButton).getRealmsButton());
      }

      return arrayList;
   }

   public void buttonsRemove(RealmsButton realmsButton) {
      super.buttonList.remove(realmsButton);
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      this.proxy.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void handleMouseInput() throws IOException {
      this.proxy.mouseEvent();
      super.handleMouseInput();
   }

   @Override
   public void handleKeyboardEvent() throws IOException {
      this.proxy.keyboardEvent();
      super.handleKeyboardEvent();
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      this.proxy.mouseReleased(mouseX, mouseY, state);
   }

   @Override
   public void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
      this.proxy.mouseDragged(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      this.proxy.keyPressed(typedChar, keyCode);
   }

   @Override
   public void confirmClicked(boolean result, int id) {
      this.proxy.confirmResult(result, id);
   }

   @Override
   public void onGuiClosed() {
      this.proxy.removed();
      super.onGuiClosed();
   }
}
