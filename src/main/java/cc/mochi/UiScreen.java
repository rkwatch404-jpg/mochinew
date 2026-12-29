package cc.mochi262;

import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

public abstract class UiScreen extends Screen {
   protected final UiContext uiContext = new UiContext();
   private float floatState2;
   private final UiRenderContext uiRenderContext = new UiRenderContext();
   private long timestampNanos = System.nanoTime();

   public static UiContext getUiContext(UiScreen uiScreen) {
      return uiScreen.uiContext;
   }

   public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
      double pointX = click.comp_4798() / this.computeFloat6();
      double pointY = click.comp_4799() / this.computeFloat6();
      if (this.checkCondition2(pointX, pointY, click.button())) {
         return true;
      }

      getUiContext(this).getInputRouter().dispatchPress(pointX, pointY, click.button());
      return true;
   }

   protected boolean checkCondition2(double doubleValue, double doubleValue2, int intValue) {
      return false;
   }

   public void renderBackground(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double pointX = mouseX / this.computeFloat6();
      double pointY = mouseY / this.computeFloat6();
      if (!getUiContext(this).getInputRouter().dispatchScroll(pointX, pointY, verticalAmount)) {
         this.updateState5(pointX, pointY, verticalAmount);
      }

      return true;
   }

   public boolean isPauseScreen() {
      return false;
   }

   protected float computeFloat5() {
      return this.height / this.computeFloat6();
   }

   protected UiScreen(String string) {
      super(Component.literal(string));
   }

   protected void updateState5(double doubleValue, double doubleValue2, double doubleValue3) {
   }

   public boolean mouseDragged(MouseButtonEvent click, double offsetX, double offsetY) {
      getUiContext(this).getInputRouter().updateDrag(click.comp_4798() / this.computeFloat6(), click.comp_4799() / this.computeFloat6());
      return true;
   }

   public boolean keyPressed(KeyEvent input) {
      return this.checkCondition(input.key(), input.scancode(), input.modifiers()) ? true : super.keyPressed(input);
   }

   protected float computeFloat6() {
      return WindowScaleMath.computeFloat(this.width, this.height);
   }

   public boolean charTyped(CharacterEvent input) {
      return this.checkCondition4((char)input.codepoint()) ? true : super.charTyped(input);
   }

   public boolean mouseReleased(MouseButtonEvent click) {
      getUiContext(this).getInputRouter().endDrag(click.comp_4798() / this.computeFloat6(), click.comp_4799() / this.computeFloat6());
      return true;
   }

   protected boolean checkCondition6() {
      return true;
   }

   protected boolean checkCondition4(char charValue) {
      return false;
   }

   public static void setTimestampNanos(UiScreen uiScreen, long timestampNanos2) {
      uiScreen.timestampNanos = timestampNanos2;
   }

   protected abstract void updateStateForUiContext6(UiContext var1, float var2, float var3, float var4);

   protected boolean checkCondition(int intValue, boolean booleanValue, boolean booleanValue2) {
      return false;
   }

   public static float getFloatState2(UiScreen uiScreen) {
      return uiScreen.floatState2;
   }

   protected float computeFloat7() {
      return this.width / this.computeFloat6();
   }

   public static void setFloatState2(UiScreen uiScreen, float floatState22) {
      uiScreen.floatState2 = floatState22;
   }

   public void render(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
      long timestampNanos2 = System.nanoTime();
      float deltaSeconds = Math.min(0.1F, Math.max(1.0E-4F, (float)(timestampNanos2 - this.timestampNanos) * 1.0E-9F));
      setTimestampNanos(this, timestampNanos2);
      if (this.width > 0 && this.height > 0) {
         setFloatState2(this, Math.min(1.0F, getFloatState2(this) + deltaSeconds * (ClickGuiModule.getValue() ? 100.0F : 5.0F)));
         float floatValue2 = AnimatedFloat.outCubic(getFloatState2(this));
         UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForDrawContext(context, this.width, this.height);
         UiRenderContext uiRenderContext2 = this.uiRenderContext;

         try {
            uiRenderContext2.setBackend(uiRenderBackend);
            float floatValue3 = this.computeFloat6();
            uiRenderContext2.updateScale(floatValue3);
            ThemeSnapshot themeSnapshot = ThemeSnapshot.computeThemeSnapshot2(floatValue2);
            float width2 = this.width / floatValue3;
            float height2 = this.height / floatValue3;
            if (this.checkCondition6()) {
               if (themeSnapshot.getBlurEnabled() && uiRenderContext2.getBlurAvailable()) {
                  uiRenderContext2.testBlurQuality2(ClickGuiModule.max(), BlurQuality.computeBlurQuality(themeSnapshot.getBlurQuality2()));
               }

               if (ClickGuiModule.equals()) {
                  uiRenderContext2.drawAuroraBackdrop(themeSnapshot, width2, height2, 0.8F * floatValue2, themeSnapshot.getMotion());
               } else {
                  uiRenderContext2.fillRect(0.0F, 0.0F, width2, height2, themeSnapshot.getBackdropDim2());
               }
            }

            this.uiContext.beginFrame(uiRenderContext2, themeSnapshot, mouseX / floatValue3, mouseY / floatValue3, deltaSeconds);

            try {
               this.updateStateForUiContext6(getUiContext(this), width2, height2, floatValue2);
            } finally {
               this.uiContext.commitFrame();
            }
         } catch (RuntimeException failure) {
            HudBloomRenderer.reportFailureOnce(this.getTitle().getString(), failure);
         } finally {
            uiRenderContext2.close();
         }
      }
   }
}
