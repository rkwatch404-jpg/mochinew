package cc.mochi;

import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class UiScreen extends class_437 {
   protected final UiContext uiContext = new UiContext();
   private float floatState2;
   private final UiRenderContext uiRenderContext = new UiRenderContext();
   private long timestampNanos = System.nanoTime();

   public static UiContext getUiContext(UiScreen uiScreen) {
      return uiScreen.uiContext;
   }

   public boolean method_25402(class_11909 click, boolean doubled) {
      double pointX = click.comp_4798() / this.computeFloat6();
      double pointY = click.comp_4799() / this.computeFloat6();
      if (this.checkCondition2(pointX, pointY, click.method_74245())) {
         return true;
      }

      getUiContext(this).getInputRouter().dispatchPress(pointX, pointY, click.method_74245());
      return true;
   }

   protected boolean checkCondition2(double doubleValue, double doubleValue2, int intValue) {
      return false;
   }

   public void method_25420(class_332 context, int mouseX, int mouseY, float deltaTicks) {
   }

   public boolean method_25401(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double pointX = mouseX / this.computeFloat6();
      double pointY = mouseY / this.computeFloat6();
      if (!getUiContext(this).getInputRouter().dispatchScroll(pointX, pointY, verticalAmount)) {
         this.updateState5(pointX, pointY, verticalAmount);
      }

      return true;
   }

   public boolean method_25421() {
      return false;
   }

   protected float computeFloat5() {
      return this.field_22790 / this.computeFloat6();
   }

   protected UiScreen(String string) {
      super(class_2561.method_43470(string));
   }

   protected void updateState5(double doubleValue, double doubleValue2, double doubleValue3) {
   }

   public boolean method_25403(class_11909 click, double offsetX, double offsetY) {
      getUiContext(this).getInputRouter().updateDrag(click.comp_4798() / this.computeFloat6(), click.comp_4799() / this.computeFloat6());
      return true;
   }

   public boolean method_25404(class_11908 input) {
      return this.checkCondition(input.comp_4795(), input.method_75377(), input.method_74239()) ? true : super.method_25404(input);
   }

   protected float computeFloat6() {
      return WindowScaleMath.computeFloat(this.field_22789, this.field_22790);
   }

   public boolean method_25400(class_11905 input) {
      return this.checkCondition4((char)input.comp_4793()) ? true : super.method_25400(input);
   }

   public boolean method_25406(class_11909 click) {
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
      return this.field_22789 / this.computeFloat6();
   }

   public static void setFloatState2(UiScreen uiScreen, float floatState22) {
      uiScreen.floatState2 = floatState22;
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float deltaTicks) {
      long timestampNanos2 = System.nanoTime();
      float deltaSeconds = Math.min(0.1F, Math.max(1.0E-4F, (float)(timestampNanos2 - this.timestampNanos) * 1.0E-9F));
      setTimestampNanos(this, timestampNanos2);
      if (this.field_22789 > 0 && this.field_22790 > 0) {
         setFloatState2(this, Math.min(1.0F, getFloatState2(this) + deltaSeconds * (ClickGuiModule.getValue() ? 100.0F : 5.0F)));
         float floatValue2 = AnimatedFloat.outCubic(getFloatState2(this));
         UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForDrawContext(context, this.field_22789, this.field_22790);
         UiRenderContext uiRenderContext2 = this.uiRenderContext;

         try {
            uiRenderContext2.setBackend(uiRenderBackend);
            float floatValue3 = this.computeFloat6();
            uiRenderContext2.updateScale(floatValue3);
            ThemeSnapshot themeSnapshot = ThemeSnapshot.computeThemeSnapshot2(floatValue2);
            float width2 = this.field_22789 / floatValue3;
            float height2 = this.field_22790 / floatValue3;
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
            HudBloomRenderer.reportFailureOnce(this.method_25440().getString(), failure);
         } finally {
            uiRenderContext2.close();
         }
      }
   }
}
