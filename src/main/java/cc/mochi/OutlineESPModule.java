package cc.mochi262;

import cc.mochi262.event.impl.render.Render2DEvent;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_3532;

public class OutlineESPModule extends Module {
   private final BooleanSetting showPassivesSetting;
   private final ColorSetting playerColorSetting;
   private final DoubleSetting rangeSetting;
   private final BooleanSetting showSelfSetting;
   private final ColorSetting passiveColorSetting;
   private static OutlineESPModule outlineESPModule;
   private final BooleanSetting highlightBracketsSetting;
   private final Map<Integer, Long> longByInteger;
   private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Per Type");
   private final ColorSetting hostileColorSetting;
   private final DoubleSetting bracketAlphaSetting;
   private final BooleanSetting showHostilesSetting;
   private final BooleanSetting teamCheckSetting;

   public OutlineESPModule() {
      super("Outline ESP", "Glowing outlines with theme-tinted highlights", ModuleCategory.RENDER);
      this.showSelfSetting = new BooleanSetting("Show Self", false);
      this.teamCheckSetting = new BooleanSetting("Team Check", false);
      this.showPassivesSetting = new BooleanSetting("Show Passives", false);
      this.showHostilesSetting = new BooleanSetting("Show Hostiles", false);
      this.highlightBracketsSetting = new BooleanSetting("Highlight Brackets", true);
      this.bracketAlphaSetting = new DoubleSetting("Bracket Alpha", 40.0, 255.0, 200.0, 5.0);
      this.rangeSetting = new DoubleSetting("Range", 10.0, 200.0, 100.0, 5.0);
      this.playerColorSetting = new ColorSetting("Player Color", new Color(255, 255, 255));
      this.passiveColorSetting = new ColorSetting("Passive Color", new Color(0, 255, 0));
      this.hostileColorSetting = new ColorSetting("Hostile Color", new Color(255, 0, 0));
      this.longByInteger = new HashMap<>();
      outlineESPModule = this;
      this.addSettings(
         this.colorModeSetting,
         this.showSelfSetting,
         this.teamCheckSetting,
         this.showPassivesSetting,
         this.showHostilesSetting,
         this.highlightBracketsSetting,
         this.bracketAlphaSetting,
         this.rangeSetting,
         this.playerColorSetting,
         this.passiveColorSetting,
         this.hostileColorSetting
      );
      this.playerColorSetting.setVisibility(() -> this.equals3());
      this.passiveColorSetting.setVisibility(() -> this.equals());
      this.hostileColorSetting.setVisibility(() -> this.equals2());
      this.bracketAlphaSetting.setVisibility(() -> this.highlightBracketsSetting.getValue());
   }

   public static OutlineESPModule getOutlineESPModule() {
      return outlineESPModule;
   }

   private void updateStateForThemeSnapshot(ThemeSnapshot themeSnapshot, class_1297 entity, float[] floatArray) {
      long longValue = this.longByInteger.getOrDefault(entity.method_5628(), System.currentTimeMillis());
      float floatValue = class_3532.method_15363((float)(System.currentTimeMillis() - longValue) / 220.0F, 0.0F, 1.0F);
      float floatValue2 = 1.0F - (1.0F - floatValue) * (1.0F - floatValue);
      float floatValue3 = floatArray[0];
      float floatValue4 = floatArray[1];
      float floatValue5 = floatArray[2];
      float floatValue6 = floatArray[3];
      if (!(floatValue5 * floatValue6 > 400000.0F)) {
         Color color = this.computeColorForEntity2(entity);
         if (entity instanceof class_1657 var13 && FriendManager.testUUID(var13.method_5667())) {
            color = new Color(176, 96, 232);
         }

         float floatValue7 = entity instanceof class_1309 var14
            ? class_3532.method_15363(var14.method_6032() / Math.max(var14.method_6063(), 1.0F), 0.0F, 1.0F)
            : 1.0F;
         int intValue = (int)(this.bracketAlphaSetting.intValue() * floatValue2);
         float floatValue8 = class_3532.method_15363(Math.min(floatValue5, floatValue6) * 0.2F, 3.0F, 14.0F);
         float thickness = class_3532.method_15363(floatValue5 * 0.018F, 1.0F, 2.6F);
         Color color2 = createColor(color, intValue);
         Color color3 = createColor(color, intValue / 4);
         float[][] floatArrayArray = new float[][]{
            {floatValue3 + 1.5F, floatValue4 + 1.5F, 1.0F, 1.0F},
            {floatValue3 + floatValue5 - 1.5F, floatValue4 + 1.5F, -1.0F, 1.0F},
            {floatValue3 + 1.5F, floatValue4 + floatValue6 - 1.5F, 1.0F, -1.0F},
            {floatValue3 + floatValue5 - 1.5F, floatValue4 + floatValue6 - 1.5F, -1.0F, -1.0F}
         };

         for (float[] floatArray2 : floatArrayArray) {
            HudBloomRenderer.drawLine(floatArray2[0], floatArray2[1], floatArray2[0] + floatValue8 * floatArray2[2], floatArray2[1], thickness + 2.2F, color3);
            HudBloomRenderer.drawLine(floatArray2[0], floatArray2[1], floatArray2[0], floatArray2[1] + floatValue8 * floatArray2[3], thickness + 2.2F, color3);
            HudBloomRenderer.drawLine(floatArray2[0], floatArray2[1], floatArray2[0] + floatValue8 * floatArray2[2], floatArray2[1], thickness, color2);
            HudBloomRenderer.drawLine(floatArray2[0], floatArray2[1], floatArray2[0], floatArray2[1] + floatValue8 * floatArray2[3], thickness, color2);
         }

         Color color4 = ThemeSnapshot.computeColorForColor(themeSnapshot.getDanger());
         Color color5 = ThemeSnapshot.computeColorForColor(computeColorForColor(color, Color.WHITE, 0.3F));
         float floatValue9 = (floatValue5 - floatValue8 * 2.0F - 4.0F) * floatValue7;
         HudBloomRenderer.drawLine(
            floatValue3 + floatValue8 + 2.0F,
            floatValue4 + floatValue6 - 0.5F,
            floatValue3 + floatValue8 + 2.0F + floatValue9,
            floatValue4 + floatValue6 - 0.5F,
            1.6F,
            createColor(computeColorForColor(color5, color4, 1.0F - floatValue7), (int)(intValue * 0.8F))
         );
      }
   }

   private Boolean equals() {
      return this.colorModeSetting.equals("Per Type");
   }

   private static Color createColor(Color color, int intValue) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340(intValue, 0, 255));
   }

   public int computeIntForEntity(class_1297 entity) {
      if (this.isEnabled() && !this.isWorldUnavailable() && this.testEntity(entity)) {
         Color color = this.computeColorForEntity2(entity);
         return color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
      } else {
         return -1;
      }
   }

   @Override
   public void onDisable() {
      this.longByInteger.clear();
      super.onDisable();
   }

   private Color computeColorForEntity(class_1297 entity) {
      if (entity instanceof class_1657) {
         return this.playerColorSetting.getValue();
      } else if (entity instanceof class_1296) {
         return this.passiveColorSetting.getValue();
      } else {
         return entity instanceof class_1588
            ? this.hostileColorSetting.getValue()
            : ThemeSnapshot.computeColorForColor(ClickGuiModule.computeThemeSnapshot().getAccent2());
      }
   }

   private Color computeColorForEntity2(class_1297 entity) {
      if (entity instanceof class_1657 var2 && FriendManager.testUUID(var2.method_5667())) {
         return new Color(176, 96, 232);
      } else {
         return this.colorModeSetting.equals("Mochi Theme")
            ? ThemeSnapshot.computeColorForColor(ClickGuiModule.computeThemeSnapshot().getAccent2())
            : this.computeColorForEntity(entity);
      }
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
            return this.showPassivesSetting.getValue();
         } else {
            return entity instanceof class_1588 ? this.showHostilesSetting.getValue() : false;
         }
      } else {
         return !this.teamCheckSetting.getValue() || !this.testPlayerEntity(var2);
      }
   }

   private boolean testPlayerEntity(class_1657 playerEntity) {
      return mc.field_1724.method_5781() != null && playerEntity.method_5781() != null ? mc.field_1724.method_5781().equals(playerEntity.method_5781()) : false;
   }

   public boolean testEntity2(class_1297 entity) {
      return this.isEnabled() && !this.isWorldUnavailable() ? this.testEntity(entity) : false;
   }

   private static boolean checkCondition(Integer integer) {
      return mc.field_1687.method_8469(integer) == null;
   }

   private Boolean equals2() {
      return this.colorModeSetting.equals("Per Type");
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (this.highlightBracketsSetting.getValue()
         && !this.isWorldUnavailable()
         && mc.field_1687 != null
         && mc.field_1724 != null
         && !GlCapabilities.checkCondition5()) {
         ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
         float tickProgress = mc.method_61966().method_60637(true);
         long longValue = System.currentTimeMillis();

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
                  if (floatArray != null) {
                     this.updateStateForThemeSnapshot(themeSnapshot, entity, floatArray);
                  }
               }
            }
         }

         this.longByInteger.keySet().removeIf(integer -> checkCondition(integer));
      }
   }

   private Boolean equals3() {
      return this.colorModeSetting.equals("Per Type");
   }

   private static Color computeColorForColor(Color color, Color color2, float floatValue) {
      floatValue = class_3532.method_15363(floatValue, 0.0F, 1.0F);
      return new Color(
         Math.round(color.getRed() + (color2.getRed() - color.getRed()) * floatValue),
         Math.round(color.getGreen() + (color2.getGreen() - color.getGreen()) * floatValue),
         Math.round(color.getBlue() + (color2.getBlue() - color.getBlue()) * floatValue)
      );
   }
}
