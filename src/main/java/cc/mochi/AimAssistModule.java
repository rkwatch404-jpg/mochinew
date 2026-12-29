package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1835;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_9362;
import net.minecraft.class_9779;

public class AimAssistModule extends Module {
   private final ChoiceSetting stopModeSetting;
   private double doubleState;
   private double doubleState2;
   private final BooleanSetting targetModeSetting;
   private final DoubleSetting predictionTimeMsSetting;
   private final DoubleSetting randomnessSetting;
   private final BooleanSetting onlyWeaponSetting;
   private final BooleanSetting visibleOnlySetting;
   private long longState;
   private final DoubleSetting hitboxPaddingSetting;
   private final CombatTargetTracker combatTargetTracker;
   private final BooleanSetting playersOnlySetting;
   private final DoubleSetting switchDelayMsSetting;
   private double doubleState3;
   private long timestampMillis;
   private long deadlineMillis;
   private final HumanizedDelay humanizedDelay;
   private class_1297 entity;
   private final DoubleSetting fOVSetting;
   private double doubleState4;
   private class_1297 entity2;
   private final DoubleSetting distanceSetting;
   private final DoubleSetting strengthSetting = new DoubleSetting("Strength", 0.0, 40.0, 5.0, 1.0);
   private final BooleanSetting booleanSetting;
   private double doubleState5;
   private final DoubleSetting smoothingSetting = new DoubleSetting("Smoothing", 0.0, 100.0, 60.0, 1.0);
   private final HumanizedRandom humanizedRandom;
   private long timestampMillis2;
   private double doubleState6;
   private final BooleanSetting predictionSetting;
   private final BooleanSetting silentAimSetting;
   private final ChoiceSetting aimPointSetting;
   private final BooleanSetting verticalRotationSetting;

   private void updateState() {
      if (getBooleanSetting(this).isOn()) {
         ThreadLocalRandom.current().nextInt(9);
         CombatTargetTracker combatTargetTracker2 = getCombatTargetTracker(this);
         class_1309 entity23 = combatTargetTracker2.computeLivingEntityForLivingEntity3(null, true);
         if (entity23 != null && this.testEntity2(entity23, true)) {
            this.updateStateForEntity2(entity23);
            return;
         }
      } else if (this.combatTargetTracker.checkCondition2()) {
         getCombatTargetTracker(this).updateState();
      }

      Object entity22 = null;
      double value = getFOVSetting(this).getValue();
      if (this.entity2 != null && this.testEntity2(this.entity2, false)) {
         entity22 = this.entity2;
         value = this.computeDoubleForEntity(getEntity2(this));
      }

      if (System.currentTimeMillis() - getLongState(this) > getSwitchDelayMsSetting(this).getValue()) {
         for (class_1297 entity3 : MinecraftClientAccess20.getWorld(mc).method_18112()) {
            double doubleValue;
            if (entity3 != getEntity2(this) && this.testEntity2(entity3, false) && (doubleValue = this.computeDoubleForEntity(entity3)) < value) {
               entity22 = entity3;
               value = doubleValue;
            }
         }
      }

      if (getBooleanSetting(this).isOn() && entity22 instanceof class_1309 var13) {
         class_1309 livingEntity2 = this.combatTargetTracker.computeLivingEntityForLivingEntity3(var13, true);
         if (livingEntity2 != null) {
            entity22 = livingEntity2;
         }
      }

      this.updateStateForEntity2((class_1297)entity22);
   }

   public static HumanizedRandom getHumanizedRandom(AimAssistModule aimAssistModule) {
      return aimAssistModule.humanizedRandom;
   }

   private class_243 computeVec3d() {
      return this.computeVec3dForEntity(getEntity2(this));
   }

   private boolean checkCondition() {
      if (mc.field_1724 == null) {
         return false;
      } else {
         class_1799 mainHandStack = mc.field_1724.method_6047();
         if (!mainHandStack.method_31573(MinecraftClientAccess20.getSWORDS())
            && !mainHandStack.method_31573(class_3489.field_42612)
            && !(mainHandStack.method_7909() instanceof class_9362)
            && !(mainHandStack.method_7909() instanceof class_1835)) {
            ThreadLocalRandom.current().nextInt(7);
            return false;
         } else {
            return true;
         }
      }
   }

   public static CombatTargetTracker getCombatTargetTracker(AimAssistModule aimAssistModule) {
      return aimAssistModule.combatTargetTracker;
   }

   public static long getTimestampMillis2(AimAssistModule aimAssistModule) {
      return aimAssistModule.timestampMillis2;
   }

   private void updateStateForEntity(class_1297 entity3) {
      long timestampMillis22 = System.currentTimeMillis();
      if (this.entity != entity3) {
         this.entity = entity3;
         this.updateStateForEntity3(entity3);
         this.doubleState6 = this.doubleState3;
         this.doubleState = this.doubleState5;
         this.doubleState2 = this.doubleState4;
         this.timestampMillis2 = timestampMillis22;
         HumanizedRandom humanizedRandom2 = this.humanizedRandom;
         setDeadlineMillis(this, timestampMillis22 + humanizedRandom2.computeLong(3000L, 2000L, 4000L));
      } else {
         if (timestampMillis22 >= getDeadlineMillis(this)) {
            this.updateStateForEntity3(entity3);
            HumanizedRandom humanizedRandom3 = getHumanizedRandom(this);
            this.deadlineMillis = timestampMillis22 + humanizedRandom3.computeLong(3000L, 2000L, 4000L);
         }

         ThreadLocalRandom.current().nextInt(8);
         double doubleValue = Math.max(0L, timestampMillis22 - getTimestampMillis2(this));
         double doubleValue2 = -doubleValue;
         double doubleValue3 = 1.0 - Math.exp(doubleValue2 / 3000.0);
         setDoubleState6(this, this.doubleState6 + (getDoubleState3(this) - getDoubleState6(this)) * doubleValue3);
         this.doubleState = getDoubleState(this) + (this.doubleState5 - this.doubleState) * doubleValue3;
         setDoubleState2(this, getDoubleState2(this) + (this.doubleState4 - getDoubleState2(this)) * doubleValue3);
         setTimestampMillis2(this, timestampMillis22);
      }
   }

   public static DoubleSetting getFOVSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.fOVSetting;
   }

   public static class_1297 getEntity2(AimAssistModule aimAssistModule) {
      return aimAssistModule.entity2;
   }

   public static void setDoubleState2(AimAssistModule aimAssistModule, double doubleState22) {
      aimAssistModule.doubleState2 = doubleState22;
   }

   public static BooleanSetting getBooleanSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.booleanSetting;
   }

   public static void setDeadlineMillis(AimAssistModule aimAssistModule, long deadlineMillis2) {
      aimAssistModule.deadlineMillis = deadlineMillis2;
   }

   private boolean testEntity(class_1297 entity3) {
      if (MinecraftClientAccess20.getPlayer(mc) == null) {
         return false;
      }

      class_243 eyePos = mc.field_1724.method_33571();
      class_243 rotationVec = MinecraftClientAccess20.getPlayer(mc).method_5828(1.0F);
      double value = this.distanceSetting.getValue();
      class_243 vec3d = eyePos.method_1019(rotationVec.method_1021(value));
      class_238 box = entity3.method_5829().method_1014(this.hitboxPaddingSetting.getValue());
      return box.method_992(eyePos, vec3d).isPresent();
   }

   private boolean testEntity2(class_1297 entity3, boolean booleanValue) {
      if (entity3 instanceof class_1309) {
         if (entity3 != mc.field_1724 && entity3.method_5805()) {
            if (entity3 instanceof class_1657 var3 && FriendManager.testPlayerEntity(var3)) {
               return false;
            }

            if (MinecraftClientAccess20.getPlayer(mc).method_5739(entity3) > this.distanceSetting.getValue()) {
               return false;
            }

            if (this.playersOnlySetting.isOn()) {
               if (!(entity3 instanceof class_1657)) {
                  ThreadLocalRandom.current().nextInt(10);
                  return false;
               }
            } else {
               ThreadLocalRandom.current().nextInt(13);
            }

            if (this.visibleOnlySetting.isOn()) {
               ThreadLocalRandom.current().nextInt(10);
               if (!MinecraftClientAccess20.getPlayer(mc).method_6057(entity3)) {
                  return false;
               }
            }

            if (getTargetModeSetting(this).isOn() && !this.testEntity4(entity3)) {
               return false;
            }

            if (booleanValue) {
               return true;
            }

            return this.computeDoubleForEntity(entity3) <= this.fOVSetting.getValue();
         }
      } else {
         ThreadLocalRandom.current().nextInt(4);
      }

      return false;
   }

   public static HumanizedDelay getHumanizedDelay(AimAssistModule aimAssistModule) {
      return aimAssistModule.humanizedDelay;
   }

   public static void setLongState(AimAssistModule aimAssistModule, long longState2) {
      aimAssistModule.longState = longState2;
   }

   public static void setDoubleState6(AimAssistModule aimAssistModule, double doubleState62) {
      aimAssistModule.doubleState6 = doubleState62;
   }

   public static BooleanSetting getTargetModeSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.targetModeSetting;
   }

   @Override
   public void onDisable() {
      RotationManager.updateState(this);
      setEntity2(this, null);
      setEntity(this, null);
      this.timestampMillis = 0L;
      getCombatTargetTracker(this).updateState();
   }

   public static void setEntity(AimAssistModule aimAssistModule, class_1297 entity3) {
      aimAssistModule.entity = entity3;
   }

   public static double getDoubleState6(AimAssistModule aimAssistModule) {
      return aimAssistModule.doubleState6;
   }

   public static void setTimestampMillis2(AimAssistModule aimAssistModule, long timestampMillis22) {
      aimAssistModule.timestampMillis2 = timestampMillis22;
   }

   private boolean testEntity3(class_1297 entity3) {
      byte byteValue = 19;
      ThreadLocalRandom.current().nextInt(11);
      if (MinecraftClientAccess20.getCrosshairTarget(mc) instanceof class_3966 crosshairTarget22) {
         boolean var6;
         if (crosshairTarget22.method_17782() == entity3) {
            var6 = 20;
            ThreadLocalRandom.current().nextInt(15);
            var6 = 1;
         } else {
            var6 = 0;
         }

         return (boolean)var6;
      } else {
         return false;
      }
   }

   private void updateStateForEntity2(class_1297 entity22) {
      if (entity22 == getEntity2(this)) {
         ThreadLocalRandom.current().nextInt(10);
         ThreadLocalRandom.current().nextInt(15);
      } else {
         ThreadLocalRandom.current().nextInt(4);
         setLongState(this, System.currentTimeMillis());
         this.entity2 = entity22;
         RotationManager.updateState10(this);
         this.entity = null;
      }
   }

   public static double getDoubleState3(AimAssistModule aimAssistModule) {
      return aimAssistModule.doubleState3;
   }

   private double computeDoubleForEntity(class_1297 entity3) {
      class_243 eyePos = MinecraftClientAccess20.getPlayer(mc).method_33571();
      class_243 center = entity3.method_5829().method_1005();
      double doubleValue = MinecraftClientAccess20.getX(center) - eyePos.field_1352;
      double doubleValue2 = center.field_1350 - MinecraftClientAccess20.getZ(eyePos);
      float floatValue = (float)Math.toDegrees(Math.atan2(doubleValue2, doubleValue)) - 90.0F;
      return Math.abs(class_3532.method_15393(mc.field_1724.method_36454() - floatValue));
   }

   public static DoubleSetting getPredictionTimeMsSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.predictionTimeMsSetting;
   }

   private Boolean computeBoolean() {
      byte byteValue;
      label19: {
         if (!this.stopModeSetting.equals("Exact Center")) {
            if (!this.stopModeSetting.equals("Off")) {
               byteValue = 0;
               ThreadLocalRandom.current().nextInt(15);
               break label19;
            }

            byteValue = 18;
            ThreadLocalRandom.current().nextInt(14);
         }

         byteValue = 1;
      }

      ThreadLocalRandom.current().nextInt(12);
      return byteValue != 0;
   }

   public static long getLongState(AimAssistModule aimAssistModule) {
      return aimAssistModule.longState;
   }

   public AimAssistModule() {
      super("Aim Assist", "Glides your crosshair toward your target.", ModuleCategory.COMBAT);
      this.randomnessSetting = new DoubleSetting("Randomness", 1.0, 100.0, 35.0, 1.0);
      this.predictionSetting = new BooleanSetting("Prediction", true);
      this.predictionTimeMsSetting = new DoubleSetting("Prediction Time (ms)", 0.0, 300.0, 120.0, 5.0);
      String[] stringArray = new String[]{"Hitbox Edge", "Off", "Exact Center"};
      this.stopModeSetting = new ChoiceSetting("Stop Mode", "Hitbox Edge", stringArray);
      this.aimPointSetting = new ChoiceSetting("Aim Point", "Center", "Head", "Center", "Legs");
      this.hitboxPaddingSetting = new DoubleSetting("Hitbox Padding", -0.5, 0.0, 0.0, 0.01);
      this.distanceSetting = new DoubleSetting("Distance", 3.0, 8.0, 4.5, 0.1);
      this.fOVSetting = new DoubleSetting("FOV", 10.0, 180.0, 90.0, 1.0);
      this.verticalRotationSetting = new BooleanSetting("Vertical rotation", false);
      this.silentAimSetting = new BooleanSetting("Silent aim", false);
      this.visibleOnlySetting = new BooleanSetting("Visible Only", true);
      this.switchDelayMsSetting = new DoubleSetting("Switch Delay (ms)", 0.0, 1000.0, 200.0, 1.0);
      this.playersOnlySetting = new BooleanSetting("Players Only", true);
      this.onlyWeaponSetting = new BooleanSetting("Only Weapon", true);
      this.targetModeSetting = new BooleanSetting("Target Mode", false);
      this.booleanSetting = CombatTargetTracker.createBooleanSetting();
      this.combatTargetTracker = new CombatTargetTracker();
      this.entity2 = null;
      this.longState = 0L;
      this.timestampMillis = 0L;
      this.humanizedRandom = new HumanizedRandom();
      this.humanizedDelay = new HumanizedDelay(100);
      this.addSetting(this.strengthSetting);
      this.addSetting(this.smoothingSetting);
      this.addSetting(this.randomnessSetting);
      this.addSetting(this.predictionSetting);
      this.predictionTimeMsSetting.setVisibility(() -> this.predictionSetting.isOn());
      this.addSetting(this.predictionTimeMsSetting);
      this.addSetting(this.stopModeSetting);
      this.aimPointSetting.setVisibility(() -> this.computeBoolean());
      this.addSetting(this.aimPointSetting);
      this.addSetting(this.hitboxPaddingSetting);
      this.addSetting(this.distanceSetting);
      this.addSetting(this.fOVSetting);
      this.addSetting(this.verticalRotationSetting);
      this.addSetting(this.silentAimSetting);
      this.addSetting(this.visibleOnlySetting);
      this.addSetting(this.switchDelayMsSetting);
      this.addSetting(this.playersOnlySetting);
      this.addSetting(this.onlyWeaponSetting);
      this.addSetting(this.targetModeSetting);
      this.addSetting(this.booleanSetting);
   }

   public static void setEntity2(AimAssistModule aimAssistModule, class_1297 entity22) {
      aimAssistModule.entity2 = entity22;
   }

   public static BooleanSetting getVerticalRotationSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.verticalRotationSetting;
   }

   public static long getDeadlineMillis(AimAssistModule aimAssistModule) {
      return aimAssistModule.deadlineMillis;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (this.isEnabled()) {
         if (MinecraftClientAccess20.getWorld(mc) != null
            && mc.field_1724 != null
            && MinecraftClientAccess20.getCurrentScreen(mc) == null
            && (!this.onlyWeaponSetting.isOn() || this.checkCondition())) {
            this.updateState();
            if (getEntity2(this) != null) {
               String selected = this.stopModeSetting.getSelected();
               byte byteValue;
               if (selected.equals("Exact Center") && this.testEntity3(this.entity2) || selected.equals("Hitbox Edge") && this.testEntity(getEntity2(this))) {
                  byteValue = 1;
               } else {
                  byteValue = 0;
               }

               byte byteValue2 = byteValue;
               if (byteValue2 != 0) {
                  this.timestampMillis = System.currentTimeMillis();
                  RotationManager.updateState9(this);
                  return;
               }

               if (!selected.equals("Off")) {
                  long longValue = System.currentTimeMillis() - this.timestampMillis;
                  if (longValue < 150L) {
                     RotationManager.updateState9(this);
                     return;
                  }
               }

               Supplier supplier = () -> this.computeVec3d();
               RotationManager.updateStateForActionPriority(
                  this, ActionPriority.LOW, supplier, this.computeRotationProfile(!getVerticalRotationSetting(this).isOn())
               );
            } else {
               RotationManager.updateState9(this);
            }

            return;
         }

         RotationManager.updateState9(this);
      }
   }

   public static DoubleSetting getStrengthSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.strengthSetting;
   }

   private RotationProfile computeRotationProfile(boolean booleanState3) {
      RotationProfile rotationProfile = RotationProfile.createRotationProfile();
      double value = getStrengthSetting(this).getValue();
      rotationProfile = rotationProfile.withMaxRotationSpeed(value * 40.0);
      double value2 = this.smoothingSetting.getValue();
      rotationProfile = rotationProfile.computeRotationProfile10(0.1 + (1.0 - value2 / 100.0) * 0.9)
         .computeRotationProfile4(MathUtils.computeDouble6((int)Math.round(this.randomnessSetting.getValue())));
      rotationProfile = rotationProfile.computeRotationProfile3(0.0);
      value = 45.0;
      return rotationProfile.computeRotationProfile9(MathUtils.computeLong3(45.0, 140.0))
         .withSilentAim(this.silentAimSetting.isOn())
         .computeRotationProfile2(booleanState3);
   }

   public static double getDoubleState2(AimAssistModule aimAssistModule) {
      return aimAssistModule.doubleState2;
   }

   public static DoubleSetting getRandomnessSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.randomnessSetting;
   }

   private void updateStateForEntity3(class_1297 entity3) {
      class_238 boundingBox = entity3.method_5829();
      double doubleValue = Math.max(boundingBox.method_17939(), boundingBox.method_17941());
      double lengthY = boundingBox.method_17940();
      double doubleValue2 = MathUtils.computeDouble6((int)Math.round(getRandomnessSetting(this).getValue()));
      long longValue = System.currentTimeMillis();
      this.doubleState3 = getHumanizedDelay(this).computeDouble(longValue) * doubleValue * 0.1 * doubleValue2;
      HumanizedDelay humanizedDelay2 = getHumanizedDelay(this);
      double doubleValue3 = humanizedDelay2.computeDouble(longValue + 1301L) * lengthY;
      this.doubleState5 = doubleValue3 * 0.15 * doubleValue2;
      this.doubleState4 = this.humanizedDelay.computeDouble(longValue + 2711L) * doubleValue * 0.1 * doubleValue2;
   }

   private double computeDoubleForVec3d(class_243 vec3d) {
      float[] floatArray = RotationManager.computeFloatArrayForVec3d(vec3d, RotationManager.computeFloat2());
      double doubleValue = Math.abs(RotationMath.wrapDegrees(RotationManager.computeFloat2(), floatArray[0]));
      return doubleValue / Math.max(1.0, this.strengthSetting.getValue() * 40.0);
   }

   public static double getDoubleState(AimAssistModule aimAssistModule) {
      return aimAssistModule.doubleState;
   }

   public static DoubleSetting getSwitchDelayMsSetting(AimAssistModule aimAssistModule) {
      return aimAssistModule.switchDelayMsSetting;
   }

   private class_243 computeVec3dForEntity(class_1297 entity3) {
      this.updateStateForEntity(entity3);
      double doubleValue;
      if (this.stopModeSetting.equals("Hitbox Edge")) {
         doubleValue = entity3.method_17682() * 0.5;
      } else {
         label18: {
            String selected = this.aimPointSetting.getSelected();
            switch (selected.hashCode()) {
               case 2245120:
                  if (selected.equals("Head")) {
                     doubleValue = entity3.method_17682() * 0.9;
                     break label18;
                  }
                  break;
               case 2364485:
                  if (selected.equals("Legs")) {
                     double height = entity3.method_17682();
                     doubleValue = height * 0.1;
                     break label18;
                  }
            }

            doubleValue = entity3.method_17682() * 0.5;
         }
      }

      doubleValue += this.doubleState;
      class_9779 renderTickCounter = mc.method_61966();
      double doubleValue2 = class_3532.method_16436(
         renderTickCounter.method_60637(false), MinecraftClientAccess20.getLastRenderX(entity3), entity3.method_23317()
      );
      double doubleValue3 = class_3532.method_16436(mc.method_61966().method_60637(false), entity3.field_5971, entity3.method_23318());
      double doubleValue4 = class_3532.method_16436(mc.method_61966().method_60637(false), entity3.field_5989, entity3.method_23321());
      class_243 vec3d = new class_243(doubleValue2 + getDoubleState6(this), doubleValue3 + doubleValue, doubleValue4 + this.doubleState2);
      return this.computeVec3dForEntity2(entity3, vec3d);
   }

   private boolean testEntity4(class_1297 entity3) {
      if (MinecraftClientAccess20.getCrosshairTarget(mc) instanceof class_3966 var3) {
         byte byteValue;
         if (var3.method_17782() == entity3) {
            byteValue = 17;
            ThreadLocalRandom.current().nextInt(15);
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         return byteValue != 0;
      } else {
         return false;
      }
   }

   private class_243 computeVec3dForEntity2(class_1297 entity3, class_243 vec3d) {
      if (this.predictionSetting.isOn()) {
         if (entity3 instanceof class_1309 entity32) {
            double value = getPredictionTimeMsSetting(this).getValue();
            double doubleValue = value / 1000.0;
            if (doubleValue <= 0.0) {
               return vec3d;
            }

            class_243 vec3d2 = EntityMotionTracker.computeVec3dForLivingEntity2(entity32, Math.min(doubleValue, this.computeDoubleForVec3d(vec3d)));
            double x2 = MinecraftClientAccess20.getX(vec3d2);
            double y = vec3d2.field_1351;
            return vec3d.method_1031(x2, y * 0.5, vec3d2.field_1350);
         }

         ThreadLocalRandom.current().nextInt(17);
      }

      return vec3d;
   }
}
