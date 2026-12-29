package cc.mochi262;

import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.MovementSendEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoDrainModule extends Module {
   private class_2338 blockPos;
   private final BooleanSetting preAimSetting;
   private class_243 vec3d;
   private final DoubleSetting fOVSetting;
   private final Map<class_2338, Boolean> booleanByBlockPos;
   private long timestampMillis;
   private int intState;
   private final BooleanSetting swapBackSetting;
   private final Map<class_2338, Long> longByBlockPos;
   private float floatState;
   private final DoubleSetting flickSpeedSetting;
   private final BooleanSetting silentRotationSetting;
   private final BooleanSetting targetWaterSetting;
   private long longState;
   private final Map<class_2338, Long> longByBlockPos2;
   private final DoubleSetting radiusSetting = new DoubleSetting("Radius", 1.0, 6.0, 4.0, 1.0);
   private long longState2;
   private long longState3;
   private int intState2;
   private class_1792 item;
   private int intState3;
   private final DoubleSetting restoreDelayMsSetting;
   private class_1792 item2;
   private boolean booleanState;
   private final BooleanSetting webLockSetting;
   private final Map<class_2338, Long> longByBlockPos3;
   private class_746 clientPlayerEntity;
   private float floatState2;
   private boolean booleanState2;
   private boolean booleanState3;
   private final Map<class_2338, Long> longByBlockPos4;
   private final BooleanSetting targetLavaSetting;
   private final BooleanSetting webFallbackSetting;

   public static PlacementOwner getSELF() {
      return PlacementOwner.SELF;
   }

   private static class_243 computeVec3dForVec3d(class_243 vec3d2) {
      return vec3d2;
   }

   public static float getFloatState(AutoDrainModule autoDrainModule) {
      return autoDrainModule.floatState;
   }

   public static void setClientPlayerEntity(AutoDrainModule autoDrainModule, class_746 clientPlayerEntity2) {
      autoDrainModule.clientPlayerEntity = clientPlayerEntity2;
   }

   private DrainTarget computeDrainTargetForBlockPos(class_2338 blockPos2, class_243 vec3d2, boolean booleanValue) {
      class_243 vec3d3 = class_243.method_24953(blockPos2);
      class_243 vec3d52 = null;
      double doubleValue62 = Double.MAX_VALUE;
      int intValue = -1;

      do {
         ThreadLocalRandom.current().nextInt(11);
         int intValue2 = -1;

         do {
            int intValue3 = -1;

            do {
               double doubleValue2 = intValue * 0.3;
               double intValue22 = intValue2;
               double doubleValue4 = intValue22 * 0.3;
               double intValue32 = intValue3;
               class_243 vec3d5 = vec3d3.method_1031(doubleValue2, doubleValue4, intValue32 * 0.3);
               float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d2, vec3d5, getFloatState(this));
               if (this.testVec3d2(vec3d2, floatArray[0], floatArray[1], blockPos2)) {
                  double doubleValue6 = this.computeDouble2(floatArray) + (Math.abs(intValue) + Math.abs(intValue2) + Math.abs(intValue3)) * 2.0;
                  if (doubleValue6 < doubleValue62) {
                     doubleValue62 = doubleValue6;
                     vec3d52 = vec3d5;
                  } else {
                     ThreadLocalRandom.current().nextInt(9);
                  }
               }
            } while (++intValue3 <= 1);

            ThreadLocalRandom.current().nextInt(12);
         } while (++intValue2 <= 1);
      } while (++intValue <= 1);

      return vec3d52 == null ? null : new DrainTarget(DrainAction.BUCKET, blockPos2, vec3d52, booleanValue);
   }

   private static double computeDouble(int intValue) {
      double intValue2 = intValue;
      return 0.06 + intValue2 * 0.88 / 6.0;
   }

   private void setLongState222() {
      setLongState2(this, Long.MIN_VALUE);
   }

   public static DoubleSetting getFOVSetting(AutoDrainModule autoDrainModule) {
      return autoDrainModule.fOVSetting;
   }

   private DrainTarget computeDrainTargetForVec3d(class_243 vec3d2, class_1799 itemStack, double doubleValue) {
      class_1657 playerEntity22 = null;
      double doubleValue32 = Double.MAX_VALUE;

      for (class_1657 playerEntity2 : mc.field_1687.method_18456()) {
         if (playerEntity2 != mc.field_1724
            && playerEntity2.method_5805()
            && !playerEntity2.method_7325()
            && !FriendManager.testPlayerEntity(playerEntity2)
            && (this.testItemStack(playerEntity2.method_6047()) || this.testItemStack(playerEntity2.method_6079()))
            && mc.field_1687.method_8320(playerEntity2.method_24515()).method_27852(class_2246.field_10343)) {
            double doubleValue3 = vec3d2.method_1022(playerEntity2.method_5829().method_1005());
            if (doubleValue3 <= doubleValue + 1.0) {
               if (doubleValue3 < doubleValue32) {
                  ThreadLocalRandom.current().nextInt(9);
                  doubleValue32 = doubleValue3;
                  playerEntity22 = playerEntity2;
               }
            } else {
               ThreadLocalRandom.current().nextInt(15);
            }
         }
      }

      if (playerEntity22 == null) {
         return null;
      }

      class_2338 blockPos2 = playerEntity22.method_24515().method_10084();
      class_2680 blockState = MinecraftClientAccess32.getWorld(mc).method_8320(blockPos2);
      if (blockState.method_45474() && blockState.method_26227().method_15769()) {
         class_243 vec3d3 = this.computeVec3dForBlockPos(blockPos2, vec3d2, itemStack);
         DrainTarget drainTarget;
         if (vec3d3 == null) {
            ThreadLocalRandom.current().nextInt(9);
            drainTarget = null;
         } else {
            drainTarget = new DrainTarget(DrainAction.PRE_AIM, blockPos2, vec3d3, true);
         }

         return drainTarget;
      } else {
         return null;
      }
   }

   private void updateState() {
      this.longByBlockPos4.clear();
      this.longByBlockPos2.clear();
      getBooleanByBlockPos(this).clear();
      this.longByBlockPos.clear();
      getLongByBlockPos3(this).clear();
      this.booleanState3 = false;
      setLongState3(this, 0L);
      setIntState2(this, -1);
      class_1792 item3 = MinecraftClientAccess32.getAIR();
      setItem2(this, item3);
      this.item = item3;
   }

   private static int computeInt(class_243[][] vec3dArrayArray, int intValue, int intValue2) {
      if (intValue >= 0 && intValue2 >= 0) {
         if (intValue < 7) {
            if (intValue2 < 7 && vec3dArrayArray[intValue][intValue2] != null) {
               return 1;
            }
         } else {
            ThreadLocalRandom.current().nextInt(13);
         }
      }

      return 0;
   }

   public static BooleanSetting getSilentRotationSetting(AutoDrainModule autoDrainModule) {
      return autoDrainModule.silentRotationSetting;
   }

   public AutoDrainModule() {
      super("Auto Drain", "Drains enemy-placed water/lava (bucket, or cobweb-replace) and webs over water poured onto a web", ModuleCategory.COMBAT);
      this.fOVSetting = new DoubleSetting("FOV", 10.0, 180.0, 90.0, 1.0);
      this.targetWaterSetting = new BooleanSetting("Target Water", true);
      this.targetLavaSetting = new BooleanSetting("Target Lava", true);
      this.flickSpeedSetting = new DoubleSetting("Flick Speed", 360.0, 3600.0, 1800.0, 30.0);
      this.silentRotationSetting = new BooleanSetting("Silent Rotation", true);
      this.webLockSetting = new BooleanSetting("Web Lock", true);
      this.preAimSetting = new BooleanSetting("Pre Aim", true);
      this.webFallbackSetting = new BooleanSetting("Web Fallback", true);
      this.swapBackSetting = new BooleanSetting("Swap Back", true);
      this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", 0.0, 500.0, 100.0, 1.0);
      this.longState2 = Long.MIN_VALUE;
      this.intState3 = -1;
      this.intState = -1;
      this.longByBlockPos = new LinkedHashMap<>();
      this.longByBlockPos3 = new HashMap<>();
      this.longByBlockPos4 = new LinkedHashMap<>();
      this.longByBlockPos2 = new LinkedHashMap<>();
      this.booleanByBlockPos = new LinkedHashMap<>();
      this.intState2 = -1;
      this.item = class_1802.field_8162;
      this.item2 = class_1802.field_8162;
      Setting[] settingArray = new Setting[]{
         this.radiusSetting,
         this.fOVSetting,
         this.targetWaterSetting,
         this.targetLavaSetting,
         this.flickSpeedSetting,
         this.silentRotationSetting,
         this.webLockSetting,
         this.preAimSetting,
         this.webFallbackSetting,
         this.swapBackSetting,
         this.restoreDelayMsSetting
      };
      this.addSettings(settingArray);
      this.preAimSetting.setVisibility(() -> this.computeBoolean());
      this.restoreDelayMsSetting.setVisibility(() -> this.swapBackSetting.isOn());
   }

   public static Map<class_2338, Long> getLongByBlockPos3(AutoDrainModule autoDrainModule) {
      return autoDrainModule.longByBlockPos3;
   }

   private int computeIntForBlockPos(class_2338 blockPos2) {
      byte byteValue;
      if (this.testBlockPos5(blockPos2)) {
         byteValue = 0;
      } else {
         byteValue = 1;
      }

      return byteValue;
   }

   public static void setTimestampMillis(AutoDrainModule autoDrainModule, long timestampMillis2) {
      autoDrainModule.timestampMillis = timestampMillis2;
   }

   private class_243 computeVec3dForBlockPos(class_2338 blockPos2, class_243 vec3d2, class_1799 itemStack) {
      class_243 vec3d3 = null;
      double maxValue = Double.MAX_VALUE;

      for (class_2350 direction : class_2350.values()) {
         class_2338 blockPos3 = blockPos2.method_10093(direction);
         class_2680 blockState = mc.field_1687.method_8320(blockPos3);
         if (!blockState.method_45474()) {
            class_265 outlineShape = blockState.method_26218(mc.field_1687, blockPos3);
            if (!outlineShape.method_1110()) {
               class_238 box = outlineShape.method_1107().method_996(blockPos3);
               class_2350 opposite = direction.method_10153();
               if (testDirection(opposite, box, vec3d2)) {
                  class_243[][] vec3dArrayArray = new class_243[7][7];
                  double[][] doubleArrayArray = new double[7][7];
                  int intValue2 = 0;

                  do {
                     int intValue3 = 0;

                     do {
                        class_243 vec3d4 = computeVec3dForBox(box, opposite, computeDouble(intValue2), computeDouble(intValue3));
                        float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d2, vec3d4, getFloatState(this));
                        class_638 world6 = MinecraftClientAccess32.getWorld(mc);
                        class_746 player15 = MinecraftClientAccess32.getPlayer(mc);
                        float floatValue = floatArray[0];
                        BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
                           world6, player15, vec3d2, floatValue, floatArray[1], itemStack
                        );
                        if (blockHitTarget != null && blockHitTarget.getCell().equals(blockPos2)) {
                           vec3dArrayArray[intValue2][intValue3] = vec3d4;
                           doubleArrayArray[intValue2][intValue3] = this.computeDouble2(floatArray);
                        }
                     } while (++intValue3 < 7);
                  } while (++intValue2 < 7);

                  intValue2 = 0;

                  while (true) {
                     int intValue4 = 0;

                     do {
                        if (vec3dArrayArray[intValue2][intValue4] != null) {
                           int intValue5 = computeInt(vec3dArrayArray, intValue2 - 1, intValue4) + computeInt(vec3dArrayArray, intValue2 + 1, intValue4);
                           int intValue6 = intValue5
                              + computeInt(vec3dArrayArray, intValue2, intValue4 - 1)
                              + computeInt(vec3dArrayArray, intValue2, intValue4 + 1);
                           double doubleValue = (4 - intValue6) * 1000.0 + doubleArrayArray[intValue2][intValue4];
                           if (doubleValue < maxValue) {
                              ThreadLocalRandom.current().nextInt(16);
                              maxValue = doubleValue;
                              vec3d3 = vec3dArrayArray[intValue2][intValue4];
                           }
                        }
                     } while (++intValue4 < 7);

                     if (++intValue2 >= 7) {
                        break;
                     }
                  }
               }
            }
         }
      }

      return vec3d3;
   }

   private Iterable computeIterable() {
      class_2338 blockPos2 = mc.field_1724.method_24515();
      int intValue = this.radiusSetting.intValue() + 2;
      int intValue2 = class_3532.method_15357(mc.field_1724.method_23320());
      int intValue3 = blockPos2.method_10263() - intValue;
      int intValue4 = intValue2 - 3;
      int intValue5 = blockPos2.method_10260() - intValue;
      int intValue6 = blockPos2.method_10263() + intValue;
      return class_2338.method_10094(intValue3, intValue4, intValue5, intValue6, intValue2 + 4, blockPos2.method_10260() + intValue);
   }

   private void updateState2(long longValue) {
      if (this.intState >= 0 && longValue - getTimestampMillis(this) >= getRestoreDelayMsSetting(this).intValue() && CombatTickBudget.checkCondition2()) {
         this.updateState5();
      }
   }

   private static boolean checkCondition(long longValue, Long objectValue) {
      return objectValue < longValue;
   }

   public static Map<class_2338, Boolean> getBooleanByBlockPos(AutoDrainModule autoDrainModule) {
      return autoDrainModule.booleanByBlockPos;
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      this.floatState = after.yaw();
      this.floatState2 = after.pitch();
      this.vec3d = after.sentEye();
      this.booleanState2 = true;
   }

   private boolean testBlockPos(class_2338 position) {
      class_3610 fluid = mc.field_1687.method_8316(position);
      return this.longByBlockPos2.containsKey(position)
         && !fluid.method_15769()
         && fluid.method_15771()
         && (fluid.method_15767(MinecraftClientAccess32.getWATER()) || fluid.method_15767(MinecraftClientAccess32.getLAVA()));
   }

   private BlockHitTarget computeBlockHitTargetForBlockPos(class_2338 blockPos2, class_1799 itemStack) {
      BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
         MinecraftClientAccess32.getWorld(mc), MinecraftClientAccess32.getPlayer(mc), this.computeVec3d(), getFloatState(this), getFloatState2(this), itemStack
      );
      if (blockHitTarget != null && blockHitTarget.getCell().equals(blockPos2)) {
         ThreadLocalRandom.current().nextInt(9);
         return blockHitTarget;
      } else {
         return null;
      }
   }

   private boolean testBlockPos2(class_2338 blockPos2) {
      class_2338 blockPos3 = MinecraftClientAccess32.getPlayer(mc).method_24515();
      int intValue = this.radiusSetting.intValue();
      int intValue2 = class_3532.method_15357(MinecraftClientAccess32.getPlayer(mc).method_23320());
      if (Math.abs(blockPos2.method_10263() - blockPos3.method_10263()) <= intValue) {
         if (Math.abs(blockPos2.method_10260() - blockPos3.method_10260()) <= intValue) {
            int y = blockPos2.method_10264();
            if (y >= intValue2 - 2) {
               y = blockPos2.method_10264();
               if (y <= intValue2 + 3) {
                  return true;
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      return false;
   }

   private void updateState3(long longValue) {
      Map longByBlockPos5 = getLongByBlockPos(this);
      removeIf(longByBlockPos5, longValue - 1200L);
      getLongByBlockPos3(this).values().removeIf(objectValue -> checkCondition3(longValue, objectValue));
      this.updateStateForMap(this.longByBlockPos4, longValue);
      this.updateStateForMap(getLongByBlockPos22(this), longValue);
   }

   public static Map<class_2338, Long> getLongByBlockPos(AutoDrainModule autoDrainModule) {
      return autoDrainModule.longByBlockPos;
   }

   public static boolean getBooleanState3(AutoDrainModule autoDrainModule) {
      return autoDrainModule.booleanState3;
   }

   private Boolean computeBoolean() {
      return getSilentRotationSetting(this).isOn() && this.webLockSetting.isOn() ? true : false;
   }

   public static DoubleSetting getRestoreDelayMsSetting(AutoDrainModule autoDrainModule) {
      return autoDrainModule.restoreDelayMsSetting;
   }

   private void updateState4(long longState32) {
      int intState22;
      class_1792 item3;
      class_1792 item4;
      label24: {
         label26: {
            intState22 = InventoryUtils.computeInt();
            item3 = MinecraftClientAccess32.getPlayer(mc).method_6047().method_7909();
            item4 = MinecraftClientAccess32.getPlayer(mc).method_6079().method_7909();
            if (intState22 == this.intState2) {
               if (testItem2(this.item)) {
                  if (item3 == MinecraftClientAccess32.getBUCKET()) {
                     break label26;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(17);
               }
            }

            if (!testItem2(getItem2(this)) || item4 != MinecraftClientAccess32.getBUCKET()) {
               break label24;
            }
         }

         this.longState3 = longState32;
      }

      setIntState2(this, intState22);
      this.item = item3;
      setItem2(this, item4);
   }

   public static float getFloatState2(AutoDrainModule autoDrainModule) {
      return autoDrainModule.floatState2;
   }

   private static class_243 computeVec3dForBox(class_238 box, class_2350 direction, double doubleValue, double doubleValue2) {
      class_2351 axis = direction.method_10166();
      double doubleValue3;
      if (direction.method_10171() == MinecraftClientAccess32.getPOSITIVE()) {
         doubleValue3 = box.method_990(axis);
         doubleValue3 -= 0.001;
      } else {
         doubleValue3 = box.method_1001(axis);
         doubleValue3 += 0.001;
         ThreadLocalRandom.current().nextInt(9);
      }

      double doubleValue32 = doubleValue3;

      return switch (DrainAxisSwitchMap.intArray2[axis.ordinal()]) {
         case 1 -> new class_243(
            doubleValue32,
            class_3532.method_16436(doubleValue, box.field_1322, box.field_1325),
            class_3532.method_16436(doubleValue2, MinecraftClientAccess32.getMinZ(box), MinecraftClientAccess32.getMaxZ(box))
         );
         case 2 -> new class_243(
            class_3532.method_16436(doubleValue, box.field_1323, box.field_1320),
            doubleValue32,
            class_3532.method_16436(doubleValue2, MinecraftClientAccess32.getMinZ(box), MinecraftClientAccess32.getMaxZ(box))
         );
         case 3 -> new class_243(
            class_3532.method_16436(doubleValue, MinecraftClientAccess32.getMinX(box), box.field_1320),
            class_3532.method_16436(doubleValue2, MinecraftClientAccess32.getMinY(box), MinecraftClientAccess32.getMaxY(box)),
            doubleValue32
         );
         default -> throw new MatchException(null, null);
      };
   }

   public static void setLongState3(AutoDrainModule autoDrainModule, long longState32) {
      autoDrainModule.longState3 = longState32;
   }

   private boolean testVec3d(class_243 vec3d2) {
      class_243 vec3d3 = vec3d2.method_1020(mc.field_1724.method_33571());
      if (vec3d3.method_1027() < 1.0E-8) {
         return true;
      }

      class_4184 camera = MinecraftClientAccess32.getGameRenderer(mc).method_19418();
      class_243 vec3d4 = RotationMath.computeVec3d(camera.method_19330(), camera.method_19329());
      double doubleValue = vec3d4.method_1026(vec3d3.method_1029());
      double doubleValue2 = Math.toDegrees(Math.acos(class_3532.method_15350(doubleValue, -1.0, 1.0)));
      return doubleValue2 <= getFOVSetting(this).getValue();
   }

   public static class_243 getVec3d(AutoDrainModule autoDrainModule) {
      return autoDrainModule.vec3d;
   }

   @Override
   public void onDisable() {
      ActionSchedulers.updateState4(this);
      this.updateState9();
      if (mc.field_1724 != null && MinecraftClientAccess32.getPlayer(mc) == this.clientPlayerEntity) {
         this.updateState5();
      }

      this.updateState7();
      this.updateState();
   }

   private boolean testVec3d2(class_243 vec3d2, float floatValue, float floatValue2, class_2338 blockPos2) {
      class_243 vec3d3 = vec3d2.method_1019(
         BlockInteractUtils.computeVec3d(floatValue2, floatValue).method_1021(MinecraftClientAccess32.getPlayer(mc).method_55754())
      );
      class_3965 blockHitResult = mc.field_1687
         .method_17742(new class_3959(vec3d2, vec3d3, class_3960.field_17559, class_242.field_1345, MinecraftClientAccess32.getPlayer(mc)));
      return blockHitResult.method_17783() == class_240.field_1332
         && blockHitResult instanceof class_3965 blockHitResult2
         && blockHitResult2.method_17777().equals(blockPos2);
   }

   private boolean testBlockPos3(class_2338 blockPos2, long longValue) {
      if (!this.testBlockPos(blockPos2)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(12);
      class_3610 fluidState = MinecraftClientAccess32.getWorld(mc).method_8316(blockPos2);
      if (fluidState.method_15767(MinecraftClientAccess32.getWATER())) {
         if (!this.targetWaterSetting.isOn()) {
            return false;
         }
      } else if (!getTargetLavaSetting(this).isOn()) {
         return false;
      }

      Long objectValue = this.longByBlockPos.get(blockPos2);
      if (objectValue != null && objectValue >= getLongByBlockPos22(this).getOrDefault(blockPos2, 0L)) {
         return false;
      }

      Long objectValue2 = getLongByBlockPos3(this).get(blockPos2);
      if (objectValue2 != null) {
         if (objectValue2 > longValue) {
            return false;
         }

         ThreadLocalRandom.current().nextInt(12);
      } else {
         ThreadLocalRandom.current().nextInt(14);
      }

      return true;
   }

   public static BooleanSetting getWebLockSetting(AutoDrainModule autoDrainModule) {
      return autoDrainModule.webLockSetting;
   }

   public static long getTimestampMillis(AutoDrainModule autoDrainModule) {
      return autoDrainModule.timestampMillis;
   }

   private static boolean isOf(class_1792 item3, class_1799 itemStack) {
      return itemStack.method_31574(item3);
   }

   private PlacementOwner computePlacementOwnerForBlockPos(class_2338 blockPos2, long longValue) {
      ThreadLocalRandom.current().nextInt(3);
      class_243 vec3d2 = class_243.method_24953(blockPos2);
      if (this.longState3 > 0L) {
         long longValue2 = longValue - this.longState3;
         if (longValue2 <= 600L && vec3d2.method_1022(mc.field_1724.method_33571()) <= 5.0) {
            return PlacementOwner.SELF;
         }
      }

      double doubleValue = this.computeDoubleForVec3d(vec3d2);
      return doubleValue <= 4.0 ? PlacementOwner.ENEMY : PlacementOwner.UNKNOWN;
   }

   public static void setBlockPos(AutoDrainModule autoDrainModule, class_2338 blockPos2) {
      autoDrainModule.blockPos = blockPos2;
   }

   public static void setIntState3(AutoDrainModule autoDrainModule, int intState32) {
      autoDrainModule.intState3 = intState32;
   }

   public static class_2338 getBlockPos(AutoDrainModule autoDrainModule) {
      return autoDrainModule.blockPos;
   }

   public static void setBooleanState(AutoDrainModule autoDrainModule, boolean booleanState4) {
      autoDrainModule.booleanState = booleanState4;
   }

   private boolean testItemStack(class_1799 itemStack) {
      return this.targetWaterSetting.isOn() && (itemStack.method_31574(MinecraftClientAccess32.getWATER_BUCKET()) || testItem(itemStack.method_7909()))
         || this.targetLavaSetting.isOn() && itemStack.method_31574(class_1802.field_8187);
   }

   private static boolean testBlockPos4(class_2338 blockPos2, List list) {
      for (class_2338 blockPos3 : list) {
         int intValue = Math.abs(blockPos2.method_10263() - blockPos3.method_10263());
         int intValue2 = Math.abs(blockPos2.method_10264() - blockPos3.method_10264());
         int intValue3 = Math.abs(blockPos2.method_10260() - blockPos3.method_10260());
         if (Math.max(intValue, Math.max(intValue2, intValue3)) <= 2) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      return false;
   }

   @EventHandler
   private void onItemUse(ItemUseEvent itemUseEvent) {
      if (mc.field_1724 != null) {
         if (!testItem2(MinecraftClientAccess32.getPlayer(mc).method_6047().method_7909()) && !testItem2(mc.field_1724.method_6079().method_7909())) {
            return;
         }

         setLongState3(this, System.currentTimeMillis());
      }
   }

   public static void setIntState2(AutoDrainModule autoDrainModule, int intState22) {
      autoDrainModule.intState2 = intState22;
   }

   public static BooleanSetting getTargetLavaSetting(AutoDrainModule autoDrainModule) {
      return autoDrainModule.targetLavaSetting;
   }

   private static boolean testDirection(class_2350 direction, class_238 box, class_243 vec3d2) {
      double doubleValue = direction.method_10166().method_10172(MinecraftClientAccess32.getX(vec3d2), vec3d2.field_1351, MinecraftClientAccess32.getZ(vec3d2));
      int intValue;
      if (direction.method_10171() == class_2352.field_11056) {
         intValue = doubleValue >= box.method_990(direction.method_10166()) ? 1 : 0;
      } else if (doubleValue <= box.method_1001(direction.method_10166())) {
         ThreadLocalRandom.current().nextInt(14);
         intValue = 1;
      } else {
         ThreadLocalRandom.current().nextInt(7);
         intValue = 0;
      }

      return intValue != 0;
   }

   public static DrainAction getPRE_AIM() {
      return DrainAction.PRE_AIM;
   }

   private static void removeIf(Map map, long longValue) {
      map.values().removeIf(objectValue -> checkCondition(longValue, (Long)objectValue));
   }

   public static int getIntState(AutoDrainModule autoDrainModule) {
      return autoDrainModule.intState;
   }

   public static PlacementOwner getENEMY() {
      return PlacementOwner.ENEMY;
   }

   private double computeDouble2(float[] floatArray) {
      float floatValue = Math.abs(RotationMath.wrapDegrees(this.floatState, floatArray[0]));
      return floatValue + Math.abs(floatArray[1] - this.floatState2);
   }

   private boolean checkCondition2() {
      class_746 player = mc.field_1724;
      if (getBooleanState2(this) && mc.field_1755 == null && player.method_5805()) {
         ThreadLocalRandom.current().nextInt(12);
         if (!player.method_7325()
            && !player.method_6115()
            && !MinecraftClientAccess32.getInteractionManager(mc).method_2923()
            && MinecraftClientAccess32.getAllowModifyWorld(player.method_31549())
            && getLongState2(this) != ActionSchedulers.getCurrentTick22()) {
            return true;
         }
      }

      return false;
   }

   public static DrainAction getBUCKET() {
      return DrainAction.BUCKET;
   }

   private List computeList() {
      ArrayList arrayList = new ArrayList();

      for (class_2338 blockPos2 : this.computeIterable()) {
         if (MinecraftClientAccess32.getWorld(mc).method_8320(blockPos2).method_27852(MinecraftClientAccess32.getCOBWEB())) {
            ThreadLocalRandom.current().nextInt(11);
            arrayList.add(blockPos2.method_10062());
         }
      }

      return arrayList;
   }

   public static Map<class_2338, Long> getLongByBlockPos22(AutoDrainModule autoDrainModule) {
      return autoDrainModule.longByBlockPos2;
   }

   public static void setLongState2(AutoDrainModule autoDrainModule, long longState22) {
      autoDrainModule.longState2 = longState22;
   }

   private void updateState5() {
      int intState32 = getIntState3(this);
      int intState4 = this.intState;
      this.intState3 = this.intState = -1;
      if (this.swapBackSetting.isOn()
         && intState4 >= 0
         && intState32 >= 0
         && intState32 != intState4
         && mc.field_1761 != null
         && InventoryUtils.computeInt() == intState4) {
         if (!CombatTickBudget.checkCondition2()) {
            CombatTickBudget.updateState6(intState32);
         } else {
            InventoryUtils.updateState3(intState32);
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess32.getInteractionManager(mc))
               .mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
         }
      }
   }

   private void updateState6(long longValue) {
      if (getBooleanState3(this)) {
         this.updateState10(longValue);
      }

      getBooleanByBlockPos(this).clear();

      for (class_2338 blockPos2 : this.computeIterable()) {
         if (MinecraftClientAccess32.getWorld(mc).method_8316(blockPos2).method_15769()) {
            getBooleanByBlockPos(this).put(blockPos2.method_10062(), Boolean.TRUE);
         }
      }

      setBooleanState3(this, true);
   }

   public static void setItem2(AutoDrainModule autoDrainModule, class_1792 item22) {
      autoDrainModule.item2 = item22;
   }

   private static boolean checkCondition3(long longValue, Long objectValue) {
      byte byteValue;
      if (objectValue <= longValue) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(16);
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   private static double squaredDistanceTo(class_243 vec3d2, class_2338 blockPos2) {
      return vec3d2.method_1025(class_243.method_24953(blockPos2));
   }

   private void updateStateForDrainTarget(DrainTarget drainTarget) {
      class_746 player = mc.field_1724;
      class_1269 actionResult;
      if (drainTarget.getKind() == DrainAction.BUCKET) {
         ThreadLocalRandom.current().nextInt(5);
         if (!this.testVec3d2(this.computeVec3d(), player.method_36454(), player.method_36455(), drainTarget.getCell2())) {
            return;
         }

         actionResult = MinecraftClientAccess32.getInteractionManager(mc).method_2919(player, class_1268.field_5808);
         CombatTickBudget.enableBooleanState4();
      } else {
         BlockHitTarget blockHitTarget = this.computeBlockHitTargetForBlockPos(drainTarget.getCell2(), player.method_6047());
         if (blockHitTarget == null) {
            return;
         }

         actionResult = MinecraftClientAccess32.getInteractionManager(mc).method_2896(player, class_1268.field_5808, blockHitTarget.getHit2());
      }

      if (actionResult instanceof class_9860 var10 && var10.comp_2909() == class_9861.field_52427) {
         ThreadLocalRandom.current().nextInt(14);
         player.method_6104(MinecraftClientAccess32.getMAIN_HAND());
      }

      long timestampMillis2 = System.currentTimeMillis();
      getLongByBlockPos(this).put(drainTarget.getCell2(), timestampMillis2);
      this.timestampMillis = timestampMillis2;
      this.blockPos = null;
   }

   private DrainTarget computeDrainTarget(long longValue) {
      int intValue = this.computeIntForItem(MinecraftClientAccess32.getCOBWEB2());
      class_1799 itemStack;
      if (intValue >= 0) {
         itemStack = MinecraftClientAccess32.getPlayer(mc).method_31548().method_5438(intValue);
      } else {
         itemStack = MinecraftClientAccess32.getEMPTY();
      }

      class_1799 itemStack2 = itemStack;
      int intValue2 = intValue >= 0 ? 1 : 0;
      int intValue3 = this.computeIntForItem(MinecraftClientAccess32.getBUCKET()) >= 0 ? 1 : 0;
      class_243 vec3d2 = this.computeVec3d();
      double blockInteractionRange = mc.field_1724.method_55754();
      List list = this.computeList();
      if (!list.isEmpty() && (intValue3 != 0 || intValue2 != 0)) {
         ArrayList arrayList = new ArrayList();

         for (class_2338 blockPos2 : this.longByBlockPos2.keySet()) {
            if (this.testBlockPos3(blockPos2, longValue) && testBlockPos4(blockPos2, list) && this.testBlockPos6(blockPos2, vec3d2, blockInteractionRange)) {
               arrayList.add(blockPos2);
            }
         }

         arrayList.sort(
            Comparator.<Object>comparingInt(objectValue -> this.computeIntForBlockPos((class_2338)objectValue))
               .thenComparingDouble(objectValue2 -> squaredDistanceTo(vec3d2, (class_2338)objectValue2))
         );

         for (class_2338 blockPos3 : arrayList) {
            int intValue4 = this.webLockSetting.isOn() && intValue2 != 0 && this.testBlockPos5(blockPos3) ? 1 : 0;
            DrainTarget drainTarget = intValue4 != 0 ? this.computeDrainTargetForBlockPos2(blockPos3, vec3d2, itemStack2, true) : null;
            if (drainTarget == null && intValue3 != 0) {
               drainTarget = this.computeDrainTargetForBlockPos(blockPos3, vec3d2, true);
            }

            if (drainTarget == null && intValue4 == 0 && intValue2 != 0) {
               if (this.webFallbackSetting.isOn()) {
                  drainTarget = this.computeDrainTargetForBlockPos2(blockPos3, vec3d2, itemStack2, true);
               } else {
                  ThreadLocalRandom.current().nextInt(17);
               }
            }

            if (drainTarget != null) {
               return drainTarget;
            }
         }
      }

      int intValue5 = intValue2 != 0 && this.webFallbackSetting.isOn() ? 1 : 0;
      if (intValue3 != 0 || intValue5 != 0) {
         ArrayList arrayList2 = new ArrayList();

         for (class_2338 blockPos4 : this.longByBlockPos2.keySet()) {
            if (this.testBlockPos3(blockPos4, longValue) && this.testBlockPos2(blockPos4) && this.testBlockPos6(blockPos4, vec3d2, blockInteractionRange)) {
               arrayList2.add(blockPos4);
            }
         }

         arrayList2.sort(Comparator.comparingDouble(objectValue3 -> squaredDistanceTo2(vec3d2, (class_2338)objectValue3)));

         for (class_2338 blockPos5 : arrayList2) {
            DrainTarget drainTarget2;
            if (intValue3 != 0) {
               drainTarget2 = this.computeDrainTargetForBlockPos(blockPos5, vec3d2, false);
            } else {
               drainTarget2 = this.computeDrainTargetForBlockPos2(blockPos5, vec3d2, itemStack2, false);
            }

            DrainTarget drainTarget22 = drainTarget2;
            if (drainTarget22 != null && this.testVec3d(drainTarget22.getAim())) {
               return drainTarget22;
            }
         }
      }

      return this.preAimSetting.isOn()
            && getSilentRotationSetting(this).isOn()
            && getWebLockSetting(this).isOn()
            && intValue2 != 0
            && !MinecraftClientAccess32.getAttackKey(mc.field_1690).method_1434()
            && !MinecraftClientAccess32.getOptions(mc).field_1904.method_1434()
         ? this.computeDrainTargetForVec3d(vec3d2, itemStack2, blockInteractionRange)
         : null;
   }

   public static class_1792 getItem2(AutoDrainModule autoDrainModule) {
      return autoDrainModule.item2;
   }

   private void updateStateForMap(Map map, long longValue) {
      Iterator iterator = map.entrySet().iterator();
      ThreadLocalRandom.current().nextInt(12);

      while (iterator.hasNext()) {
         Entry entry = (Entry)iterator.next();
         long longValue2 = longValue - (Long)entry.getValue();
         if (longValue2 > 30000L || MinecraftClientAccess32.getWorld(mc).method_8316((class_2338)entry.getKey()).method_15769()) {
            iterator.remove();
         }
      }
   }

   private void updateState7() {
      this.booleanState = false;
      this.blockPos = null;
      this.longState2 = Long.MIN_VALUE;
      setIntState3(this, this.intState = -1);
      setTimestampMillis(this, 0L);
      this.clientPlayerEntity = null;
   }

   public static long getLongState2(AutoDrainModule autoDrainModule) {
      return autoDrainModule.longState2;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         ThreadLocalRandom.current().nextInt(10);
         if (mc.field_1761 != null) {
            if (MinecraftClientAccess32.getPlayer(mc) != getClientPlayerEntity(this)) {
               this.updateState9();
               this.updateState7();
               setClientPlayerEntity(this, mc.field_1724);
            }

            long longValue = System.currentTimeMillis();
            this.updateState4(longValue);
            this.updateState3(longValue);
            this.updateState6(longValue);
            DrainTarget drainTarget;
            if (this.checkCondition2()) {
               drainTarget = this.computeDrainTarget(longValue);
            } else {
               drainTarget = null;
            }

            DrainTarget drainTarget2;
            label27: {
               drainTarget2 = drainTarget;
               if (drainTarget2 != null) {
                  if (drainTarget2.getKind() != DrainAction.PRE_AIM) {
                     break label27;
                  }

                  ThreadLocalRandom.current().nextInt(15);
               }

               this.updateState2(longValue);
            }

            if (drainTarget2 == null) {
               setBlockPos(this, null);
               this.updateState9();
               return;
            }

            this.updateStateForDrainTarget2(drainTarget2, longValue);
            return;
         }
      }

      this.updateState9();
   }

   private double computeDoubleForVec3d(class_243 vec3d2) {
      double doubleValue = Double.MAX_VALUE;

      for (class_1657 playerEntity : MinecraftClientAccess32.getWorld(mc).method_18456()) {
         if (playerEntity != mc.field_1724 && playerEntity.method_5805()) {
            ThreadLocalRandom.current().nextInt(13);
            if (!playerEntity.method_7325() && !FriendManager.testPlayerEntity(playerEntity)) {
               doubleValue = Math.min(doubleValue, playerEntity.method_5829().method_1005().method_1022(vec3d2));
            }
         }
      }

      return doubleValue;
   }

   private static boolean testItem(class_1792 item3) {
      return item3 == class_1802.field_8666
         || item3 == class_1802.field_8714
         || item3 == class_1802.field_28354
         || item3 == class_1802.field_37533
         || item3 == class_1802.field_8478
         || item3 == MinecraftClientAccess32.getPUFFERFISH_BUCKET();
   }

   private void updateStateForClientPlayerEntity(class_746 clientPlayerEntity2, long longValue, int intValue, DrainTarget drainTarget) {
      setLongState2(this, Long.MIN_VALUE);
      if (this.isEnabled()) {
         if (MinecraftClientAccess32.getPlayer(mc) == clientPlayerEntity2) {
            if (ActionSchedulers.getCurrentTick22() == longValue && mc.field_1755 == null) {
               ThreadLocalRandom.current().nextInt(10);
               if (mc.field_1761 != null
                  && !clientPlayerEntity2.method_6115()
                  && InventoryUtils.computeInt() == intValue
                  && CombatTickBudget.checkCondition4()
                  && this.testDrainTarget(drainTarget, clientPlayerEntity2.method_6047())) {
                  this.updateStateForDrainTarget(drainTarget);
                  return;
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(8);
         }
      }
   }

   public static int getIntState3(AutoDrainModule autoDrainModule) {
      return autoDrainModule.intState3;
   }

   private void updateState8(int intState4) {
      int intState32 = InventoryUtils.computeInt();
      if (getIntState(this) < 0 || intState32 != this.intState) {
         this.intState3 = intState32;
      }

      InventoryUtils.updateState3(intState4);
      ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess32.getInteractionManager(mc)).mochi$syncSelectedSlot();
      CombatTickBudget.setBooleanState222();
      CombatTickBudget.updateIntState();
      this.intState = intState4;
   }

   private void updateStateForDrainTarget2(DrainTarget drainTarget, long longState4) {
      if (drainTarget.getKind() == DrainAction.PRE_AIM) {
         this.blockPos = null;
      } else {
         ThreadLocalRandom.current().nextInt(4);
         if (!drainTarget.getCell2().equals(getBlockPos(this))) {
            this.blockPos = drainTarget.getCell2();
            this.longState = longState4;
         } else {
            long longValue = longState4 - this.longState;
            if (longValue > 1000L) {
               Map longByBlockPos32 = this.longByBlockPos3;
               class_2338 blockPos2 = getBlockPos(this);
               longByBlockPos32.put(blockPos2, longState4 + 1500L);
               setBlockPos(this, null);
               this.updateState9();
               return;
            }
         }
      }

      class_243 aim = drainTarget.getAim();
      ActionPriority actionPriority;
      if (drainTarget.getKind() == DrainAction.PRE_AIM) {
         actionPriority = ActionPriority.LOW;
      } else {
         ThreadLocalRandom.current().nextInt(17);
         actionPriority = ActionPriority.HIGH;
      }

      Supplier supplier = () -> computeVec3dForVec3d(aim);
      RotationProfile rotationProfile = RotationProfile.createRotationProfile();
      double value;
      if (drainTarget.getRescue2()) {
         ThreadLocalRandom.current().nextInt(16);
         value = 3600.0;
      } else {
         value = this.flickSpeedSetting.getValue();
      }

      rotationProfile = rotationProfile.withMaxRotationSpeed(value);
      rotationProfile = rotationProfile.computeRotationProfile10(1.0).withSilentAim(getSilentRotationSetting(this).isOn()).computeRotationProfile7(true);
      rotationProfile = rotationProfile.computeRotationProfile4(0.0).computeRotationProfile3(0.0);
      RotationManager.updateStateForActionPriority(this, actionPriority, supplier, rotationProfile.computeRotationProfile9(0L));
      if (RotationManager.computeVec3d(this) == null) {
         setBooleanState(this, false);
      } else {
         this.booleanState = true;
         if (drainTarget.getKind() != DrainAction.PRE_AIM) {
            this.updateStateForDrainTarget3(drainTarget);
         }

         RotationManager.updateState11(this, this.floatState, getFloatState2(this));
      }
   }

   private DrainTarget computeDrainTargetForBlockPos2(class_2338 blockPos2, class_243 vec3d2, class_1799 itemStack, boolean booleanValue) {
      class_243 vec3d3 = this.computeVec3dForBlockPos(blockPos2, vec3d2, itemStack);
      return vec3d3 == null ? null : new DrainTarget(DrainAction.WEB, blockPos2, vec3d3, booleanValue);
   }

   private static boolean testItem2(class_1792 item3) {
      return item3 == class_1802.field_8705 || item3 == class_1802.field_8187 || testItem(item3);
   }

   @Override
   public void onEnable() {
      this.updateState();
      this.updateState7();
      this.booleanState2 = false;
   }

   private class_243 computeVec3d() {
      return getVec3d(this) != null ? this.vec3d : MinecraftClientAccess32.getPlayer(mc).method_33571();
   }

   private boolean testBlockPos5(class_2338 blockPos2) {
      class_2350[] directionArray = class_2350.values();
      int length = directionArray.length;

      for (int intValue = 0; intValue < length; intValue++) {
         ThreadLocalRandom.current().nextInt(17);
         ThreadLocalRandom.current().nextInt(10);
         class_2350 direction = directionArray[intValue];
         if (MinecraftClientAccess32.getWorld(mc).method_8320(blockPos2.method_10093(direction)).method_27852(MinecraftClientAccess32.getCOBWEB())) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(12);
      }

      return false;
   }

   private int computeIntForItem(class_1792 item3) {
      return InventoryUtils.computeIntForPredicate2(objectValue -> isOf(item3, (class_1799)objectValue));
   }

   private boolean testDrainTarget(DrainTarget drainTarget, class_1799 itemStack) {
      if (!this.testBlockPos(drainTarget.getCell2())) {
         return false;
      }

      if (drainTarget.getKind() == DrainAction.BUCKET) {
         return itemStack.method_31574(class_1802.field_8550)
            && this.testVec3d2(this.computeVec3d(), getFloatState(this), getFloatState2(this), drainTarget.getCell2());
      }

      if (itemStack.method_31574(class_1802.field_8786)) {
         ThreadLocalRandom.current().nextInt(3);
         if (this.computeBlockHitTargetForBlockPos(drainTarget.getCell2(), itemStack) != null) {
            return true;
         }
      }

      return false;
   }

   public static class_746 getClientPlayerEntity(AutoDrainModule autoDrainModule) {
      return autoDrainModule.clientPlayerEntity;
   }

   private boolean testBlockPos6(class_2338 blockPos2, class_243 vec3d2, double doubleValue) {
      return new class_238(blockPos2).method_49271(vec3d2) <= doubleValue * doubleValue;
   }

   public static boolean getBooleanState2(AutoDrainModule autoDrainModule) {
      return autoDrainModule.booleanState2;
   }

   private static double squaredDistanceTo2(class_243 vec3d2, class_2338 blockPos2) {
      return vec3d2.method_1025(class_243.method_24953(blockPos2));
   }

   private void updateStateForDrainTarget3(DrainTarget drainTarget) {
      class_1792 item3;
      if (drainTarget.getKind() == DrainAction.BUCKET) {
         item3 = class_1802.field_8550;
      } else {
         item3 = class_1802.field_8786;
      }

      class_1792 item32 = item3;
      int intState4 = this.computeIntForItem(item32);
      if (intState4 >= 0 && CombatTickBudget.checkCondition4()) {
         if (this.testDrainTarget(drainTarget, MinecraftClientAccess32.getPlayer(mc).method_31548().method_5438(intState4))) {
            if (InventoryUtils.computeInt() == intState4) {
               this.updateStateForDrainTarget(drainTarget);
            } else {
               ThreadLocalRandom.current().nextInt(6);
               if (CombatTickBudget.checkCondition2()) {
                  this.updateState8(intState4);
                  long currentTick22 = ActionSchedulers.getCurrentTick22();
                  class_746 player = mc.field_1724;
                  setLongState2(this, currentTick22);
                  ActionSchedulers.schedule2(
                     this, () -> this.updateStateForClientPlayerEntity(player, currentTick22, intState4, drainTarget), () -> this.setLongState222()
                  );
               }
            }
         }
      }
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      ActionSchedulers.updateState4(this);
      this.updateState9();
      this.updateState();
      this.updateState7();
      this.booleanState2 = false;
   }

   private void updateState9() {
      if (this.booleanState) {
         setBooleanState(this, false);
         RotationManager.updateState9(this);
      }
   }

   private void updateState10(long longValue) {
      for (class_2338 blockPos2 : this.computeIterable()) {
         class_3610 fluidState = MinecraftClientAccess32.getWorld(mc).method_8316(blockPos2);
         if (!fluidState.method_15769()
            && fluidState.method_15771()
            && (fluidState.method_15767(MinecraftClientAccess32.getWATER()) || fluidState.method_15767(class_3486.field_15518))) {
            class_2338 blockPos3 = blockPos2.method_10062();
            if (!this.longByBlockPos4.containsKey(blockPos3)) {
               if (!getLongByBlockPos22(this).containsKey(blockPos3)) {
                  if (this.booleanByBlockPos.containsKey(blockPos3)) {
                     PlacementOwner placementOwner = this.computePlacementOwnerForBlockPos(blockPos3, longValue);
                     if (placementOwner == PlacementOwner.SELF) {
                        this.longByBlockPos4.put(blockPos3, longValue);
                     } else if (placementOwner == PlacementOwner.ENEMY) {
                        getLongByBlockPos22(this).put(blockPos3, longValue);
                     }
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(15);
               }
            }
         }
      }
   }

   public static void setBooleanState3(AutoDrainModule autoDrainModule, boolean booleanState32) {
      autoDrainModule.booleanState3 = booleanState32;
   }
}
