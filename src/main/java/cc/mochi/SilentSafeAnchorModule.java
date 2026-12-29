package cc.mochi262;

import cc.mochi262.event.impl.player.MovementSendEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class SilentSafeAnchorModule extends AnchorModule {
   private AnchorPlacementCandidate anchorPlacementCandidate;
   private final DoubleSetting cooldownMsSetting;
   private float floatState;
   private final DoubleSetting rotationSpeedSetting = new DoubleSetting("Rotation Speed", 180.0, 3600.0, 1800.0, 30.0);
   private class_243 vec3d2;
   private long longState;
   private AnchorActionState anchorActionState;
   private final BooleanSetting silentSwapSetting;
   private final BooleanSetting glowstoneShieldSetting = new BooleanSetting("Glowstone Shield", true);
   private final DoubleSetting shieldDelayMsSetting = new DoubleSetting("Shield Delay (ms)", 0.0, 500.0, 0.0, 1.0);
   private float floatState2;
   private long longState2;
   private boolean booleanState2;
   private boolean booleanState3;
   private final DoubleSetting shieldTimeoutMsSetting = new DoubleSetting("Shield Timeout (ms)", 50.0, 1000.0, 300.0, 10.0);
   private long deadlineMillis;

   private AnchorPlacementCandidate computeAnchorPlacementCandidateForBlockPos(class_2338 blockPos3, class_243 vec3d3, double doubleValue) {
      if (!this.testBlockPos3(blockPos3)) {
         return null;
      }

      class_2680 blockState = CombatPlayerAccess.getWorld(mc).method_8320(blockPos3);
      if (blockState.method_27852(CombatPlayerAccess.getGLOWSTONE())) {
         class_243 vec3d4 = this.computeVec3dForBlockPos2(blockPos3);
         return new AnchorPlacementCandidate(blockPos3, null, vec3d4, true, doubleValue - 0.5);
      }

      BlockFaceCandidate blockFaceCandidate = this.computeBlockFaceCandidateForBlockPos(blockPos3, vec3d3);
      if (blockFaceCandidate == null) {
         return null;
      }

      class_3965 blockHitResult = this.computeBlockHitResultForBlockPos(blockFaceCandidate.getBlock2(), blockFaceCandidate.getSide2());
      class_243 point2 = blockFaceCandidate.getPoint2();
      return new AnchorPlacementCandidate(blockPos3, blockHitResult, point2, false, doubleValue + blockFaceCandidate.getScore());
   }

   private void updateStateForRunnable(int intState22, Runnable runnable) {
      if (InventoryUtils.computeInt() == intState22) {
         ThreadLocalRandom.current().nextInt(17);
         runnable.run();
      } else if (CombatTickBudget.checkCondition2()) {
         this.updateState13(intState22);
         long currentTick22 = ActionSchedulers.getCurrentTick22();
         class_746 player = CombatPlayerAccess.getPlayer(mc);
         setLongState(this, currentTick22);
         ActionSchedulers.schedule2(this, () -> this.updateStateForClientPlayerEntity(player, currentTick22, intState22, runnable), () -> this.setLongState32());
      }
   }

   public static BooleanSetting getSilentSwapSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.silentSwapSetting;
   }

   public static DoubleSetting getRotationSpeedSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.rotationSpeedSetting;
   }

   public static void setLongState(SilentSafeAnchorModule silentSafeAnchorModule, long longState3) {
      silentSafeAnchorModule.longState = longState3;
   }

   private boolean testVec3d(class_243 vec3d3, class_243 vec3d4, class_2338 blockPos3) {
      double[] doubleArray = new double[]{CombatPlayerAccess.getX(vec3d3), vec3d3.field_1351, CombatPlayerAccess.getZ(vec3d3)};
      double[] doubleArray2 = doubleArray;
      doubleArray = new double[]{
         vec3d4.field_1352 - vec3d3.field_1352, vec3d4.field_1351 - CombatPlayerAccess.getY(vec3d3), CombatPlayerAccess.getZ(vec3d4) - vec3d3.field_1350
      };
      double[] doubleArray3 = doubleArray;
      doubleArray = new double[]{blockPos3.method_10263(), blockPos3.method_10264(), blockPos3.method_10260()};
      double[] doubleArray4 = doubleArray;
      doubleArray = new double[3];
      double x = blockPos3.method_10263();
      doubleArray[0] = x + 1.0;
      doubleArray[1] = blockPos3.method_10264() + 1.0;
      double z = blockPos3.method_10260();
      doubleArray[2] = z + 1.0;
      double[] doubleArray5 = doubleArray;
      double doubleValue = 0.0;
      double doubleValue2 = 1.0;
      int intValue = 0;

      do {
         double doubleValue3 = Math.abs(doubleArray3[intValue]);
         if (doubleValue3 < 1.0E-7) {
            if (doubleArray2[intValue] < doubleArray4[intValue] - 1.0E-6 || doubleArray2[intValue] > doubleArray5[intValue] + 1.0E-6) {
               return false;
            }
         } else {
            ThreadLocalRandom.current().nextInt(14);
            double doubleValue5 = (doubleArray4[intValue] - doubleArray2[intValue]) / doubleArray3[intValue];
            double doubleValue6 = (doubleArray5[intValue] - doubleArray2[intValue]) / doubleArray3[intValue];
            if (doubleValue5 > doubleValue6) {
               double doubleValue4 = doubleValue5;
               doubleValue5 = doubleValue6;
               doubleValue6 = doubleValue4;
            }

            doubleValue = Math.max(doubleValue, doubleValue5);
            doubleValue2 = Math.min(doubleValue2, doubleValue6);
            if (doubleValue > doubleValue2 + 1.0E-6) {
               return false;
            }
         }
      } while (++intValue < 3);

      if (doubleValue2 >= -1.0E-6) {
         ThreadLocalRandom.current().nextInt(13);
         if (doubleValue <= 1.000001) {
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(15);
      }

      return false;
   }

   public static class_243 getVec3d22(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.vec3d2;
   }

   private boolean checkCondition7(long longValue) {
      byte byteValue;
      if (System.currentTimeMillis() - Math.max(this.longState2, getDeadlineMillis(this)) > longValue) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(5);
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   @Override
   protected boolean checkCondition3() {
      return false;
   }

   public static BooleanSetting getGlowstoneShieldSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.glowstoneShieldSetting;
   }

   private AnchorPlacementCandidate computeAnchorPlacementCandidate() {
      if (this.blockPos2 != null && CombatPlayerAccess.getPlayer(mc) != null) {
         if (mc.field_1687 != null) {
            class_243 eyePos = mc.field_1724.method_33571();
            class_243 vec3d3 = this.computeVec3dForBlockPos2(this.blockPos2);
            double doubleValue = CombatPlayerAccess.getX(eyePos) - vec3d3.field_1352;
            double doubleValue2 = CombatPlayerAccess.getY(eyePos) - vec3d3.field_1351;
            double doubleValue3 = eyePos.field_1350 - CombatPlayerAccess.getZ(vec3d3);
            double doubleValue4 = doubleValue * doubleValue + doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3;
            if (doubleValue4 < 1.0E-6) {
               return null;
            }

            ArrayList arrayList = new ArrayList(26);
            int intValue = -1;

            do {
               int intValue2 = -1;

               do {
                  int intValue3 = -1;

                  do {
                     if (intValue != 0 || intValue2 != 0 || intValue3 != 0) {
                        class_2338 blockPos3 = this.blockPos2.method_10069(intValue, intValue2, intValue3);
                        if (this.testBlockPos5(blockPos3) && this.testVec3d(vec3d3, eyePos, blockPos3)) {
                           double doubleValue5 = this.computeDoubleForBlockPos(blockPos3, vec3d3, eyePos, doubleValue4, doubleValue, doubleValue2, doubleValue3);
                           AnchorPlacementCandidate anchorPlacementCandidate2 = this.computeAnchorPlacementCandidateForBlockPos(blockPos3, eyePos, doubleValue5);
                           if (anchorPlacementCandidate2 != null) {
                              arrayList.add(anchorPlacementCandidate2);
                           }
                        }
                     }
                  } while (++intValue3 <= 1);
               } while (++intValue2 <= 1);
            } while (++intValue <= 1);

            return arrayList.stream().min(Comparator.comparingDouble(objectValue -> objectValue.getScore())).orElse(null);
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      return null;
   }

   public static long getDeadlineMillis(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.deadlineMillis;
   }

   public static AnchorActionState getCHARGE() {
      return AnchorActionState.CHARGE;
   }

   private int computeIntForBlockPos(class_2338 blockPos3) {
      class_2680 blockState;
      if (mc.field_1687 == null) {
         blockState = null;
      } else {
         blockState = CombatPlayerAccess.getWorld(mc).method_8320(blockPos3);
      }

      class_2680 blockState2 = blockState;
      if (blockState2 != null) {
         ThreadLocalRandom.current().nextInt(10);
         if (blockState2.method_27852(class_2246.field_23152)) {
            return (Integer)blockState2.method_11654(CombatPlayerAccess.getCHARGES());
         }
      } else {
         ThreadLocalRandom.current().nextInt(5);
      }

      return 0;
   }

   public static void setAnchorActionState(SilentSafeAnchorModule silentSafeAnchorModule, AnchorActionState anchorActionState2) {
      silentSafeAnchorModule.anchorActionState = anchorActionState2;
   }

   private void updateState12() {
      if (this.computeIntForBlockPos(this.blockPos2) <= 0) {
         AnchorActionState charge = AnchorActionState.CHARGE;
         this.updateStateForAnchorActionState(charge, 0.0);
         this.updateState14();
      } else {
         int intState22 = this.computeInt3();
         if (intState22 >= 0) {
            if (!this.checkCondition7(1000L)) {
               ThreadLocalRandom.current().nextInt(12);
               this.updateStateForRunnable3(intState22, () -> this.updateState16());
               return;
            }

            ThreadLocalRandom.current().nextInt(15);
         }

         this.updateState4();
      }
   }

   public static void setLongState2(SilentSafeAnchorModule silentSafeAnchorModule, long longState22) {
      silentSafeAnchorModule.longState2 = longState22;
   }

   @Override
   protected boolean isSilentAimEnabled() {
      return true;
   }

   private void updateStateForAnchorActionState(AnchorActionState anchorActionState2, double doubleValue) {
      long longState22 = System.currentTimeMillis();
      setAnchorActionState(this, anchorActionState2);
      this.deadlineMillis = longState22 + (long)Math.max(0.0, doubleValue);
      setLongState2(this, longState22);
   }

   @Override
   protected void updateStateForBlockPos2(class_2338 blockPos3) {
      AnchorActionState charge;
      if (this.computeIntForBlockPos(blockPos3) <= 0) {
         ThreadLocalRandom.current().nextInt(17);
         charge = AnchorActionState.CHARGE;
         ThreadLocalRandom.current().nextInt(4);
      } else {
         charge = this.computeAnchorActionState();
      }

      this.updateStateForAnchorActionState(charge, this.fillDelayMsSetting.getValue());
      this.anchorPlacementCandidate = null;
      byte byteValue;
      if (getSilentSwapSetting(this).isOn() && mc.field_1724 != null && mc.field_1687 != null) {
         byteValue = 1;
      } else {
         byteValue = 0;
         ThreadLocalRandom.current().nextInt(14);
      }

      this.booleanState2 = byteValue != 0;
      if (getBooleanState2(this)) {
         HotbarSwapCoordinator.updateStateForClientPlayerEntity(this, CombatPlayerAccess.getPlayer(mc), mc.field_1687, InventoryUtils.computeInt());
      }
   }

   public static DoubleSetting getCooldownMsSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.cooldownMsSetting;
   }

   public static AnchorActionState getAnchorActionState(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.anchorActionState;
   }

   public static AnchorActionState getSHIELD() {
      return AnchorActionState.SHIELD;
   }

   private void updateStateForAnchorPlacementCandidate(AnchorPlacementCandidate anchorPlacementCandidate2) {
      BlockHitTarget blockHitTarget = this.computeBlockHitTargetForAnchorPlacementCandidate(
         anchorPlacementCandidate2, CombatPlayerAccess.getPlayer(mc).method_6047()
      );
      if (blockHitTarget != null) {
         this.updateStateForBlockHitResult2(blockHitTarget.getHit2());
         this.updateStateForAnchorActionState(AnchorActionState.EXPLODE, this.explodeDelayMsSetting.getValue());
      }
   }

   private class_243 computeVec3d2() {
      return this.vec3d2 != null ? getVec3d22(this) : mc.field_1724.method_33571();
   }

   private boolean testBlockPos3(class_2338 blockPos3) {
      class_243 eyePos = CombatPlayerAccess.getPlayer(mc).method_33571();
      class_243 vec3d3 = this.computeVec3d();
      double blockInteractionRange = CombatPlayerAccess.getPlayer(mc).method_55754();
      if (!(eyePos.method_1025(vec3d3) > blockInteractionRange * blockInteractionRange) && !this.testVec3d(eyePos, vec3d3, blockPos3)) {
         class_3965 blockHitResult = CombatPlayerAccess.getWorld(mc)
            .method_17742(new class_3959(eyePos, vec3d3, CombatPlayerAccess.getOUTLINE(), class_242.field_1348, mc.field_1724));
         if (blockHitResult.method_17783() == class_240.field_1332
            && blockHitResult.method_17777().equals(blockPos3)
            && this.testBlockState(CombatPlayerAccess.getWorld(mc).method_8320(blockPos3))) {
            blockHitResult = CombatPlayerAccess.getWorld(mc)
               .method_17742(new class_3959(eyePos, vec3d3, CombatPlayerAccess.getCOLLIDER(), CombatPlayerAccess.getNONE(), CombatPlayerAccess.getPlayer(mc)));
         }

         return blockHitResult.method_17783() == class_240.field_1332 && blockHitResult.method_17777().equals(this.blockPos2);
      } else {
         return false;
      }
   }

   private void updateState13(int intState22) {
      InventoryUtils.updateState3(intState22);
      ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)CombatPlayerAccess.getInteractionManager(mc)).mochi$syncSelectedSlot();
      CombatTickBudget.setBooleanState222();
      CombatTickBudget.updateIntState();
      this.intState2 = intState22;
      if (this.booleanState2) {
         ThreadLocalRandom.current().nextInt(17);
         HotbarSwapCoordinator.updateState3(this, intState22);
      }
   }

   private BlockHitTarget computeBlockHitTargetForAnchorPlacementCandidate(AnchorPlacementCandidate anchorPlacementCandidate2, class_1799 itemStack) {
      class_746 player4 = CombatPlayerAccess.getPlayer(mc);
      BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
         CombatPlayerAccess.getWorld(mc), player4, this.computeVec3d2(), player4.method_36454(), player4.method_36455(), itemStack
      );
      return blockHitTarget != null && blockHitTarget.getCell().equals(anchorPlacementCandidate2.getCell2()) ? blockHitTarget : null;
   }

   private void updateStateForRunnable2(Runnable runnable) {
      class_3965 blockHitResult = this.computeBlockHitResult2();
      if (blockHitResult != null) {
         this.updateStateForBlockHitResult2(blockHitResult);
         runnable.run();
      }
   }

   private static boolean testClientPlayerEntity(class_746 clientPlayerEntity, class_1297 entity) {
      return entity != clientPlayerEntity && !entity.method_7325() && entity.method_5863();
   }

   public static AnchorActionState getNONE() {
      return AnchorActionState.NONE;
   }

   public static DoubleSetting getShieldTimeoutMsSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.shieldTimeoutMsSetting;
   }

   @Override
   protected RotationProfile computeRotationProfile() {
      RotationProfile rotationProfile = RotationProfile.createRotationProfile().withMaxRotationSpeed(getRotationSpeedSetting(this).getValue());
      rotationProfile = rotationProfile.computeRotationProfile10(1.0);
      rotationProfile = rotationProfile.withSilentAim(true).computeRotationProfile7(true).computeRotationProfile8(true);
      rotationProfile = rotationProfile.computeRotationProfile4(0.0).computeRotationProfile3(0.0);
      return rotationProfile.computeRotationProfile9(0L);
   }

   @Override
   protected int computeInt2() {
      return class_3532.method_15384(getCooldownMsSetting(this).getValue() / 50.0);
   }

   private void updateState14() {
      if (this.computeIntForBlockPos(this.blockPos2) > 0) {
         ThreadLocalRandom.current().nextInt(16);
         this.updateStateForAnchorActionState(this.computeAnchorActionState(), this.computeDouble2());
         if (getAnchorActionState(this) == AnchorActionState.SHIELD) {
            this.updateState15();
         } else {
            this.updateState12();
         }
      } else {
         int intState22 = this.computeIntForItem(class_1802.field_8801);
         if (intState22 >= 0 && !this.checkCondition7(1000L)) {
            this.updateStateForRunnable3(intState22, () -> this.updateState17());
            return;
         }

         this.updateState4();
      }
   }

   public SilentSafeAnchorModule() {
      super("Silent Safe Anchor", "Charges, shields and explodes your anchors on a silent look", 0.0);
      this.cooldownMsSetting = new DoubleSetting("Cooldown (ms)", 0.0, 1000.0, 0.0, 10.0);
      this.silentSwapSetting = new BooleanSetting("Silent Swap", true);
      this.anchorActionState = AnchorActionState.NONE;
      this.anchorPlacementCandidate = null;
      this.longState = Long.MIN_VALUE;
      Setting[] settingArray = new Setting[]{
         this.rotationSpeedSetting,
         this.glowstoneShieldSetting,
         this.shieldDelayMsSetting,
         this.shieldTimeoutMsSetting,
         this.cooldownMsSetting,
         this.silentSwapSetting
      };
      this.addSettings(settingArray);
      this.shieldDelayMsSetting.setVisibility(() -> this.glowstoneShieldSetting.isOn());
      this.shieldTimeoutMsSetting.setVisibility(() -> this.glowstoneShieldSetting.isOn());
   }

   private double computeDouble2() {
      return getGlowstoneShieldSetting(this).isOn() ? this.shieldDelayMsSetting.getValue() : this.explodeDelayMsSetting.getValue();
   }

   private double computeDoubleForBlockPos(
      class_2338 blockPos3, class_243 vec3d3, class_243 vec3d4, double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4
   ) {
      class_243 vec3d5 = this.computeVec3dForBlockPos2(blockPos3);
      double doubleValue5 = CombatPlayerAccess.getX(vec3d5) - CombatPlayerAccess.getX(vec3d3);
      double doubleValue6 = CombatPlayerAccess.getY(vec3d5) - CombatPlayerAccess.getY(vec3d3);
      double doubleValue7 = CombatPlayerAccess.getZ(vec3d5) - vec3d3.field_1350;
      double doubleValue8 = Math.max(
         0.0, Math.min(1.0, (doubleValue5 * doubleValue2 + doubleValue6 * doubleValue3 + doubleValue7 * doubleValue4) / doubleValue)
      );
      double doubleValue9 = vec3d3.field_1352 + doubleValue2 * doubleValue8;
      double doubleValue10 = vec3d3.field_1351 + doubleValue3 * doubleValue8;
      double doubleValue11 = CombatPlayerAccess.getZ(vec3d3) + doubleValue4 * doubleValue8;
      double doubleValue12 = vec3d5.method_1025(new class_243(doubleValue9, doubleValue10, doubleValue11));
      byte byteValue;
      if (blockPos3.method_10263() == this.blockPos2.method_10263()) {
         byteValue = 0;
      } else {
         byteValue = 1;
      }

      byte byteValue2;
      if (blockPos3.method_10264() == this.blockPos2.method_10264()) {
         ThreadLocalRandom.current().nextInt(13);
         byteValue2 = 0;
      } else {
         byteValue2 = 1;
      }

      byteValue = (byte)(byteValue + byteValue2);
      byte byteValue3;
      if (blockPos3.method_10260() == this.blockPos2.method_10260()) {
         byteValue3 = 0;
      } else {
         ThreadLocalRandom.current().nextInt(15);
         byteValue3 = 1;
      }

      int intValue = byteValue + byteValue3;
      double doubleValue13 = doubleValue12 * 100.0;
      double doubleValue14 = doubleValue13 + (1.0 - doubleValue8) * 6.0;
      double intValue2 = intValue;
      return doubleValue14 - intValue2 * 0.35 + vec3d4.method_1025(vec3d5) * 0.01;
   }

   private boolean testBlockPos4(class_2338 blockPos3, class_2338 blockPos4) {
      int intValue = 0;
      byte byteValue = 0;

      for (class_2350 direction : CombatPlayerAccess.getHORIZONTAL()) {
         class_2338 blockPos5;
         byte byteValue2;
         label36: {
            blockPos5 = blockPos4.method_10093(direction);
            class_2680 blockState = mc.field_1687.method_8320(blockPos5);
            class_2680 blockState2 = CombatPlayerAccess.getWorld(mc).method_8320(blockPos5.method_10084());
            if (blockState.method_45474()) {
               byteValue2 = 11;
               ThreadLocalRandom.current().nextInt(7);
               if (!blockState.method_51176() && blockState2.method_45474() && !blockState2.method_51176()) {
                  byteValue2 = 1;
                  break label36;
               }
            } else {
               byteValue2 = 14;
               ThreadLocalRandom.current().nextInt(12);
            }

            byteValue2 = 0;
         }

         byte byteValue22 = byteValue2;
         if (byteValue22 != 0) {
            intValue++;
            byteValue = (byte)(byteValue | (blockPos5.equals(blockPos3) ? 1 : 0));
         }
      }

      return byteValue != 0 && intValue <= 1;
   }

   public static AnchorActionState getEXPLODE() {
      return AnchorActionState.EXPLODE;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      HotbarSwapCoordinator.updateState(this);
   }

   private boolean testBlockPos5(class_2338 blockPos3) {
      if (!blockPos3.equals(this.blockPos2) && !CombatPlayerAccess.getWorld(mc).method_8320(blockPos3).method_51176()) {
         class_2338 blockPos4 = CombatPlayerAccess.getPlayer(mc).method_24515();
         if (blockPos3.equals(blockPos4) || blockPos3.equals(blockPos4.method_10084())) {
            return false;
         }

         if (this.testBlockPos4(blockPos3, blockPos4)) {
            return false;
         }

         class_2680 blockState = mc.field_1687.method_8320(blockPos3);
         int intValue = !blockState.method_27852(CombatPlayerAccess.getGLOWSTONE()) && !this.testBlockState(blockState) ? 0 : 1;
         if (intValue == 0) {
            return false;
         }

         class_238 box = new class_238(
            blockPos3.method_10263(),
            blockPos3.method_10264(),
            blockPos3.method_10260(),
            blockPos3.method_10263() + 1.0,
            blockPos3.method_10264() + 1.0,
            blockPos3.method_10260() + 1.0
         );
         class_238 box2 = box.method_1014(0.001);
         return !box2.method_994(CombatPlayerAccess.getPlayer(mc).method_5829());
      } else {
         return false;
      }
   }

   @Override
   protected void updateState6() {
      if (this.blockPos2 != null && mc.field_1761 != null) {
         if (this.booleanState3 && this.longState != ActionSchedulers.getCurrentTick22()) {
            ThreadLocalRandom.current().nextInt(7);
            switch (getAnchorActionState(this)) {
               case NONE:
                  this.updateStateForBlockPos2(this.blockPos2);
                  break;
               case CHARGE:
                  this.updateState14();
                  break;
               case SHIELD:
                  this.updateState15();
                  break;
               case EXPLODE:
                  this.updateState12();
                  break;
               case DONE:
                  this.updateState4();
            }
         }
      } else {
         this.updateState4();
      }
   }

   @Override
   protected void updateState10() {
      ActionSchedulers.updateState4(this);
      this.longState = Long.MIN_VALUE;
      setAnchorActionState(this, AnchorActionState.NONE);
      setAnchorPlacementCandidate(this, null);
      if (getBooleanState2(this)) {
         HotbarSwapCoordinator.updateState4(this);
      }

      this.booleanState2 = false;
   }

   private BlockFaceCandidate computeBlockFaceCandidateForBlockPos(class_2338 blockPos3, class_243 vec3d3) {
      BlockFaceCandidate blockFaceCandidate = null;
      double blockInteractionRange = CombatPlayerAccess.getPlayer(mc).method_55754();
      double doubleValue = blockInteractionRange * blockInteractionRange;

      for (class_2350 direction : class_2350.values()) {
         class_2338 blockPos4 = blockPos3.method_10093(direction.method_10153());
         if (!blockPos4.equals(this.blockPos2) && mc.field_1687.method_8321(blockPos4) == null) {
            class_2680 blockState = mc.field_1687.method_8320(blockPos4);
            if (!blockState.method_26215() && !blockState.method_51176() && !blockState.method_45474() && blockState.method_26212(mc.field_1687, blockPos4)) {
               class_243 vec3d4 = this.computeVec3dForBlockPos(blockPos4, direction);
               if (!(vec3d3.method_1025(vec3d4) > doubleValue)) {
                  class_3965 blockHitResult = CombatPlayerAccess.getWorld(mc)
                     .method_17742(new class_3959(vec3d3, vec3d4, CombatPlayerAccess.getCOLLIDER(), class_242.field_1348, CombatPlayerAccess.getPlayer(mc)));
                  if (blockHitResult.method_17783() != CombatPlayerAccess.getMISS()) {
                     if (!blockHitResult.method_17777().equals(blockPos4) || blockHitResult.method_17780() != direction) {
                        continue;
                     }
                  } else {
                     ThreadLocalRandom.current().nextInt(5);
                  }

                  double doubleValue2 = vec3d3.method_1025(vec3d4);
                  if (direction == class_2350.field_11036) {
                     doubleValue2 -= 0.25;
                  } else {
                     ThreadLocalRandom.current().nextInt(10);
                     if (direction == CombatPlayerAccess.getDOWN()) {
                        doubleValue2 += 0.5;
                     }
                  }

                  if (blockFaceCandidate == null || doubleValue2 < blockFaceCandidate.getScore()) {
                     blockFaceCandidate = new BlockFaceCandidate(blockPos4, direction, vec3d4, doubleValue2);
                  }
               }
            }
         }
      }

      return blockFaceCandidate;
   }

   private void updateState15() {
      this.anchorPlacementCandidate = this.computeAnchorPlacementCandidate();
      AnchorPlacementCandidate anchorPlacementCandidate2 = getAnchorPlacementCandidate(this);
      int intState22 = this.computeIntForItem(class_1802.field_8801);
      if (anchorPlacementCandidate2 != null
         && !anchorPlacementCandidate2.getAlreadyPlaced()
         && intState22 >= 0
         && !this.checkCondition7((long)getShieldTimeoutMsSetting(this).getValue())) {
         this.updateStateForVec3d2(anchorPlacementCandidate2.getAimPoint());
         if (System.currentTimeMillis() >= getDeadlineMillis(this)
            && CombatTickBudget.checkCondition4()
            && this.computeBlockHitTargetForAnchorPlacementCandidate(anchorPlacementCandidate2, mc.field_1724.method_31548().method_5438(intState22)) != null) {
            this.updateStateForRunnable(intState22, () -> this.updateStateForAnchorPlacementCandidate(anchorPlacementCandidate2));
         }
      } else {
         long longValue = Math.max(0L, getDeadlineMillis(this) - System.currentTimeMillis());
         this.updateStateForAnchorActionState(AnchorActionState.EXPLODE, Math.max(longValue, this.explodeDelayMsSetting.getValue()));
         this.updateState12();
      }
   }

   public static AnchorPlacementCandidate getAnchorPlacementCandidate(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.anchorPlacementCandidate;
   }

   private boolean testBlockState(class_2680 blockState) {
      if (!blockState.method_45474() && !blockState.method_27852(class_2246.field_10036) && !blockState.method_27852(CombatPlayerAccess.getSOUL_FIRE())) {
         ThreadLocalRandom.current().nextInt(8);
         return false;
      } else {
         return true;
      }
   }

   public static AnchorActionState getDONE() {
      return AnchorActionState.DONE;
   }

   @Override
   protected boolean checkCondition5() {
      byte byteValue;
      if (getAnchorActionState(this) != AnchorActionState.NONE) {
         byteValue = 1;
      } else {
         byteValue = 20;
         ThreadLocalRandom.current().nextInt(12);
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static boolean getBooleanState2(SilentSafeAnchorModule silentSafeAnchorModule) {
      return silentSafeAnchorModule.booleanState2;
   }

   private AnchorActionState computeAnchorActionState() {
      return getGlowstoneShieldSetting(this).isOn() ? AnchorActionState.SHIELD : AnchorActionState.EXPLODE;
   }

   private class_3965 computeBlockHitResult2() {
      class_746 player = mc.field_1724;
      class_243 vec3d3 = this.computeVec3d2();
      class_243 vec3d4 = BlockInteractUtils.computeVec3d(player.method_36455(), player.method_36454());
      double blockInteractionRange = player.method_55754();
      class_3965 blockHitResult = mc.field_1687
         .method_17742(
            new class_3959(vec3d3, vec3d3.method_1019(vec3d4.method_1021(blockInteractionRange)), class_3960.field_17559, CombatPlayerAccess.getNONE(), player)
         );
      if (blockHitResult instanceof class_3965 blockHitResult2 && blockHitResult.method_17783() == CombatPlayerAccess.getBLOCK()) {
         if (!blockHitResult2.method_17781()) {
            if (blockHitResult2.method_17777().equals(this.blockPos2)) {
               class_243 vec3d5 = vec3d3.method_1019(vec3d4.method_1021(Math.min(player.method_55755(), vec3d3.method_1022(blockHitResult2.method_17784()))));
               if (class_1675.method_37226(
                     CombatPlayerAccess.getWorld(mc),
                     player,
                     vec3d3,
                     vec3d5,
                     new class_238(vec3d3, vec3d5).method_1014(1.0),
                     entity -> testClientPlayerEntity(player, entity),
                     0.0F
                  )
                  != null) {
                  return null;
               }

               return blockHitResult2;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }

      return null;
   }

   @Override
   protected boolean checkCondition4() {
      return true;
   }

   private void updateStateForClientPlayerEntity(class_746 clientPlayerEntity, long longValue, int intValue, Runnable runnable) {
      setLongState(this, Long.MIN_VALUE);
      if (this.isEnabled() && mc.field_1724 == clientPlayerEntity) {
         if (CombatPlayerAccess.getInteractionManager(mc) != null) {
            if (ActionSchedulers.getCurrentTick22() == longValue
               && InventoryUtils.computeInt() == intValue
               && !clientPlayerEntity.method_6115()
               && this.blockPos2 != null
               && CombatTickBudget.checkCondition4()) {
               runnable.run();
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }
   }

   private void setLongState32() {
      setLongState(this, Long.MIN_VALUE);
   }

   @Override
   public void onEnable() {
      this.booleanState3 = false;
      super.onEnable();
   }

   @Override
   protected void updateState11() {
      this.vec3d = null;
      RotationManager.updateState9(this);
   }

   private class_243 getVec3d4() {
      return this.vec3d;
   }

   public static void setAnchorPlacementCandidate(SilentSafeAnchorModule silentSafeAnchorModule, AnchorPlacementCandidate anchorPlacementCandidate2) {
      silentSafeAnchorModule.anchorPlacementCandidate = anchorPlacementCandidate2;
   }

   @Override
   protected boolean isAimEnabled() {
      return true;
   }

   private void updateState16() {
      this.counter2++;
      this.anchorActionState = AnchorActionState.DONE;
   }

   private void updateState17() {
      this.updateStateForAnchorActionState(this.computeAnchorActionState(), this.computeDouble2());
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      this.floatState = after.yaw();
      this.floatState2 = after.pitch();
      this.vec3d2 = after.sentEye();
      this.booleanState3 = true;
   }

   @Override
   protected double computeDouble() {
      return this.rotationSpeedSetting.getValue() / 60.0;
   }

   private void updateStateForRunnable3(int intState22, Runnable runnable) {
      this.updateStateForVec3d2(this.computeVec3d());
      if (System.currentTimeMillis() >= this.deadlineMillis) {
         if (CombatTickBudget.checkCondition4()) {
            if (this.computeBlockHitResult2() != null) {
               this.updateStateForRunnable(intState22, () -> this.updateStateForRunnable2(runnable));
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(6);
         }
      }
   }

   private void updateStateForVec3d2(class_243 vec3d3) {
      this.vec3d = vec3d3;
      RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> this.getVec3d4(), this.computeRotationProfile());
      if (RotationManager.computeVec3d(this) != null) {
         RotationManager.updateState11(this, this.floatState, this.floatState2);
      }
   }

   private void updateStateForBlockHitResult2(class_3965 blockHitResult) {
      boolean booleanValue = false;

      class_1269 actionResult;
      try {
         booleanValue = true;
         booleanState = true;
         actionResult = mc.field_1761.method_2896(CombatPlayerAccess.getPlayer(mc), CombatPlayerAccess.getMAIN_HAND(), blockHitResult);
         booleanValue = false;
      } finally {
         if (booleanValue) {
            booleanState = false;
         }
      }

      booleanState = false;
      if (actionResult instanceof class_9860 actionResult2 && actionResult2.comp_2909() == class_9861.field_52427) {
         mc.field_1724.method_6104(CombatPlayerAccess.getMAIN_HAND());
      }
   }
}
