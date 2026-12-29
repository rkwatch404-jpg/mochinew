package cc.mochi262;

import cc.mochi262.event.impl.render.Render3DEvent;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1536;
import net.minecraft.class_1667;
import net.minecraft.class_1675;
import net.minecraft.class_1679;
import net.minecraft.class_1680;
import net.minecraft.class_1681;
import net.minecraft.class_1683;
import net.minecraft.class_1684;
import net.minecraft.class_1685;
import net.minecraft.class_1686;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1771;
import net.minecraft.class_1776;
import net.minecraft.class_1779;
import net.minecraft.class_1787;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1812;
import net.minecraft.class_1823;
import net.minecraft.class_1835;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class TrajectoriesModule extends Module {
   private final BooleanSetting landingReticleSetting;
   private final BooleanSetting trackThrownSetting;
   private final DoubleSetting dotSpacingSetting;
   private final ColorSetting customColorSetting;
   private final BooleanSetting showLandingPointSetting;
   private final DoubleSetting pointSizeSetting;
   private final DoubleSetting trackDurationSSetting;
   private final ChoiceSetting colorModeSetting;
   private final Map<class_1297, TrajectoryTrail> trajectoryTrailByEntity;
   private final BooleanSetting throughWallsSetting;
   private final DoubleSetting maxPointsSetting;
   private final ChoiceSetting pathStyleSetting = new ChoiceSetting("Path Style", "Glow Line", "Glow Line", "Dots", "Fading Line");
   private final DoubleSetting lineWidthSetting;

   private static boolean testEntity(class_1297 entity) {
      return !entity.method_7325() && entity != mc.field_1724;
   }

   private void updateStateForVec3d(class_243 pos, Color color, class_239 hitResult, ThemeSnapshot themeSnapshot, boolean booleanValue) {
      long longValue = System.currentTimeMillis();
      float floatValue = (float)(Math.sin(longValue / 260.0) + 1.0) * 0.5F;
      double doubleValue = this.pointSizeSetting.getValue() * 0.045;
      if (hitResult instanceof class_3966 var35) {
         int rgb = ThemeSnapshot.computeColorForColor(themeSnapshot.getDanger()).getRGB();
         class_238 box = var35.method_17782().method_5829().method_1014(0.04 + floatValue * 0.03);
         Render3D.updateStateForBox2(box, Render3D.computeInt2(rgb, 34), booleanValue);
         Render3D.updateStateForBox(box, Render3D.computeFloat(1.6F), Render3D.computeInt2(rgb, 215), booleanValue);
      } else {
         class_243 vec3d = new class_243(0.0, 1.0, 0.0);
         if (hitResult instanceof class_3965 var12 && hitResult.method_17783() == class_240.field_1332) {
            vec3d = class_243.method_24954(var12.method_17780().method_62675());
            pos = var12.method_17784();
         }

         class_243 vec3d2 = pos.method_1019(vec3d.method_1021(0.012));
         int rgb2 = color.getRGB();
         int intValue = rgb2 & 16777215;
         Render3D.updateStateForVec3d(vec3d2, vec3d, 0.0, doubleValue * 0.55, -419430401, Render3D.computeInt2(rgb2, 235), 32, booleanValue);
         Render3D.updateStateForVec3d(
            vec3d2, vec3d, doubleValue * 0.55, doubleValue * (1.9 + floatValue * 0.5), Render3D.computeInt2(rgb2, 70), intValue, 40, booleanValue
         );
         double doubleValue2 = doubleValue * (2.2 + floatValue * 0.6);
         Render3D.updateStateForVec3d(
            vec3d2, vec3d, doubleValue2, doubleValue2 + 0.02, Render3D.computeInt2(rgb2, 190), Render3D.computeInt2(rgb2, 190), 48, booleanValue
         );
         if (this.landingReticleSetting.getValue()) {
            class_243 vec3d3 = Math.abs(vec3d.field_1351) < 0.9 ? new class_243(0.0, 1.0, 0.0) : new class_243(1.0, 0.0, 0.0);
            class_243 vec3d4 = vec3d.method_1036(vec3d3).method_1029();
            class_243 vec3d5 = vec3d.method_1036(vec3d4);
            double doubleValue3 = doubleValue2 + 0.07 + floatValue * 0.03;
            double doubleValue4 = 0.09 + floatValue * 0.04;
            float floatValue2 = Render3D.computeFloat(1.4F);
            int intValue2 = Render3D.computeInt2(rgb2, 200);

            for (class_243 vec3d6 : new class_243[]{vec3d4, vec3d4.method_22882(), vec3d5, vec3d5.method_22882()}) {
               class_243 vec3d7 = vec3d2.method_1019(vec3d6.method_1021(doubleValue3));
               class_243 vec3d8 = vec3d2.method_1019(vec3d6.method_1021(doubleValue3 + doubleValue4));
               Render3D.updateState9(
                  vec3d7.field_1352,
                  vec3d7.field_1351,
                  vec3d7.field_1350,
                  vec3d8.field_1352,
                  vec3d8.field_1351,
                  vec3d8.field_1350,
                  floatValue2,
                  intValue2,
                  booleanValue
               );
            }
         }
      }
   }

   private class_243 computeVec3d(float floatValue, float floatValue2) {
      float floatValue3 = floatValue * (float) (Math.PI / 180.0);
      float floatValue4 = -floatValue2 * (float) (Math.PI / 180.0);
      float floatValue5 = (float)Math.cos(floatValue4);
      float floatValue6 = (float)Math.sin(floatValue4);
      float floatValue7 = (float)Math.cos(floatValue3);
      float floatValue8 = (float)Math.sin(floatValue3);
      return new class_243(floatValue6 * floatValue7, -floatValue8, floatValue5 * floatValue7);
   }

   private boolean testItemStack(class_1799 itemStack) {
      class_1792 item = itemStack.method_7909();
      return item instanceof class_1753
         || item instanceof class_1764
         || item instanceof class_1835
         || item instanceof class_1823
         || item instanceof class_1771
         || item instanceof class_1776
         || item instanceof class_1779
         || item instanceof class_1812
         || item instanceof class_1787;
   }

   private TrajectoryPoints computeTrajectoryPointsForItemStack(class_1799 itemStack) {
      TrajectoryPoints trajectoryPoints = new TrajectoryPoints();
      List points = trajectoryPoints.points;
      class_1792 item = itemStack.method_7909();
      if (item instanceof class_1776) {
         TrajectoryResult trajectoryResult = TrajectoryPlanner.computeTrajectoryResultForClientPlayerEntity(
            mc.field_1724, mc.field_1687, this.maxPointsSetting.intValue()
         );
         points.addAll(trajectoryResult.getPoints());
         trajectoryPoints.hitResult = trajectoryResult.getHit();
         return trajectoryPoints;
      }

      float tickProgress = mc.method_61966().method_60637(true);
      double doubleValue = mc.field_1724.field_6014 + (mc.field_1724.method_23317() - mc.field_1724.field_6014) * tickProgress;
      double doubleValue2 = mc.field_1724.field_6036 + (mc.field_1724.method_23318() - mc.field_1724.field_6036) * tickProgress;
      double doubleValue3 = mc.field_1724.field_5969 + (mc.field_1724.method_23321() - mc.field_1724.field_5969) * tickProgress;
      float floatValue = mc.field_1724.field_5982 + (mc.field_1724.method_36454() - mc.field_1724.field_5982) * tickProgress;
      float floatValue2 = mc.field_1724.field_6004 + (mc.field_1724.method_36455() - mc.field_1724.field_6004) * tickProgress;
      class_243 vec3d32 = new class_243(doubleValue, doubleValue2 + mc.field_1724.method_5751(), doubleValue3);
      class_243 vec3d2 = this.computeVec3d(floatValue2, floatValue);
      float floatValue3 = this.computeFloatForItem(item, itemStack);
      vec3d2 = vec3d2.method_1021(floatValue3);
      float floatValue4 = this.computeFloatForItem2(item);
      float floatConstant = this.getFloatConstant(item);
      int intValue = this.maxPointsSetting.intValue();

      for (int intValue2 = 0; intValue2 < intValue; intValue2++) {
         points.add(vec3d32);
         class_243 vec3d3 = vec3d32.method_1019(vec3d2);
         class_239 hitResult = this.computeHitResultForVec3d(vec3d32, vec3d3);
         if (hitResult != null && hitResult.method_17783() != class_240.field_1333) {
            points.add(hitResult.method_17784());
            trajectoryPoints.hitResult = hitResult;
            break;
         }

         vec3d32 = vec3d3;
         vec3d2 = vec3d2.method_1021(floatConstant);
         vec3d2 = vec3d2.method_1031(0.0, -floatValue4, 0.0);
         if (vec3d2.method_1027() < 0.001) {
            break;
         }
      }

      return trajectoryPoints;
   }

   private void updateState() {
      this.trajectoryTrailByEntity.entrySet().removeIf(entry -> this.testEntry(entry));

      for (class_1297 entity : mc.field_1687.method_18112()) {
         if (this.testEntity2(entity)
            && !this.trajectoryTrailByEntity.containsKey(entity)
            && entity.field_6012 < 5
            && entity.method_5858(mc.field_1724) < 100.0) {
            this.trajectoryTrailByEntity.put(entity, new TrajectoryTrail());
         }
      }

      float tickProgress = mc.method_61966().method_60637(true);

      for (Entry entry2 : this.trajectoryTrailByEntity.entrySet()) {
         class_1297 key = (class_1297)entry2.getKey();
         TrajectoryTrail value = (TrajectoryTrail)entry2.getValue();
         double doubleValue = key.field_6014 + (key.method_23317() - key.field_6014) * tickProgress;
         double doubleValue2 = key.field_6036 + (key.method_23318() - key.field_6036) * tickProgress;
         double doubleValue3 = key.field_5969 + (key.method_23321() - key.field_5969) * tickProgress;
         class_243 vec3d = new class_243(doubleValue, doubleValue2, doubleValue3);
         if (value.points.isEmpty() || value.points.get(value.points.size() - 1).method_1025(vec3d) > 0.01) {
            value.points.add(vec3d);
            if (value.points.size() > this.maxPointsSetting.intValue()) {
               value.points.remove(0);
            }
         }
      }
   }

   private float computeFloatForItem(class_1792 item, class_1799 itemStack) {
      if (item instanceof class_1753) {
         int itemUseTime = mc.field_1724.method_6048();
         float pullProgress = class_1753.method_7722(itemUseTime);
         return pullProgress * 3.0F;
      } else if (item instanceof class_1764) {
         return 3.15F;
      } else if (item instanceof class_1835) {
         return 2.5F;
      } else if (item instanceof class_1823 || item instanceof class_1771 || item instanceof class_1776) {
         return 1.5F;
      } else if (!(item instanceof class_1779) && !(item instanceof class_1812)) {
         return item instanceof class_1787 ? 1.5F : 1.5F;
      } else {
         return 1.0F;
      }
   }

   private float getFloatConstant(class_1792 item) {
      return 0.99F;
   }

   private boolean testItemStack2(class_1799 itemStack) {
      class_1792 item = itemStack.method_7909();
      if (item instanceof class_1753) {
         return mc.field_1724.method_6115() && mc.field_1724.method_6048() > 0;
      }

      if (item instanceof class_1764) {
         return class_1764.method_7781(itemStack);
      }

      if (!(item instanceof class_1835)) {
         if (!(item instanceof class_1823)
            && !(item instanceof class_1771)
            && !(item instanceof class_1776)
            && !(item instanceof class_1779)
            && !(item instanceof class_1812)) {
            return item instanceof class_1787 ? mc.field_1724.method_6115() : false;
         } else {
            return true;
         }
      } else {
         return mc.field_1724.method_6115() && mc.field_1724.method_6048() > 0;
      }
   }

   private static Color computeColorForColor(Color color, Color color2, float floatValue) {
      floatValue = class_3532.method_15363(floatValue, 0.0F, 1.0F);
      return new Color(
         Math.round(color.getRed() + (color2.getRed() - color.getRed()) * floatValue),
         Math.round(color.getGreen() + (color2.getGreen() - color.getGreen()) * floatValue),
         Math.round(color.getBlue() + (color2.getBlue() - color.getBlue()) * floatValue)
      );
   }

   private void updateStateForList(List list, Color color, boolean booleanValue, class_239 hitResult, ThemeSnapshot themeSnapshot) {
      if (list.size() >= 2) {
         boolean value = this.throughWallsSetting.getValue();
         float floatValue = Render3D.computeFloat(this.lineWidthSetting.floatValue());
         String selected = this.pathStyleSetting.getSelected();
         int rgb = color.getRGB();
         int intValue = list.size() - 1;
         if (!selected.equals("Dots")) {
            for (int intValue2 = 0; intValue2 < intValue; intValue2++) {
               class_243 vec3d = (class_243)list.get(intValue2);
               class_243 vec3d2 = (class_243)list.get(intValue2 + 1);
               float floatValue2 = (float)intValue2 / intValue;
               float floatValue3 = booleanValue ? floatValue2 * floatValue2 : class_3532.method_15363(1.0F - floatValue2 * 0.55F, 0.25F, 1.0F);
               if (selected.equals("Glow Line")) {
                  Render3D.updateState9(
                     vec3d.field_1352,
                     vec3d.field_1351,
                     vec3d.field_1350,
                     vec3d2.field_1352,
                     vec3d2.field_1351,
                     vec3d2.field_1350,
                     floatValue + Render3D.computeFloat(3.4F),
                     Render3D.computeInt2(rgb, (int)(26.0F * floatValue3)),
                     value
                  );
                  Render3D.updateState9(
                     vec3d.field_1352,
                     vec3d.field_1351,
                     vec3d.field_1350,
                     vec3d2.field_1352,
                     vec3d2.field_1351,
                     vec3d2.field_1350,
                     floatValue + Render3D.computeFloat(1.4F),
                     Render3D.computeInt2(rgb, (int)(52.0F * floatValue3)),
                     value
                  );
               }

               Render3D.updateState9(
                  vec3d.field_1352,
                  vec3d.field_1351,
                  vec3d.field_1350,
                  vec3d2.field_1352,
                  vec3d2.field_1351,
                  vec3d2.field_1350,
                  floatValue,
                  Render3D.computeInt2(rgb, (int)(color.getAlpha() * floatValue3)),
                  value
               );
            }
         } else {
            int intValue3 = Math.max(1, this.dotSpacingSetting.intValue());

            for (int intValue4 = 0; intValue4 <= intValue; intValue4 += intValue3) {
               class_243 vec3d3 = (class_243)list.get(intValue4);
               float floatValue4 = (float)intValue4 / intValue;
               float floatValue5 = booleanValue ? floatValue4 * floatValue4 : class_3532.method_15363(1.0F - floatValue4 * 0.55F, 0.25F, 1.0F);
               double doubleValue = (0.018 + this.lineWidthSetting.getValue() * 0.012) * (0.55 + 0.45 * floatValue4);
               Render3D.updateState8(
                  vec3d3.field_1352,
                  vec3d3.field_1351,
                  vec3d3.field_1350,
                  doubleValue * 2.2,
                  Render3D.computeInt2(rgb, (int)(60.0F * floatValue5)),
                  Render3D.computeInt2(rgb, 0),
                  value
               );
               Render3D.updateState8(
                  vec3d3.field_1352,
                  vec3d3.field_1351,
                  vec3d3.field_1350,
                  doubleValue,
                  Render3D.computeInt2(rgb, (int)(235.0F * floatValue5)),
                  Render3D.computeInt2(rgb, (int)(150.0F * floatValue5)),
                  value
               );
            }
         }

         if (this.showLandingPointSetting.getValue() && !booleanValue) {
            this.updateStateForVec3d((class_243)list.get(intValue), color, hitResult, themeSnapshot, value);
         }
      }
   }

   @EventHandler
   private void onRender3D(Render3DEvent render3DEvent) {
      if (!this.isWorldUnavailable() && mc.field_1724 != null && mc.field_1687 != null && !GlCapabilities.checkCondition5()) {
         if (this.trackThrownSetting.getValue()) {
            this.updateState();
         } else {
            this.trajectoryTrailByEntity.clear();
         }

         ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
         class_1799 mainHandStack = mc.field_1724.method_6047();
         if (this.testItemStack(mainHandStack) && this.testItemStack2(mainHandStack)) {
            TrajectoryPoints trajectoryPoints = this.computeTrajectoryPointsForItemStack(mainHandStack);
            if (!trajectoryPoints.points.isEmpty()) {
               this.updateStateForList(
                  trajectoryPoints.points, this.computeColorForThemeSnapshot(themeSnapshot, 0), false, trajectoryPoints.hitResult, themeSnapshot
               );
            }
         }

         if (this.trackThrownSetting.getValue()) {
            int intValue = 0;

            for (TrajectoryTrail trajectoryTrail : this.trajectoryTrailByEntity.values()) {
               if (!trajectoryTrail.points.isEmpty()) {
                  this.updateStateForList(trajectoryTrail.points, this.computeColorForThemeSnapshot(themeSnapshot, intValue), true, null, themeSnapshot);
                  intValue++;
               }
            }
         }
      }
   }

   private float computeFloatForItem2(class_1792 item) {
      if (item instanceof class_1753 || item instanceof class_1764) {
         return 0.05F;
      } else if (item instanceof class_1835) {
         return 0.05F;
      } else {
         return item instanceof class_1787 ? 0.04F : 0.03F;
      }
   }

   public TrajectoriesModule() {
      super("Trajectories", "Shows projectile trajectory path", -1, ModuleCategory.RENDER);
      this.colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Gradient", "Custom");
      this.customColorSetting = new ColorSetting("Custom Color", new Color(255, 255, 255, 210));
      this.showLandingPointSetting = new BooleanSetting("Show Landing Point", true);
      this.landingReticleSetting = new BooleanSetting("Landing Reticle", true);
      this.trackThrownSetting = new BooleanSetting("Track Thrown", true);
      this.trackDurationSSetting = new DoubleSetting("Track Duration (s)", 1.0, 10.0, 3.0, 0.5);
      this.lineWidthSetting = new DoubleSetting("Line Width", 1.0, 5.0, 1.8, 0.2);
      this.pointSizeSetting = new DoubleSetting("Point Size", 2.0, 10.0, 5.0, 0.5);
      this.dotSpacingSetting = new DoubleSetting("Dot Spacing", 1.0, 6.0, 2.0, 1.0);
      this.maxPointsSetting = new DoubleSetting("Max Points", 50.0, 500.0, 200.0, 10.0);
      this.throughWallsSetting = new BooleanSetting("Through Walls", true);
      this.trajectoryTrailByEntity = new HashMap<>();
      this.addSettings(
         this.pathStyleSetting,
         this.colorModeSetting,
         this.customColorSetting,
         this.showLandingPointSetting,
         this.landingReticleSetting,
         this.trackThrownSetting,
         this.trackDurationSSetting,
         this.lineWidthSetting,
         this.pointSizeSetting,
         this.dotSpacingSetting,
         this.maxPointsSetting,
         this.throughWallsSetting
      );
      this.customColorSetting.setVisibility(() -> this.equals());
   }

   private Boolean equals() {
      return this.colorModeSetting.equals("Custom");
   }

   private boolean testEntry(Entry entry) {
      return ((TrajectoryTrail)entry.getValue()).isOlderThan(this.trackDurationSSetting.getValue())
         || !((class_1297)entry.getKey()).method_5805()
         || ((class_1297)entry.getKey()).method_31481();
   }

   private Color computeColorForThemeSnapshot(ThemeSnapshot themeSnapshot, int intValue) {
      String selected = this.colorModeSetting.getSelected();
      switch (selected.hashCode()) {
         case 154295120:
            if (selected.equals("Gradient")) {
               return computeColorForColor(
                  ThemeSnapshot.computeColorForColor(themeSnapshot.getGradientStart()),
                  ThemeSnapshot.computeColorForColor(themeSnapshot.getGradientEnd2()),
                  (float)(intValue % 5 / 4.0)
               );
            }
            break;
         case 2029746065:
            if (selected.equals("Custom")) {
               return this.customColorSetting.getValue();
            }
      }

      return ThemeSnapshot.computeColorForColor(themeSnapshot.getAccent2());
   }

   private boolean testEntity2(class_1297 entity) {
      return entity instanceof class_1667
         || entity instanceof class_1679
         || entity instanceof class_1685
         || entity instanceof class_1680
         || entity instanceof class_1681
         || entity instanceof class_1684
         || entity instanceof class_1683
         || entity instanceof class_1686
         || entity instanceof class_1536;
   }

   private class_239 computeHitResultForVec3d(class_243 vec3d, class_243 vec3d2) {
      class_3965 blockHitResult = mc.field_1687.method_17742(new class_3959(vec3d, vec3d2, class_3960.field_17558, class_242.field_1348, mc.field_1724));
      class_238 box = new class_238(vec3d, vec3d2).method_1014(1.0);
      class_3966 entityCollision = class_1675.method_37226(mc.field_1687, mc.field_1724, vec3d, vec3d2, box, entity -> testEntity(entity), 1.0F);
      return (class_239)(entityCollision != null ? entityCollision : blockHitResult);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.trajectoryTrailByEntity.clear();
   }
}
