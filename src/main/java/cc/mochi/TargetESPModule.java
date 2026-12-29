package cc.mochi262;

import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.impl.render.Render3DEvent;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class TargetESPModule extends Module {
   private final Map<Integer, Long> longByInteger;
   private final DoubleSetting heightOffsetSetting;
   private final DoubleSetting orbSizeSetting;
   private final BooleanSetting throughWallsSetting;
   private final BooleanSetting cornerBracketsSetting;
   private final DoubleSetting speedSetting;
   private final DoubleSetting ringsSetting;
   private final DoubleSetting lineWidthSetting;
   private final ColorSetting gradientColor2Setting;
   private final ColorSetting gradientColor1Setting;
   private final ChoiceSetting styleSetting;
   private final ChoiceSetting targetsSetting = new ChoiceSetting("Targets", "Players", "Players", "Living");
   private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Gradient", "Custom");
   private final ColorSetting customColorSetting;
   private final DoubleSetting orbsPerRingSetting;

   private Boolean equals() {
      return this.colorModeSetting.equals("Gradient");
   }

   private void updateStateForColor(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, float floatValue5, float floatValue6
   ) {
      float floatValue7 = 0.55F + 0.45F * floatValue6;
      float floatValue8 = class_3532.method_15363(Math.min(floatValue3, floatValue4) * 0.22F, 4.0F, 18.0F) * floatValue7;
      float thickness = (this.lineWidthSetting.floatValue() + 0.5F + floatValue5 * 0.6F) * (0.6F + 0.4F * floatValue6);
      int intValue = (int)(235.0F * floatValue6);
      Color color2 = createColor(color, intValue);
      Color color3 = createColor(color, (int)(intValue * 0.24F));
      float[][] floatArrayArray = new float[][]{
         {floatValue, floatValue2, 1.0F, 1.0F},
         {floatValue + floatValue3, floatValue2, -1.0F, 1.0F},
         {floatValue, floatValue2 + floatValue4, 1.0F, -1.0F},
         {floatValue + floatValue3, floatValue2 + floatValue4, -1.0F, -1.0F}
      };

      for (float[] floatArray : floatArrayArray) {
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0] + floatValue8 * floatArray[2], floatArray[1], thickness + 2.6F, color3);
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0], floatArray[1] + floatValue8 * floatArray[3], thickness + 2.6F, color3);
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0] + floatValue8 * floatArray[2], floatArray[1], thickness, color2);
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0], floatArray[1] + floatValue8 * floatArray[3], thickness, color2);
      }
   }

   private void updateStateForEntity(
      class_1297 entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      Color color,
      Color color2,
      float floatValue,
      float floatValue2,
      class_243 vec3d
   ) {
      if (!(floatValue2 <= 0.02F)) {
         boolean value = this.throughWallsSetting.getValue();
         int intValue = this.ringsSetting.intValue();
         int intValue2 = this.orbsPerRingSetting.intValue();
         float floatValue3 = this.speedSetting.floatValue();
         double doubleValue4 = doubleValue2 + this.heightOffsetSetting.floatValue() * entity.method_17682();
         double doubleValue5 = entity.method_17681() * 1.05;
         int rgb = createColor(computeColorForColor(color, Color.WHITE, 0.15F), (int)(200.0F * floatValue2)).getRGB();
         Render3D.updateState2(doubleValue, doubleValue4, doubleValue3, doubleValue5, 0.012 * this.lineWidthSetting.getValue(), 0.07, rgb, 72, value);

         for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
            float floatValue4 = intValue == 1 ? 0.0F : (float)intValue3 / (intValue - 1);
            double doubleValue6 = doubleValue5 * (1.0F - intValue3 * 0.15F);
            float floatValue5 = floatValue * floatValue3 * (intValue3 % 2 == 0 ? 1 : -1) + intValue3 * 1.9F;

            for (int intValue4 = 0; intValue4 < intValue2; intValue4++) {
               float floatValue6 = (float)intValue4 / intValue2;
               double doubleValue7 = floatValue5 + floatValue6 * Math.PI * 2.0;
               double doubleValue8 = doubleValue + Math.cos(doubleValue7) * doubleValue6;
               double doubleValue9 = doubleValue3 + Math.sin(doubleValue7) * doubleValue6;
               double doubleValue10 = doubleValue4 + Math.sin(doubleValue7 * 2.0 + intValue3) * 0.07;
               float floatValue7 = computeFloatForVec3d(doubleValue8, doubleValue9, doubleValue, doubleValue3, vec3d);
               int intValue5 = (int)(class_3532.method_15363(70.0F + 185.0F * floatValue7 * (1.0F - floatValue4 * 0.45F), 0.0F, 255.0F) * floatValue2);
               double doubleValue11 = this.orbSizeSetting.getValue() * 0.05 * (0.65 + 0.5 * floatValue7) * (1.0F - floatValue4 * 0.3F);
               Color color3 = this.colorModeSetting.equals("Gradient")
                  ? computeColorForColor(
                     ThemeSnapshot.computeColorForColor(this.gradientColor1Setting.getValue()),
                     ThemeSnapshot.computeColorForColor(this.gradientColor2Setting.getValue()),
                     floatValue6
                  )
                  : computeColorForColor(color, color2, (floatValue6 + floatValue4) % 1.0F);
               int rgb2 = color3.getRGB();
               Render3D.updateState8(
                  doubleValue8,
                  doubleValue10,
                  doubleValue9,
                  doubleValue11 * 2.6,
                  Render3D.computeInt2(rgb2, intValue5 / 3),
                  Render3D.computeInt2(rgb2, 0),
                  value
               );
               Render3D.updateState8(
                  doubleValue8,
                  doubleValue10,
                  doubleValue9,
                  doubleValue11,
                  Render3D.computeInt2(16777215, (int)(intValue5 * 0.9F)),
                  Render3D.computeInt2(rgb2, intValue5),
                  value
               );
            }
         }
      }
   }

   private static boolean checkCondition(Integer integer) {
      return mc.field_1687.method_8469(integer) == null;
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (!this.isWorldUnavailable() && mc.field_1724 != null && mc.field_1687 != null && !GlCapabilities.checkCondition5()) {
         ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
         long longValue = System.currentTimeMillis();
         float floatValue = (float)(longValue % 360000L) / 1000.0F;
         float tickProgress = mc.method_61966().method_60637(true);
         long longValue2 = System.currentTimeMillis();

         try (UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForRender2DEvent(render2DEvent)) {
            for (class_1297 entity : mc.field_1687.method_18112()) {
               if (this.testEntity(entity) && (this.throughWallsSetting.getValue() || mc.field_1724.method_6057(entity))) {
                  this.longByInteger.putIfAbsent(entity.method_5628(), longValue2);
                  double doubleValue = class_3532.method_16436(tickProgress, entity.field_6014, entity.method_23317());
                  double doubleValue2 = class_3532.method_16436(tickProgress, entity.field_6036, entity.method_23318());
                  double doubleValue3 = class_3532.method_16436(tickProgress, entity.field_5969, entity.method_23321());
                  float[] floatArray = ScreenProjectionMath.computeFloatArray(
                     doubleValue, doubleValue2, doubleValue3, entity.method_17681() / 2.0, entity.method_17682()
                  );
                  if (floatArray != null) {
                     this.updateStateForThemeSnapshot(themeSnapshot, entity, floatArray, floatValue);
                  }
               }
            }
         }

         this.longByInteger.keySet().removeIf(integer -> checkCondition(integer));
      }
   }

   private static Color createColor(Color color, int intValue) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340(intValue, 0, 255));
   }

   private static float computeFloatForVec3d(double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4, class_243 vec3d) {
      double doubleValue5 = doubleValue - doubleValue3;
      double doubleValue6 = doubleValue2 - doubleValue4;
      double doubleValue7 = vec3d.field_1352 - doubleValue3;
      double doubleValue8 = vec3d.field_1350 - doubleValue4;
      double doubleValue9 = Math.sqrt(doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6);
      double doubleValue10 = Math.sqrt(doubleValue7 * doubleValue7 + doubleValue8 * doubleValue8);
      if (!(doubleValue9 < 1.0E-4) && !(doubleValue10 < 1.0E-4)) {
         double doubleValue11 = (doubleValue5 * doubleValue7 + doubleValue6 * doubleValue8) / (doubleValue9 * doubleValue10);
         return (float)class_3532.method_15350(doubleValue11 * 0.5 + 0.5, 0.0, 1.0);
      } else {
         return 0.5F;
      }
   }

   private void updateStateForThemeSnapshot(ThemeSnapshot themeSnapshot, class_1297 entity, float[] floatArray, float floatValue) {
      float x = floatArray[0];
      float y = floatArray[1];
      float width = floatArray[2];
      float height = floatArray[3];
      float radius = class_3532.method_15363(width * 0.14F, 4.0F, 16.0F);
      float floatValue2 = this.computeFloatForEntity(entity);
      Color color = this.computeColorForThemeSnapshot(themeSnapshot, 0.5F);
      Color color2 = this.computeColorForThemeSnapshot(themeSnapshot, 1.0F);
      float floatValue3 = 0.5F
         + 0.5F * (float)(Math.sin(floatValue * 2.2F + entity.method_5628() * 0.7F) * 0.75 + Math.sin(floatValue * 3.7F + entity.method_5628() * 1.3F) * 0.25);
      String selected = this.styleSetting.getSelected();
      if (selected.equals("Aura") || selected.equals("Halo")) {
         HudBloomRenderer.drawGlowOutline(x, y, width, height, radius, 16.0F, 4.0F, createColor(color, (int)(55.0F * floatValue2)));
         HudBloomRenderer.fillVerticalGradient(
            x, y, width, height, radius, createColor(color, (int)(28.0F * floatValue2)), createColor(color2, (int)(9.0F * floatValue2))
         );
         HudBloomRenderer.strokeRoundedRect(
            x, y, width, height, radius, this.lineWidthSetting.floatValue(), createColor(color, (int)((150.0F + 70.0F * floatValue3) * floatValue2))
         );
         HudBloomRenderer.drawShadow(x, y, width, height, radius, 6.0F, 2.5F, createColor(color, (int)((34.0F + 26.0F * floatValue3) * floatValue2)));
      }

      if (this.cornerBracketsSetting.getValue()) {
         this.updateStateForColor(x, y, width, height, color, floatValue3, floatValue2);
      }
   }

   @EventHandler
   private void onRender3D(Render3DEvent render3DEvent) {
      if (!this.isWorldUnavailable()
         && mc.field_1724 != null
         && mc.field_1687 != null
         && !this.styleSetting.equals("Aura")
         && !GlCapabilities.checkCondition5()) {
         ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
         long longValue = System.currentTimeMillis();
         float floatValue = (float)(longValue % 360000L) / 1000.0F;
         float tickDelta = render3DEvent.getTickDelta();
         class_243 cameraPos = render3DEvent.getCameraPos();

         for (class_1297 entity : mc.field_1687.method_18112()) {
            if (this.testEntity(entity) && this.longByInteger.containsKey(entity.method_5628())) {
               double doubleValue = class_3532.method_16436(tickDelta, entity.field_6014, entity.method_23317());
               double doubleValue2 = class_3532.method_16436(tickDelta, entity.field_6036, entity.method_23318());
               double doubleValue3 = class_3532.method_16436(tickDelta, entity.field_5969, entity.method_23321());
               this.updateStateForEntity(
                  entity,
                  doubleValue,
                  doubleValue2,
                  doubleValue3,
                  this.computeColorForThemeSnapshot(themeSnapshot, 0.5F),
                  this.computeColorForThemeSnapshot(themeSnapshot, 1.0F),
                  floatValue,
                  this.computeFloatForEntity(entity),
                  cameraPos
               );
            }
         }
      }
   }

   private Color computeColorForThemeSnapshot(ThemeSnapshot themeSnapshot, float floatValue) {
      String selected = this.colorModeSetting.getSelected();
      switch (selected.hashCode()) {
         case 154295120:
            if (selected.equals("Gradient")) {
               return computeColorForColor(
                  ThemeSnapshot.computeColorForColor(this.gradientColor1Setting.getValue()),
                  ThemeSnapshot.computeColorForColor(this.gradientColor2Setting.getValue()),
                  class_3532.method_15363(floatValue, 0.0F, 1.0F)
               );
            }
            break;
         case 2029746065:
            if (selected.equals("Custom")) {
               return this.customColorSetting.getValue();
            }
      }

      return computeColorForColor(
         ThemeSnapshot.computeColorForColor(themeSnapshot.getAccent2()), ThemeSnapshot.computeColorForColor(themeSnapshot.getGradientEnd2()), floatValue
      );
   }

   private static Color computeColorForColor(Color color, Color color2, float floatValue) {
      floatValue = class_3532.method_15363(floatValue, 0.0F, 1.0F);
      return new Color(
         Math.round(color.getRed() + (color2.getRed() - color.getRed()) * floatValue),
         Math.round(color.getGreen() + (color2.getGreen() - color.getGreen()) * floatValue),
         Math.round(color.getBlue() + (color2.getBlue() - color.getBlue()) * floatValue)
      );
   }

   private Boolean computeBoolean() {
      return !this.styleSetting.equals("Aura");
   }

   public TargetESPModule() {
      super("Target ESP", "Animated 3D halo ESP around targets", -1, ModuleCategory.RENDER);
      this.styleSetting = new ChoiceSetting("Style", "Halo", "Halo", "Rings", "Aura");
      this.ringsSetting = new DoubleSetting("Rings", 1.0, 5.0, 2.0, 1.0);
      this.orbsPerRingSetting = new DoubleSetting("Orbs Per Ring", 5.0, 20.0, 12.0, 1.0);
      this.orbSizeSetting = new DoubleSetting("Orb Size", 0.5, 2.0, 1.0, 0.05);
      this.speedSetting = new DoubleSetting("Speed", 0.5, 5.0, 2.0, 0.1);
      this.heightOffsetSetting = new DoubleSetting("Height Offset", 0.0, 1.0, 0.55, 0.05);
      this.lineWidthSetting = new DoubleSetting("Line Width", 1.0, 4.0, 2.0, 0.25);
      this.cornerBracketsSetting = new BooleanSetting("Corner Brackets", true);
      this.throughWallsSetting = new BooleanSetting("Through Walls", true);
      this.customColorSetting = new ColorSetting("Custom Color", new Color(120, 240, 255, 220));
      this.gradientColor1Setting = new ColorSetting("Gradient Color 1", new Color(255, 60, 120));
      this.gradientColor2Setting = new ColorSetting("Gradient Color 2", new Color(70, 140, 255));
      this.longByInteger = new HashMap<>();
      this.addSettings(
         this.targetsSetting,
         this.colorModeSetting,
         this.styleSetting,
         this.ringsSetting,
         this.orbsPerRingSetting,
         this.orbSizeSetting,
         this.speedSetting,
         this.heightOffsetSetting,
         this.lineWidthSetting,
         this.cornerBracketsSetting,
         this.throughWallsSetting,
         this.customColorSetting,
         this.gradientColor1Setting,
         this.gradientColor2Setting
      );
      this.ringsSetting.setVisibility(() -> this.computeBoolean());
      this.orbsPerRingSetting.setVisibility(() -> this.computeBoolean2());
      this.customColorSetting.setVisibility(() -> this.equals2());
      this.gradientColor1Setting.setVisibility(() -> this.equals());
      this.gradientColor2Setting.setVisibility(() -> this.equals3());
   }

   private boolean testEntity(class_1297 entity) {
      if (entity != mc.field_1724 && entity.method_5805()) {
         return this.targetsSetting.equals("Players")
            ? entity instanceof class_1657 && !entity.method_7325()
            : entity instanceof class_1309 && !entity.method_7325();
      } else {
         return false;
      }
   }

   private Boolean equals2() {
      return this.colorModeSetting.equals("Custom");
   }

   private Boolean equals3() {
      return this.colorModeSetting.equals("Gradient");
   }

   private Boolean computeBoolean2() {
      return !this.styleSetting.equals("Aura");
   }

   private float computeFloatForEntity(class_1297 entity) {
      long longValue = this.longByInteger.getOrDefault(entity.method_5628(), System.currentTimeMillis());
      float floatValue = class_3532.method_15363((float)(System.currentTimeMillis() - longValue) / 220.0F, 0.0F, 1.0F);
      return 1.0F - (1.0F - floatValue) * (1.0F - floatValue);
   }

   @Override
   public void onDisable() {
      this.longByInteger.clear();
      super.onDisable();
   }
}
