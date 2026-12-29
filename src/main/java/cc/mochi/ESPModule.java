package cc.mochi262;

import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.impl.render.Render3DEvent;
import java.awt.Color;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_3532;

public class ESPModule extends Module {
   private final BooleanSetting outlineSetting;
   private final BooleanSetting fillSetting;
   private final BooleanSetting healthSetting;
   private final BooleanSetting distanceSetting;
   private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Box", "Box", "Corners", "Filled", "3D Box");
   private final BooleanSetting showSelfSetting;
   private final BooleanSetting labelBackgroundSetting;
   private final ColorSetting hostileColorSetting;
   private final DoubleSetting labelSizeSetting;
   private final ColorSetting playerColorSetting;
   private final BooleanSetting nameSetting;
   private static final FontFace fontFace = FontFace.SEMIBOLD;
   private final BooleanSetting playersSetting;
   private final BooleanSetting passivesSetting;
   private final DoubleSetting rangeSetting;
   private final ColorSetting passiveColorSetting;
   private final BooleanSetting hostilesSetting;
   private final DoubleSetting fillAlphaSetting;
   private final ChoiceSetting colorModeSetting;
   private final BooleanSetting teamCheckSetting;
   private final Map<Integer, Long> longByInteger;
   private static final FontFace fontFace2 = FontFace.MEDIUM;
   private final BooleanSetting healthBarSetting;
   private final ColorSetting friendColorSetting;
   private final BooleanSetting fadeInSetting;

   @EventHandler
   private void onRender3D(Render3DEvent render3DEvent) {
      if (this.modeSetting.equals("3D Box")
         && !this.isWorldUnavailable()
         && mc.field_1687 != null
         && mc.field_1724 != null
         && !GlCapabilities.checkCondition5()) {
         long longValue = System.currentTimeMillis();
         float tickDelta = render3DEvent.getTickDelta();

         for (class_1297 entity : mc.field_1687.method_18112()) {
            if (this.testEntity(entity) && this.longByInteger.containsKey(entity.method_5628())) {
               float floatValue = this.computeFloatForEntity(entity, longValue);
               if (!(floatValue <= 0.01F)) {
                  double doubleValue = class_3532.method_16436(tickDelta, entity.field_6014, entity.method_23317()) - entity.method_23317();
                  double doubleValue2 = class_3532.method_16436(tickDelta, entity.field_6036, entity.method_23318()) - entity.method_23318();
                  double doubleValue3 = class_3532.method_16436(tickDelta, entity.field_5969, entity.method_23321()) - entity.method_23321();
                  class_238 box = entity.method_5829().method_989(doubleValue, doubleValue2, doubleValue3).method_1014(0.02);
                  int rgb = this.computeColorForEntity(entity).getRGB();
                  if (this.fillSetting.getValue()) {
                     Render3D.updateStateForBox2(box, Render3D.computeInt2(rgb, (int)(this.fillAlphaSetting.getValue() * floatValue)), true);
                  }

                  if (this.outlineSetting.getValue()) {
                     Render3D.updateStateForBox(box, Render3D.computeFloat(1.5F), Render3D.computeInt2(rgb, (int)(235.0F * floatValue)), true);
                  }
               }
            }
         }
      }
   }

   private void updateStateForRender2DEvent(Render2DEvent render2DEvent, class_1297 entity, float[] floatArray, long longValue) {
      float x = floatArray[0];
      float y = floatArray[1];
      float width = floatArray[2];
      float height = floatArray[3];
      if (!(width < 1.5F) && !(height < 1.5F)) {
         float floatValue = this.computeFloatForEntity(entity, longValue);
         if (!(floatValue <= 0.01F)) {
            Color color = this.computeColorForEntity(entity);
            if (!this.modeSetting.equals("3D Box") && (this.fillSetting.getValue() || this.modeSetting.equals("Filled"))) {
               int intValue = (int)(Math.max(this.modeSetting.equals("Filled") ? 40.0 : 0.0, this.fillAlphaSetting.getValue()) * floatValue);
               if (intValue > 0) {
                  HudBloomRenderer.fillRoundedRect(x, y, width, height, 1.5F, createColor(color, intValue));
               }
            }

            if (this.modeSetting.equals("Corners")) {
               updateStateForColor(x, y, width, height, color, floatValue);
            } else if (this.outlineSetting.getValue() && !this.modeSetting.equals("3D Box")) {
               HudBloomRenderer.strokeRoundedRect(
                  x, y, width, height, 1.5F, class_3532.method_15363(width * 0.012F, 1.0F, 2.2F), createColor(color, (int)(235.0F * floatValue))
               );
            }

            if (this.healthBarSetting.getValue() && entity instanceof class_1309 var15) {
               this.updateStateForLivingEntity(x, y, width, height, var15, color, floatValue);
            }

            this.updateStateForRender2DEvent2(render2DEvent, entity, x, y, width, height, color, floatValue);
         }
      }
   }

   private static Color createColor(Color color, int intValue) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340(intValue, 0, 255));
   }

   private Boolean equals() {
      return this.colorModeSetting.equals("Per Type");
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (!this.isWorldUnavailable() && mc.field_1687 != null && mc.field_1724 != null && !GlCapabilities.checkCondition5()) {
         long longValue = System.currentTimeMillis();
         float tickProgress = mc.method_61966().method_60637(true);

         try (UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForRender2DEvent(render2DEvent)) {
            for (class_1297 entity : mc.field_1687.method_18112()) {
               if (this.testEntity(entity)) {
                  this.longByInteger.putIfAbsent(entity.method_5628(), longValue);
                  double doubleValue = class_3532.method_16436(tickProgress, entity.field_6014, entity.method_23317());
                  double doubleValue2 = class_3532.method_16436(tickProgress, entity.field_6036, entity.method_23318());
                  double doubleValue3 = class_3532.method_16436(tickProgress, entity.field_5969, entity.method_23321());
                  float[] floatArray = ScreenProjectionMath.computeFloatArray(
                     doubleValue, doubleValue2, doubleValue3, entity.method_17681() / 2.0, entity.method_17682()
                  );
                  if (floatArray != null && !(floatArray[2] * floatArray[3] > 400000.0F)) {
                     this.updateStateForRender2DEvent(render2DEvent, entity, floatArray, longValue);
                  }
               }
            }
         }

         this.longByInteger.keySet().removeIf(integer -> checkCondition(integer));
      }
   }

   private static boolean checkCondition(Integer integer) {
      return mc.field_1687.method_8469(integer) == null;
   }

   @Override
   public void onDisable() {
      this.longByInteger.clear();
      super.onDisable();
   }

   public ESPModule() {
      super("ESP", "Draws entities through walls with labels", -1, ModuleCategory.RENDER);
      this.outlineSetting = new BooleanSetting("Outline", true);
      this.fillSetting = new BooleanSetting("Fill", false);
      this.fillAlphaSetting = new DoubleSetting("Fill Alpha", 0.0, 120.0, 38.0, 2.0);
      this.healthBarSetting = new BooleanSetting("Health Bar", true);
      this.nameSetting = new BooleanSetting("Name", true);
      this.healthSetting = new BooleanSetting("Health", true);
      this.distanceSetting = new BooleanSetting("Distance", true);
      this.labelSizeSetting = new DoubleSetting("Label Size", 7.0, 16.0, 9.0, 1.0);
      this.labelBackgroundSetting = new BooleanSetting("Label Background", true);
      this.rangeSetting = new DoubleSetting("Range", 10.0, 256.0, 96.0, 4.0);
      this.showSelfSetting = new BooleanSetting("Show Self", false);
      this.playersSetting = new BooleanSetting("Players", true);
      this.passivesSetting = new BooleanSetting("Passives", false);
      this.hostilesSetting = new BooleanSetting("Hostiles", true);
      this.teamCheckSetting = new BooleanSetting("Team Check", true);
      this.colorModeSetting = new ChoiceSetting("Color Mode", "Theme", "Theme", "Per Type");
      this.playerColorSetting = new ColorSetting("Player Color", new Color(255, 255, 255));
      this.passiveColorSetting = new ColorSetting("Passive Color", new Color(120, 235, 120));
      this.hostileColorSetting = new ColorSetting("Hostile Color", new Color(255, 85, 85));
      this.friendColorSetting = new ColorSetting("Friend Color", new Color(176, 96, 232));
      this.fadeInSetting = new BooleanSetting("Fade In", true);
      this.longByInteger = new HashMap<>();
      this.addSettings(
         this.modeSetting,
         this.outlineSetting,
         this.fillSetting,
         this.fillAlphaSetting,
         this.healthBarSetting,
         this.nameSetting,
         this.healthSetting,
         this.distanceSetting,
         this.labelSizeSetting,
         this.labelBackgroundSetting,
         this.rangeSetting,
         this.showSelfSetting,
         this.playersSetting,
         this.passivesSetting,
         this.hostilesSetting,
         this.teamCheckSetting,
         this.colorModeSetting,
         this.playerColorSetting,
         this.passiveColorSetting,
         this.hostileColorSetting,
         this.friendColorSetting,
         this.fadeInSetting
      );
      this.outlineSetting.setVisibility(() -> this.computeBoolean());
      this.fillAlphaSetting.setVisibility(() -> this.fillSetting.getValue());
      this.playerColorSetting.setVisibility(() -> this.equals3());
      this.passiveColorSetting.setVisibility(() -> this.equals2());
      this.hostileColorSetting.setVisibility(() -> this.equals4());
      this.friendColorSetting.setVisibility(() -> this.equals());
   }

   private Color computeColorForEntity(class_1297 entity) {
      if (entity instanceof class_1657 var2 && FriendManager.testUUID(var2.method_5667())) {
         return this.friendColorSetting.getValue();
      } else if (this.colorModeSetting.equals("Theme")) {
         return ThemeSnapshot.computeColorForColor(ClickGuiModule.computeThemeSnapshot().getAccent2());
      } else if (entity instanceof class_1657) {
         return this.playerColorSetting.getValue();
      } else if (entity instanceof class_1296) {
         return this.passiveColorSetting.getValue();
      } else {
         return entity instanceof class_1588
            ? this.hostileColorSetting.getValue()
            : ThemeSnapshot.computeColorForColor(ClickGuiModule.computeThemeSnapshot().getAccent2());
      }
   }

   private void updateStateForLivingEntity(float floatValue, float y, float floatValue2, float height, class_1309 livingEntity, Color color, float floatValue3) {
      float floatValue4 = class_3532.method_15363(livingEntity.method_6032() / Math.max(livingEntity.method_6063(), 1.0F), 0.0F, 1.0F);
      boolean booleanValue = floatValue - 3.5F > 1.0F;
      float x = booleanValue ? floatValue - 3.5F : floatValue + floatValue2 + 1.5F;
      HudBloomRenderer.fillRect(x, y, 2.0F, height, new Color(0, 0, 0, (int)(150.0F * floatValue3)));
      Color color2 = new Color(90, 224, 120);
      Color color3 = new Color(232, 76, 76);
      Color color4 = floatValue4 > 0.5F ? color2 : computeColorForColor(color3, color2, floatValue4 * 2.0F);
      HudBloomRenderer.fillRect(x, y + height * (1.0F - floatValue4), 2.0F, height * floatValue4, createColor(color4, (int)(245.0F * floatValue3)));
      HudBloomRenderer.fillRect(
         booleanValue ? x + 2.0F : x - 0.6F,
         y + height * (1.0F - floatValue4),
         0.6F,
         Math.max(1.0F, height * floatValue4),
         createColor(color, (int)(170.0F * floatValue3))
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

   private Boolean equals2() {
      return this.colorModeSetting.equals("Per Type");
   }

   private Boolean equals3() {
      return this.colorModeSetting.equals("Per Type");
   }

   private float computeFloatForEntity(class_1297 entity, long longValue) {
      if (!this.fadeInSetting.getValue()) {
         return 1.0F;
      }

      long longValue2 = this.longByInteger.getOrDefault(entity.method_5628(), longValue);
      float floatValue = class_3532.method_15363((float)(longValue - longValue2) / 200.0F, 0.0F, 1.0F);
      return 1.0F - (1.0F - floatValue) * (1.0F - floatValue);
   }

   private Boolean equals4() {
      return this.colorModeSetting.equals("Per Type");
   }

   private Boolean computeBoolean() {
      return this.modeSetting.equals("Box") || this.modeSetting.equals("3D Box");
   }

   private void updateStateForRender2DEvent2(
      Render2DEvent render2DEvent, class_1297 entity, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, float floatValue5
   ) {
      if (this.nameSetting.getValue() || this.healthSetting.getValue() || this.distanceSetting.getValue()) {
         float value = (float)this.labelSizeSetting.getValue();
         String string = entity.method_5477().getString();
         String text = "";
         if (this.healthSetting.getValue() && entity instanceof class_1309 var12) {
            text = String.format(Locale.ROOT, "%.1f", var12.method_6032());
         }

         String text2 = this.distanceSetting.getValue() ? String.valueOf(Math.round(mc.field_1724.method_5739(entity))) : "";
         float floatValue6 = HudBloomRenderer.measureFontHeight(value, fontFace);
         float floatValue7 = this.nameSetting.getValue() ? HudBloomRenderer.measureText(string, value, fontFace) : 0.0F;
         float floatValue8 = 0.0F;
         if (!text.isEmpty()) {
            floatValue8 = 4.0F + HudBloomRenderer.measureText(text, value - 0.5F, fontFace2);
         }

         if (!text2.isEmpty()) {
            floatValue8 += 4.0F + HudBloomRenderer.measureText(text2, value - 0.5F, fontFace2);
         }

         float floatValue9 = floatValue7 + floatValue8;
         if (!(floatValue9 <= 0.0F)) {
            float floatValue10 = floatValue + floatValue3 / 2.0F;
            float x = floatValue10 - floatValue9 / 2.0F;
            float y = floatValue2 - floatValue6 - 3.5F;
            if (this.labelBackgroundSetting.getValue()) {
               HudBloomRenderer.fillRoundedRect(
                  x - 2.5F, y - 1.5F, floatValue9 + 5.0F, floatValue6 + 3.0F, 2.5F, new Color(0, 0, 0, (int)(120.0F * floatValue5))
               );
            }

            float x2 = x;
            if (this.nameSetting.getValue()) {
               HudBloomRenderer.drawText(string, x, y, value, createColor(color, (int)(250.0F * floatValue5)), fontFace);
               x2 = x + floatValue7;
            }

            if (!text.isEmpty()) {
               x2 += 4.0F;
               HudBloomRenderer.drawText(text, x2, y + 0.4F, value - 0.5F, createColor(new Color(255, 255, 255), (int)(225.0F * floatValue5)), fontFace2);
               x2 += HudBloomRenderer.measureText(text, value - 0.5F, fontFace2);
            }

            if (!text2.isEmpty()) {
               x2 += 4.0F;
               HudBloomRenderer.drawText(text2, x2, y + 0.4F, value - 0.5F, createColor(new Color(200, 200, 205), (int)(215.0F * floatValue5)), fontFace2);
            }
         }
      }
   }

   private static void updateStateForColor(float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, float floatValue5) {
      float floatValue6 = class_3532.method_15363(Math.min(floatValue3, floatValue4) * 0.22F, 3.0F, 12.0F);
      float thickness = class_3532.method_15363(floatValue3 * 0.02F, 1.0F, 2.4F);
      Color color2 = createColor(color, (int)(240.0F * floatValue5));
      float[][] floatArrayArray = new float[][]{
         {floatValue, floatValue2, 1.0F, 1.0F},
         {floatValue + floatValue3, floatValue2, -1.0F, 1.0F},
         {floatValue, floatValue2 + floatValue4, 1.0F, -1.0F},
         {floatValue + floatValue3, floatValue2 + floatValue4, -1.0F, -1.0F}
      };

      for (float[] floatArray : floatArrayArray) {
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0] + floatValue6 * floatArray[2], floatArray[1], thickness, color2);
         HudBloomRenderer.drawLine(floatArray[0], floatArray[1], floatArray[0], floatArray[1] + floatValue6 * floatArray[3], thickness, color2);
      }
   }

   private boolean testPlayerEntity(class_1657 playerEntity) {
      return mc.field_1724.method_5781() != null && playerEntity.method_5781() != null ? mc.field_1724.method_5781().equals(playerEntity.method_5781()) : false;
   }

   private boolean testEntity(class_1297 entity) {
      if (entity == mc.field_1724 && !this.showSelfSetting.getValue()) {
         return false;
      }

      if (mc.field_1724.method_5739(entity) > this.rangeSetting.getValue()) {
         return false;
      }

      if (!(entity instanceof class_1657 var2)) {
         if (entity instanceof class_1296) {
            return this.passivesSetting.getValue();
         } else {
            return entity instanceof class_1588 ? this.hostilesSetting.getValue() : false;
         }
      } else {
         return !this.playersSetting.getValue() ? false : !this.teamCheckSetting.getValue() || !this.testPlayerEntity(var2);
      }
   }
}
