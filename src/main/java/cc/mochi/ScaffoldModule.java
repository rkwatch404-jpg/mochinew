package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.MovementSendEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.event.types.TransferOrder;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1294;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2879;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;

public final class ScaffoldModule extends Module implements HudElement {
   private final ArrayDeque<Long> longArrayDeque;
   private float floatState;
   private final BooleanSetting diagonalTellySetting;
   private Set<String> stringSet;
   private boolean booleanState;
   private float floatState2;
   private final ChoiceSetting iceSetting;
   private final DoubleSetting iceMotionThresholdSetting;
   private int intState;
   private long longState;
   private final Map<class_2338, Integer> integerByBlockPos;
   private float floatState3;
   private float floatState4;
   private final DoubleSetting longTurnDelaySetting;
   private final DoubleSetting edgeDistanceSetting;
   private String string;
   private final BooleanSetting movementFixSetting;
   private int intState2;
   private float yaw2;
   private boolean booleanState2;
   private final BooleanSetting restoreSlotSetting;
   private final ChoiceSetting tellyStyleSetting;
   private final BooleanSetting autoJumpSetting;
   private boolean booleanState3;
   private boolean booleanState4;
   private int intState3;
   private final ChoiceSetting blocksSetting;
   private class_2350 direction;
   private final BooleanSetting tellyOnlyHoldingJumpSetting;
   private boolean booleanState5;
   private long longState2;
   private float yaw3;
   private class_2338 blockPos;
   private class_746 clientPlayerEntity;
   private final BooleanSetting pauseJumpWithBoostSetting;
   private boolean booleanState6;
   private final Set<class_2338> blockPosSet;
   private String string2;
   private final StringSetting blockListSetting;
   private final DoubleSetting placeDelaySetting;
   private boolean booleanState7;
   private class_243 vec3d;
   private Double doubleValue;
   private int intState4;
   private final DoubleSetting rotationSpeedSetting;
   private final BooleanSetting keepYSetting;
   private final List<class_2338> blockPosList;
   private long longState3;
   private final DoubleSetting smoothingSetting;
   private final DoubleSetting humanizationSetting;
   private final ChoiceSetting swingSetting;
   private final BooleanSetting edgeSneakSetting;
   private final ChoiceSetting keepYModeSetting;
   private final HumanizedRandom humanizedRandom;
   private final BooleanSetting keepYHoldingUseSetting;
   private final BooleanSetting blockCounterSetting;
   private boolean booleanState8;
   private float floatState5;
   private final Map<class_2338, Long> longByBlockPos;
   private final BooleanSetting diagnosticsSetting;
   private final BooleanSetting placementPreviewSetting;
   private boolean booleanState9;
   private final DoubleSetting shortTurnDelaySetting;
   private int intState5;
   private final HudLayout hudLayout;
   private float floatState6;
   private final DoubleSetting lowStockSetting;
   private final ChoiceSetting modeSetting;
   private final ChoiceSetting rotationSetting;
   private int intState6;
   private int intState7;
   private class_2338 blockPos2;
   private float floatState7;
   private final Set<class_2338> blockPosSet2;
   private final Map<class_2338, Long> longByBlockPos2;
   private double z2;
   private long longState4;
   private float floatState8;
   private long longState5;
   private final DoubleSetting maxPlacesPerSecondSetting;
   private double x4;
   private ScaffoldMode scaffoldMode;
   private class_638 clientWorld;
   private final DoubleSetting sneakReleaseSetting;
   private int intState8;
   private final ChoiceSetting sprintSetting;
   private ScaffoldPlacement scaffoldPlacement;
   private final BooleanSetting silentItemDisplaySetting;

   public static ChoiceSetting getRotationSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.rotationSetting;
   }

   public static float getFloatState7(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState7;
   }

   public static boolean getBooleanState6(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState6;
   }

   public static void setBooleanState3(ScaffoldModule scaffoldModule, boolean booleanState32) {
      scaffoldModule.booleanState3 = booleanState32;
   }

   private static int computeInt(boolean booleanValue, boolean booleanValue2) {
      byte byteValue;
      if (booleanValue == booleanValue2) {
         byteValue = 0;
      } else if (booleanValue) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(8);
      } else {
         byteValue = -1;
      }

      return byteValue;
   }

   public static ScaffoldMode getNORMAL() {
      return ScaffoldMode.NORMAL;
   }

   private void updateState2(boolean booleanValue) {
      this.updateState3("");
      RotationManager.updateState9(this);
      class_746 player = mc.field_1724;
      if (booleanValue
         && player != null
         && player == this.clientPlayerEntity
         && mc.field_1687 == getClientWorld(this)
         && player.method_5805()
         && getRestoreSlotSetting(this).getValue()
         && this.intState3 >= 0
         && this.intState6 >= 0
         && getIntState6(this) != getIntState3(this)
         && InventoryUtils.computeInt() == getIntState3(this)
         && WorldRenderAccess.getInteractionManager(mc) != null) {
         if (CombatTickBudget.checkCondition2()) {
            ThreadLocalRandom.current().nextInt(9);
            InventoryUtils.updateState3(getIntState6(this));
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
         } else {
            CombatTickBudget.updateState6(this.intState6);
         }
      }

      if (getBooleanState(this)) {
         HotbarSwapCoordinator.updateState4(this);
         this.booleanState = false;
      } else {
         ThreadLocalRandom.current().nextInt(12);
      }
   }

   public static BooleanSetting getMovementFixSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.movementFixSetting;
   }

   private boolean testClientPlayerEntity(class_746 clientPlayerEntity2, PredictedEntityPath predictedEntityPath, float floatValue, long longValue) {
      int intValue = 0;
      double x = clientPlayerEntity2.method_23317();
      double z = clientPlayerEntity2.method_23321();
      class_238 box = predictedEntityPath.computeBox();

      for (class_2338 blockPos3 : this.computeListForBox(x, z, box, floatValue, 0.0)) {
         if (this.testBlockPos(blockPos3)) {
            intValue++;
         }
      }

      if (intValue == 0) {
         return true;
      }

      double doubleValue2 = Math.abs(class_3532.method_15393(floatValue));
      double doubleValue3 = doubleValue2 % 90.0;
      if (Math.min(doubleValue3, 90.0 - doubleValue3) > 10.0) {
         intValue++;
      }

      int intValue2 = predictedEntityPath.getLandTick() < 0 ? 40 : predictedEntityPath.getLandTick();
      float floatValue2 = this.computeFloat();
      float floatValue3 = floatValue + 180.0F;
      float floatState52 = this.floatState5;
      double value = this.rotationSpeedSetting.getValue();
      int intValue3 = BlockPlacementUtils.max(floatValue, floatValue2, floatValue3, floatState52, value * 0.05);
      int intValue4 = this.computeInt3(longValue);
      ArrayList arrayList = new ArrayList<>(getLongArrayDeque(this));
      long longValue4 = getLongState4(this);
      int intValue5 = 0;

      for (int intValue6 = 1 + intValue3; intValue6 < intValue2 && intValue5 < intValue; intValue6++) {
         long longValue2 = longValue + intValue6;
         if (longValue4 != Long.MIN_VALUE) {
            if (longValue2 - longValue4 <= this.placeDelaySetting.intValue()) {
               continue;
            }

            ThreadLocalRandom.current().nextInt(7);
         }

         int intValue7 = 0;

         for (long longValue3 : arrayList) {
            if (longValue3 > longValue2 - 20L) {
               intValue7++;
            }
         }

         if (intValue7 < intValue4) {
            arrayList.add(longValue2);
            longValue4 = longValue2;
            intValue5++;
         }
      }

      return intValue5 >= intValue;
   }

   public static void setString2(ScaffoldModule scaffoldModule, String string22) {
      scaffoldModule.string2 = string22;
   }

   public static StringSetting getBlockListSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockListSetting;
   }

   private float computeFloat() {
      float floatState52;
      if (getRotationSetting(this).equals("Silent")) {
         ThreadLocalRandom.current().nextInt(16);
         floatState52 = class_3532.method_15363(RotationManager.computeFloat(), -30.0F, 75.0F);
      } else {
         floatState52 = getFloatState5(this);
      }

      return floatState52;
   }

   public static BooleanSetting getRestoreSlotSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.restoreSlotSetting;
   }

   public static boolean getBooleanState7(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState7;
   }

   public static void setBooleanState4(ScaffoldModule scaffoldModule, boolean booleanState42) {
      scaffoldModule.booleanState4 = booleanState42;
   }

   public static void setFloatState3(ScaffoldModule scaffoldModule, float floatState32) {
      scaffoldModule.floatState3 = floatState32;
   }

   @Override
   public void onDisable() {
      this.updateState2(true);
   }

   public static void setClientWorld(ScaffoldModule scaffoldModule, class_638 clientWorld2) {
      scaffoldModule.clientWorld = clientWorld2;
   }

   public static void setYaw2(ScaffoldModule scaffoldModule, float yaw22) {
      scaffoldModule.yaw2 = yaw22;
   }

   public static boolean getBooleanState(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState;
   }

   public static void setScaffoldPlacement(ScaffoldModule scaffoldModule, ScaffoldPlacement scaffoldPlacement2) {
      scaffoldModule.scaffoldPlacement = scaffoldPlacement2;
   }

   @Override
   public HudLayout computeHudLayout() {
      return this.hudLayout;
   }

   private BlockHitTarget computeBlockHitTargetForClientPlayerEntity(class_746 clientPlayerEntity2, class_243 vec3d2, class_1799 itemStack) {
      if (!this.testItemStack(itemStack)) {
         return null;
      }

      BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
         WorldRenderAccess.getWorld(mc), clientPlayerEntity2, vec3d2, this.floatState6, this.floatState7, itemStack
      );
      if (blockHitTarget != null && this.blockPosSet2.contains(blockHitTarget.getCell())) {
         ThreadLocalRandom.current().nextInt(14);
         if (this.testBlockPos(blockHitTarget.getCell())) {
            if (!BlockPlacementUtils.testWorld2(mc.field_1687, blockHitTarget.getState2(), blockHitTarget.getCell())) {
               setString2(this, "block gives no footing");
               return null;
            }

            return blockHitTarget;
         }
      }

      return null;
   }

   public static boolean getBooleanState9(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState9;
   }

   public static ScaffoldPlacement getScaffoldPlacement(ScaffoldModule scaffoldModule) {
      return scaffoldModule.scaffoldPlacement;
   }

   private boolean testClientPlayerEntity2(class_746 clientPlayerEntity2, float floatValue) {
      double doubleValue2 = getRotationSpeedSetting(this).getValue() * 0.05;
      if (getBooleanState6(this)
         && getBooleanState9(this)
         && this.checkCondition6()
         && !this.testClientPlayerEntity3(clientPlayerEntity2)
         && !this.testClientPlayerEntity5(clientPlayerEntity2)) {
         ThreadLocalRandom.current().nextInt(6);
         if (Math.abs(RotationMath.wrapDegrees(getFloatState6(this), floatValue)) <= doubleValue2 + 12.0) {
            return true;
         }
      }

      ThreadLocalRandom.current().nextInt(17);
      return false;
   }

   public static float getYaw3(ScaffoldModule scaffoldModule) {
      return scaffoldModule.yaw3;
   }

   public static void setBooleanState6(ScaffoldModule scaffoldModule, boolean booleanState62) {
      scaffoldModule.booleanState6 = booleanState62;
   }

   public static void setBooleanState5(ScaffoldModule scaffoldModule, boolean booleanState52) {
      scaffoldModule.booleanState5 = booleanState52;
   }

   public static ScaffoldMode getScaffoldMode(ScaffoldModule scaffoldModule) {
      return scaffoldModule.scaffoldMode;
   }

   public static void setLongState4(ScaffoldModule scaffoldModule, long longState42) {
      scaffoldModule.longState4 = longState42;
   }

   private void updateState3(String string22) {
      this.string2 = string22;
      ActionSchedulers.updateState4(this);
      this.longState = Long.MIN_VALUE;
      getBlockPosList(this).clear();
      this.blockPosSet2.clear();
      this.blockPosSet.clear();
      setScaffoldPlacement(this, null);
      this.blockPos = null;
      if (getBooleanState3(this)) {
         this.updateState13();
      }

      MovementInputOverride.updateState(this);
      this.scaffoldMode = ScaffoldMode.NORMAL;
      this.booleanState5 = false;
   }

   public static List<class_2338> getBlockPosList(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockPosList;
   }

   public static Double getDoubleValue(ScaffoldModule scaffoldModule) {
      return scaffoldModule.doubleValue;
   }

   public static boolean getBooleanState8(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState8;
   }

   public static void setIntState7(ScaffoldModule scaffoldModule, int intState72) {
      scaffoldModule.intState7 = intState72;
   }

   public static ScaffoldMode getGROUND() {
      return ScaffoldMode.GROUND;
   }

   private boolean testPredictedEntityPath(PredictedEntityPath predictedEntityPath) {
      ThreadLocalRandom.current().nextInt(16);
      int landTick = 11;
      ThreadLocalRandom.current().nextInt(10);
      if (predictedEntityPath.getLandTick() < 0) {
         landTick = predictedEntityPath.getBoxes22().size();
         landTick--;
      } else {
         landTick = predictedEntityPath.getLandTick();
      }

      int landTick2 = landTick;

      for (int intValue = 1; intValue <= landTick2; intValue++) {
         class_238 box = (class_238)predictedEntityPath.getBoxes22().get(intValue);
         if (!BlockPlacementUtils.testWorld5(WorldRenderAccess.getWorld(mc), box, this.doubleValue)
            && this.testBlockPos(BlockPlacementUtils.createBlockPos(box.method_1005().field_1352, box.method_1005().field_1350, this.doubleValue))) {
            return true;
         }
      }

      return false;
   }

   public static HudLayout getHudLayout(ScaffoldModule scaffoldModule) {
      return scaffoldModule.hudLayout;
   }

   public static int getIntState5(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState5;
   }

   public static long getLongState5(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longState5;
   }

   public static void setBooleanState7(ScaffoldModule scaffoldModule, boolean booleanState72) {
      scaffoldModule.booleanState7 = booleanState72;
   }

   public static void setScaffoldMode(ScaffoldModule scaffoldModule, ScaffoldMode scaffoldMode2) {
      scaffoldModule.scaffoldMode = scaffoldMode2;
   }

   private void updateState9(float floatValue, boolean booleanValue, boolean booleanValue2, long longValue) {
      if (this.equals2() && booleanValue) {
         double doubleValue2 = Math.toRadians(floatValue);
         double doubleValue3 = 7.2 * (Math.abs(Math.sin(doubleValue2)) + Math.abs(Math.cos(doubleValue2)));
         if (getDiagonalTellySetting(this).getValue() && doubleValue3 > this.maxPlacesPerSecondSetting.intValue()) {
            setLongState2(this, longValue + 20L);
         }

         if (booleanValue2) {
            double doubleValue4 = this.computeInt3(longValue);
            if (doubleValue3 > doubleValue4) {
               this.booleanState8 = true;
            } else if (doubleValue3 < doubleValue4 - 0.3) {
               setBooleanState8(this, false);
            }
         }
      } else {
         setBooleanState8(this, false);
      }
   }

   public static BooleanSetting getBlockCounterSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockCounterSetting;
   }

   public static ScaffoldMode getTURN() {
      return ScaffoldMode.TURN;
   }

   public static Set<class_2338> getBlockPosSet(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockPosSet;
   }

   public static void setFloatState5(ScaffoldModule scaffoldModule, float floatState52) {
      scaffoldModule.floatState5 = floatState52;
   }

   private Set computeSet() {
      String value3;
      if (getBlockListSetting(this).getValue3() == null) {
         value3 = "";
      } else {
         value3 = getBlockListSetting(this).getValue3();
      }

      String string3 = value3;
      if (!string3.equals(getString(this))) {
         HashSet stringSet2 = new HashSet();
         String[] stringArray = string3.split("[,;\\s]+");
         int length = stringArray.length;
         int intValue = 0;
         ThreadLocalRandom.current().nextInt(11);

         for (; intValue < length; intValue++) {
            String string4 = stringArray[intValue];
            String string5 = string4.trim().toLowerCase(Locale.ROOT);
            if (string5.isEmpty()) {
               ThreadLocalRandom.current().nextInt(11);
            } else {
               ThreadLocalRandom.current().nextInt(7);
               String string52;
               if (string5.contains(":")) {
                  ThreadLocalRandom.current().nextInt(4);
                  string52 = string5;
               } else {
                  string52 = "minecraft:" + string5;
               }

               stringSet2.add(string52);
            }
         }

         setStringSet(this, stringSet2);
         this.string = string3;
      }

      return getStringSet(this);
   }

   public static DoubleSetting getRotationSpeedSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.rotationSpeedSetting;
   }

   private void updateStateForClientPlayerEntity(class_746 clientPlayerEntity2, boolean booleanValue, boolean booleanValue2) {
      if (!booleanValue) {
         setScaffoldMode(this, ScaffoldMode.NORMAL);
         setIntState8(this, 0);
         setBooleanState5(this, false);
      } else if (booleanValue2) {
         setScaffoldMode(this, ScaffoldMode.GROUND);
         setIntState8(this, 0);
         this.booleanState5 = false;
      } else {
         label32: {
            if (this.scaffoldMode != ScaffoldMode.GROUND) {
               ThreadLocalRandom.current().nextInt(11);
               if (this.scaffoldMode != ScaffoldMode.NORMAL) {
                  break label32;
               }
            }

            double y5 = WorldRenderAccess.getY(clientPlayerEntity2.method_18798());
            ScaffoldMode scaffoldMode2;
            if (y5 > 0.05) {
               scaffoldMode2 = ScaffoldMode.FORWARD;
               ThreadLocalRandom.current().nextInt(6);
            } else {
               ThreadLocalRandom.current().nextInt(9);
               scaffoldMode2 = ScaffoldMode.TURN;
            }

            this.scaffoldMode = scaffoldMode2;
            setIntState8(this, 0);
            setBooleanState5(this, this.booleanState3);
            HumanizedRandom humanizedRandom2 = this.humanizedRandom;
            double doubleValue2 = 0.4 * getHumanizationSetting(this).getValue();
            setIntState4(this, humanizedRandom2.checkCondition(doubleValue2 / 100.0) ? 1 : 0);
         }

         setIntState8(this, this.intState8 + 1);
      }
   }

   public static Set<class_2338> getBlockPosSet2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockPosSet2;
   }

   public static void setIntState8(ScaffoldModule scaffoldModule, int intState82) {
      scaffoldModule.intState8 = intState82;
   }

   private void updateStateForColor(Color color) {
      class_238 box = new class_238(this.blockPos);
      Color color2 = LegacyUiTheme.createColor(color, 0.588F);
      updateStateForBox(box, color2, 1.2F);
      if (getBlockPos2(this) != null) {
         if (this.direction != null) {
            class_238 box2 = computeBoxForBlockPos(getBlockPos2(this), getDirection(this));
            updateStateForBox(box2, LegacyUiTheme.createColor(color, 1.0F), 2.0F);
         }
      } else {
         ThreadLocalRandom.current().nextInt(7);
      }
   }

   public static DoubleSetting getPlaceDelaySetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.placeDelaySetting;
   }

   private void updateStateForClientPlayerEntity2(
      class_746 clientPlayerEntity2, boolean booleanValue, boolean booleanValue2, class_243 vec3d2, boolean booleanValue3
   ) {
      double doubleValue2 = clientPlayerEntity2.method_23318();
      if (this.doubleValue != null && !booleanValue) {
         byte byteValue;
         label54: {
            label44:
            if (this.keepYSetting.getValue() && (!this.keepYHoldingUseSetting.getValue() || mc.field_1690.field_1904.method_1434())) {
               if (!booleanValue2) {
                  byteValue = 15;
                  ThreadLocalRandom.current().nextInt(12);
                  if (!this.keepYModeSetting.equals("Always")) {
                     break label44;
                  }
               }

               byteValue = 1;
               break label54;
            }

            byteValue = 0;
         }

         byte byteValue2 = byteValue;
         if (byteValue2 == 0 && doubleValue2 >= this.doubleValue + 1.0) {
            this.doubleValue = getDoubleValue(this) + 1.0;
         }

         double doubleValue3 = this.doubleValue;
         if (doubleValue2 < doubleValue3 - 0.001) {
            byteValue = 8;
            ThreadLocalRandom.current().nextInt(7);
            double y6 = WorldRenderAccess.getY(clientPlayerEntity2.method_18798());
            if (y6 <= 0.0) {
               Double objectValue = this.computeDoubleForClientPlayerEntity(clientPlayerEntity2, vec3d2, booleanValue3);
               this.doubleValue = objectValue != null ? objectValue : class_3532.method_15357(doubleValue2 - 0.001);
            } else {
               byteValue = 12;
               ThreadLocalRandom.current().nextInt(8);
            }
         }
      } else {
         this.doubleValue = doubleValue2;
      }
   }

   public static ChoiceSetting getTellyStyleSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.tellyStyleSetting;
   }

   private void updateStateForClientPlayerEntity3(class_746 clientPlayerEntity2, int intState32, class_243 vec3d2, long longState43, boolean booleanValue) {
      if (this.longState4 != longState43 && this.longState != longState43) {
         long longState42 = getLongState4(this);
         if (longState42 != Long.MIN_VALUE && longState43 - this.longState4 <= getPlaceDelaySetting(this).intValue()) {
            this.string2 = "place delay";
         } else {
            if (!clientPlayerEntity2.method_6115()) {
               if (mc.field_1761 != null) {
                  if (RotationManager.getBooleanState() && RotationManager.computeVec3d(this) == null) {
                     this.string2 = "rotation held elsewhere";
                     return;
                  }

                  BlockHitTarget blockHitTarget = this.computeBlockHitTargetForClientPlayerEntity(
                     clientPlayerEntity2, vec3d2, clientPlayerEntity2.method_31548().method_5438(intState32)
                  );
                  if (blockHitTarget == null) {
                     return;
                  }

                  if (this.scaffoldMode == ScaffoldMode.NORMAL
                     && !getBlockPosSet(this).contains(blockHitTarget.getCell())
                     && getLongState3(this) != longState43 - 1L) {
                     HumanizedRandom humanizedRandom2 = this.humanizedRandom;
                     double doubleValue2 = 0.15 * this.humanizationSetting.getValue();
                     if (humanizedRandom2.checkCondition(doubleValue2 / 100.0)) {
                        this.longState3 = longState43;
                        setString2(this, "hesitating");
                        return;
                     }
                  }

                  if (!this.checkCondition3(longState43)) {
                     this.string2 = "place rate";
                     return;
                  }

                  ThreadLocalRandom.current().nextInt(7);
                  if (!CombatTickBudget.checkCondition4()) {
                     this.string2 = "action order";
                     return;
                  }

                  if (!booleanValue && InventoryUtils.computeInt() == intState32) {
                     this.updateStateForClientPlayerEntity5(clientPlayerEntity2, blockHitTarget, longState43);
                     return;
                  }

                  if (!booleanValue) {
                     if (!CombatTickBudget.checkCondition2()) {
                        this.string2 = "slot switch next tick";
                        return;
                     }

                     this.updateState12(intState32);
                  }

                  this.longState = longState43;
                  class_2338 cell = blockHitTarget.getCell();
                  class_238 boundingBox = clientPlayerEntity2.method_5829();
                  ActionSchedulers.schedule2(
                     this, () -> this.updateStateForVec3d2(longState43, intState32, vec3d2, boundingBox, cell), () -> this.updateState14(longState43)
                  );
                  return;
               }

               ThreadLocalRandom.current().nextInt(11);
            }
         }
      }
   }

   public static boolean getBooleanState2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState2;
   }

   @Override
   public String computeString() {
      return "Scaffold Blocks";
   }

   public static int getIntState8(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState8;
   }

   public static String getString2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.string2;
   }

   public static long getLongState4(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longState4;
   }

   public static HumanizedRandom getHumanizedRandom(ScaffoldModule scaffoldModule) {
      return scaffoldModule.humanizedRandom;
   }

   public static int getIntState(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState;
   }

   private boolean testBlockPos(class_2338 blockPos3) {
      if (!BlockPlacementUtils.isReplaceable(mc.field_1687, blockPos3)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(14);
      Long objectValue = getLongByBlockPos22(this).get(blockPos3);
      return objectValue == null || objectValue <= ActionSchedulers.getCurrentTick22();
   }

   private boolean testItemStack(class_1799 itemStack) {
      if (!itemStack.method_7960() && itemStack.method_7909() instanceof class_1747) {
         ThreadLocalRandom.current().nextInt(4);
         boolean booleanValue = this.blocksSetting.equals("Whitelist");
         boolean booleanValue2 = this.computeSet().contains(toString(itemStack));
         if (booleanValue && !booleanValue2) {
            ThreadLocalRandom.current().nextInt(8);
            return false;
         } else {
            int intValue = !getIceSetting(this).equals("Off") ? 1 : 0;
            return BlockPlacementUtils.testItemStack(itemStack, intValue != 0, booleanValue2 && !this.blocksSetting.equals("Safe"));
         }
      } else {
         return false;
      }
   }

   public static int getIntState2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState2;
   }

   public static void setBooleanState8(ScaffoldModule scaffoldModule, boolean booleanState82) {
      scaffoldModule.booleanState8 = booleanState82;
   }

   public static float getFloatState6(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState6;
   }

   private void updateStateForClientPlayerEntity4(class_746 clientPlayerEntity2) {
      if (getClientPlayerEntity(this) == null) {
         setClientPlayerEntity(this, clientPlayerEntity2);
         setClientWorld(this, WorldRenderAccess.getWorld(mc));
         this.intState6 = InventoryUtils.computeInt();
         this.intState3 = -1;
         setYaw3(this, clientPlayerEntity2.method_36454());
         this.x4 = clientPlayerEntity2.method_23317();
         this.z2 = clientPlayerEntity2.method_23321();
         if (getSilentItemDisplaySetting(this).getValue()) {
            HotbarSwapCoordinator.updateStateForClientPlayerEntity(this, clientPlayerEntity2, mc.field_1687, this.intState6);
            this.booleanState = true;
         }
      } else if (getIntState3(this) >= 0) {
         ThreadLocalRandom.current().nextInt(7);
         if (InventoryUtils.computeInt() != getIntState3(this)) {
            setIntState6(this, InventoryUtils.computeInt());
            setIntState3(this, -1);
         }
      }
   }

   private int computeIntForClientPlayerEntity(class_746 clientPlayerEntity2) {
      boolean booleanValue = this.testClientPlayerEntity4(clientPlayerEntity2);
      Set set = this.computeSet();
      int intValue = InventoryUtils.computeInt();
      int intValue32 = -1;
      int minValue = Integer.MIN_VALUE;
      int intValue3 = 0;

      do {
         class_1799 stack = clientPlayerEntity2.method_31548().method_5438(intValue3);
         if (this.testItemStack(stack)) {
            boolean booleanValue2 = BlockPlacementUtils.testBlock(((class_1747)stack.method_7909()).method_7711());
            boolean booleanValue3 = set.contains(toString(stack));
            int count = stack.method_7947();
            if (this.blocksSetting.equals("Prefer Listed")) {
               ThreadLocalRandom.current().nextInt(16);
               if (booleanValue3) {
                  count += 1000;
               }
            }

            if (booleanValue && booleanValue2) {
               count += 2000;
            }

            if (!booleanValue && booleanValue2) {
               count -= 2000;
            }

            if (intValue3 == intValue) {
               count += 50;
            }

            if (intValue3 == this.intState3) {
               count += 25;
            }

            if (count > minValue) {
               minValue = count;
               intValue32 = intValue3;
            } else {
               ThreadLocalRandom.current().nextInt(16);
            }
         }
      } while (++intValue3 < 9);

      return intValue32;
   }

   public static BooleanSetting getAutoJumpSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.autoJumpSetting;
   }

   private boolean checkCondition3(long longValue) {
      while (!getLongArrayDeque(this).isEmpty()) {
         long longValue2 = getLongArrayDeque(this).peekFirst();
         if (longValue2 <= longValue - 20L) {
            getLongArrayDeque(this).pollFirst();
            continue;
         }
         break;
      }

      return this.longArrayDeque.size() < this.computeInt3(longValue);
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState2(false);
      this.updateState15();
   }

   private void updateStateForClientPlayerEntity5(class_746 clientPlayerEntity2, BlockHitTarget blockHitTarget, long longState42) {
      setLongState4(this, longState42);
      this.longArrayDeque.addLast(longState42);
      if (this.booleanState7) {
         this.floatState2 = getFloatState(this);
         this.booleanState7 = false;
      }

      class_1269 actionResult = mc.field_1761.method_2896(clientPlayerEntity2, class_1268.field_5808, blockHitTarget.getHit2());
      class_2338 blockPos3 = blockHitTarget.getCell().method_10062();
      getLongByBlockPos(this).put(blockPos3, longState42);
      if (!actionResult.method_23665()) {
         setString2(this, "click refused");
      } else {
         this.string2 = "placed";
         this.updateStateForClientPlayerEntity9(clientPlayerEntity2, actionResult);
         this.blockPosList.remove(blockPos3);
         this.blockPosSet2.remove(blockPos3);
         this.blockPosSet.remove(blockPos3);
      }
   }

   public static float getYaw2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.yaw2;
   }

   public static double getX4(ScaffoldModule scaffoldModule) {
      return scaffoldModule.x4;
   }

   public static Map<class_2338, Long> getLongByBlockPos(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longByBlockPos;
   }

   public static void setIntState4(ScaffoldModule scaffoldModule, int intState42) {
      scaffoldModule.intState4 = intState42;
   }

   public static float getFloatState4(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState4;
   }

   public static void setIntState5(ScaffoldModule scaffoldModule, int intState52) {
      scaffoldModule.intState5 = intState52;
   }

   @EventHandler
   private void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getOrder() == TransferOrder.RECEIVE) {
         if (packetEvent.getPacket() instanceof class_2708) {
            ActionSchedulers.updateState4(this);
            this.longState = Long.MIN_VALUE;
            getLongByBlockPos(this).clear();
            this.blockPosList.clear();
            this.blockPosSet2.clear();
            this.blockPosSet.clear();
            this.scaffoldPlacement = null;
            setVec3d(this, null);
            if (this.scaffoldMode != ScaffoldMode.NORMAL) {
               setScaffoldMode(this, ScaffoldMode.GROUND);
            } else {
               ThreadLocalRandom.current().nextInt(15);
            }

            return;
         }

         ThreadLocalRandom.current().nextInt(16);
      }
   }

   public ScaffoldModule() {
      super("Scaffold", "Places blocks under your path so you can walk, sprint and telly across gaps", ModuleCategory.MOVEMENT);
      String[] stringArray = new String[]{"Normal", "Telly"};
      this.modeSetting = new ChoiceSetting("Mode", "Normal", stringArray);
      stringArray = new String[]{"Short", "Long"};
      this.tellyStyleSetting = new ChoiceSetting("Telly Style", "Short", stringArray);
      this.shortTurnDelaySetting = new DoubleSetting("Short Turn Delay", 0.0, 6.0, 1.0, 1.0);
      this.longTurnDelaySetting = new DoubleSetting("Long Turn Delay", 1.0, 10.0, 4.0, 1.0);
      this.tellyOnlyHoldingJumpSetting = new BooleanSetting("Telly Only Holding Jump", false);
      this.diagonalTellySetting = new BooleanSetting("Diagonal Telly", false);
      this.autoJumpSetting = new BooleanSetting("Auto Jump", true);
      this.pauseJumpWithBoostSetting = new BooleanSetting("Pause Jump With Boost", false);
      this.keepYSetting = new BooleanSetting("Keep Y", true);
      this.keepYModeSetting = new ChoiceSetting("Keep Y Mode", "Always", "Always", "Adaptive");
      this.keepYHoldingUseSetting = new BooleanSetting("Keep Y Holding Use", false);
      stringArray = new String[]{"Silent", "Legit"};
      this.rotationSetting = new ChoiceSetting("Rotation", "Silent", stringArray);
      this.rotationSpeedSetting = new DoubleSetting("Rotation Speed", 180.0, 3600.0, 1800.0, 30.0);
      this.smoothingSetting = new DoubleSetting("Smoothing", 0.0, 0.9, 0.35, 0.05);
      this.humanizationSetting = new DoubleSetting("Humanization", 0.0, 100.0, 50.0, 1.0);
      this.movementFixSetting = new BooleanSetting("Movement Fix", true);
      stringArray = new String[]{"Auto", "Vanilla", "Off"};
      this.sprintSetting = new ChoiceSetting("Sprint", "Auto", stringArray);
      this.placeDelaySetting = new DoubleSetting("Place Delay", 0.0, 5.0, 0.0, 1.0);
      this.maxPlacesPerSecondSetting = new DoubleSetting("Max Places Per Second", 4.0, 20.0, 8.0, 1.0);
      this.swingSetting = new ChoiceSetting("Swing", "Visible", "Visible", "Hidden");
      stringArray = new String[]{"Safe", "Prefer Listed", "Whitelist"};
      this.blocksSetting = new ChoiceSetting("Blocks", "Safe", stringArray);
      this.blockListSetting = new StringSetting("Block List", "minecraft:cobblestone, minecraft:stone");
      stringArray = new String[]{"Off", "Grounded", "Vertical Motion"};
      this.iceSetting = new ChoiceSetting("Ice", "Off", stringArray);
      this.iceMotionThresholdSetting = new DoubleSetting("Ice Motion Threshold", 0.0, 0.5, 0.08, 0.01);
      this.silentItemDisplaySetting = new BooleanSetting("Silent Item Display", false);
      this.restoreSlotSetting = new BooleanSetting("Restore Slot", true);
      this.edgeSneakSetting = new BooleanSetting("Edge Sneak", false);
      this.edgeDistanceSetting = new DoubleSetting("Edge Distance", 0.05, 0.6, 0.2, 0.05);
      this.sneakReleaseSetting = new DoubleSetting("Sneak Release", 0.0, 10.0, 2.0, 1.0);
      this.blockCounterSetting = new BooleanSetting("Block Counter", true);
      this.lowStockSetting = new DoubleSetting("Low Stock", 4.0, 64.0, 16.0, 1.0);
      this.placementPreviewSetting = new BooleanSetting("Placement Preview", true);
      this.diagnosticsSetting = new BooleanSetting("Diagnostics", false);
      this.intState6 = -1;
      this.intState3 = -1;
      this.scaffoldMode = ScaffoldMode.NORMAL;
      this.booleanState9 = true;
      this.longState2 = Long.MIN_VALUE;
      this.floatState5 = 80.0F;
      this.yaw2 = Float.NaN;
      this.blockPosList = new ArrayList<>();
      this.blockPosSet2 = new HashSet<>();
      this.blockPosSet = new HashSet<>();
      this.floatState2 = Float.NaN;
      this.longState4 = Long.MIN_VALUE;
      this.longState = Long.MIN_VALUE;
      this.intState7 = Integer.MIN_VALUE;
      this.longByBlockPos = new HashMap<>();
      this.integerByBlockPos = new HashMap<>();
      this.longByBlockPos2 = new HashMap<>();
      this.string2 = "";
      this.humanizedRandom = new HumanizedRandom();
      this.floatState8 = 1.0F;
      this.longState3 = Long.MIN_VALUE;
      this.longArrayDeque = new ArrayDeque<>();
      this.hudLayout = new HudLayout(0.0F, 0.0F, 92.0F, 30.0F);
      this.stringSet = Set.of();
      Setting[] settingArray = new Setting[]{
         this.modeSetting,
         this.tellyStyleSetting,
         this.shortTurnDelaySetting,
         this.longTurnDelaySetting,
         this.tellyOnlyHoldingJumpSetting,
         this.diagonalTellySetting,
         this.autoJumpSetting,
         this.pauseJumpWithBoostSetting,
         this.keepYSetting,
         this.keepYModeSetting,
         this.keepYHoldingUseSetting,
         this.rotationSetting,
         this.rotationSpeedSetting,
         this.smoothingSetting,
         this.humanizationSetting,
         this.movementFixSetting,
         this.sprintSetting,
         this.placeDelaySetting,
         this.maxPlacesPerSecondSetting,
         this.swingSetting,
         this.blocksSetting,
         this.blockListSetting,
         this.iceSetting,
         this.iceMotionThresholdSetting,
         this.silentItemDisplaySetting,
         this.restoreSlotSetting,
         this.edgeSneakSetting,
         this.edgeDistanceSetting,
         this.sneakReleaseSetting,
         this.blockCounterSetting,
         this.lowStockSetting,
         this.placementPreviewSetting,
         this.diagnosticsSetting
      };
      this.addSettings(settingArray);
      this.tellyStyleSetting.setVisibility(() -> this.equals2());
      this.shortTurnDelaySetting.setVisibility(() -> this.computeBoolean2());
      this.longTurnDelaySetting.setVisibility(() -> this.computeBoolean());
      this.tellyOnlyHoldingJumpSetting.setVisibility(() -> this.equals2());
      this.diagonalTellySetting.setVisibility(() -> this.equals2());
      this.autoJumpSetting.setVisibility(() -> this.equals2());
      this.pauseJumpWithBoostSetting.setVisibility(() -> this.computeBoolean3());
      this.keepYModeSetting.setVisibility(() -> this.keepYSetting.getValue());
      this.keepYHoldingUseSetting.setVisibility(() -> this.keepYSetting.getValue());
      this.blockListSetting.setVisibility(() -> this.valueOf());
      this.iceMotionThresholdSetting.setVisibility(() -> this.equals());
      this.edgeDistanceSetting.setVisibility(() -> this.edgeSneakSetting.getValue());
      this.sneakReleaseSetting.setVisibility(() -> this.edgeSneakSetting.getValue());
      this.lowStockSetting.setVisibility(() -> this.blockCounterSetting.getValue());
   }

   public static ArrayDeque<Long> getLongArrayDeque(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longArrayDeque;
   }

   private void updateStateForPredictedEntityPath(PredictedEntityPath predictedEntityPath, float floatValue) {
      for (class_2338 blockPos3 : this.computeListForBox(getX4(this), this.z2, predictedEntityPath.computeBox(), floatValue, 0.3)) {
         this.updateStateForBlockPos(blockPos3, false);
         if (this.blockPosList.size() >= 10) {
            return;
         }
      }
   }

   public static void setLongState3(ScaffoldModule scaffoldModule, long longState32) {
      scaffoldModule.longState3 = longState32;
   }

   private class_243 computeVec3dForClientPlayerEntity(class_746 clientPlayerEntity2) {
      return this.vec3d != null ? getVec3d(this) : clientPlayerEntity2.method_33571();
   }

   public static int getIntState3(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState3;
   }

   public static void setStringSet(ScaffoldModule scaffoldModule, Set stringSet2) {
      scaffoldModule.stringSet = stringSet2;
   }

   private boolean testClientPlayerEntity3(class_746 clientPlayerEntity2) {
      return getPauseJumpWithBoostSetting(this).getValue() && clientPlayerEntity2.method_6059(WorldRenderAccess.getJUMP_BOOST());
   }

   @Override
   public boolean checkCondition() {
      return false;
   }

   @EventHandler
   private void onItemUse(ItemUseEvent itemUseEvent) {
      if (this.booleanState3) {
         if (!this.isWorldUnavailable()) {
            ThreadLocalRandom.current().nextInt(14);
            if (mc.field_1724.method_6047().method_7909() instanceof class_1747) {
               itemUseEvent.cancel();
            }

            return;
         }
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }
   }

   private boolean checkCondition4(int intValue, Integer integer, Integer integer2) {
      class_2338 blockPos3 = new class_2338(integer, intValue, integer2);
      return this.blockPosSet2.contains(blockPos3) || BlockPlacementUtils.testWorld(WorldRenderAccess.getWorld(mc), blockPos3);
   }

   public static void setVec3d(ScaffoldModule scaffoldModule, class_243 vec3d2) {
      scaffoldModule.vec3d = vec3d2;
   }

   public static void setLongState2(ScaffoldModule scaffoldModule, long longState22) {
      scaffoldModule.longState2 = longState22;
   }

   public static void setBlockPos(ScaffoldModule scaffoldModule, class_2338 blockPos3) {
      scaffoldModule.blockPos = blockPos3;
   }

   public static ChoiceSetting getIceSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.iceSetting;
   }

   public static float getFloatState(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState;
   }

   public static void setFloatState7(ScaffoldModule scaffoldModule, float floatState72) {
      scaffoldModule.floatState7 = floatState72;
   }

   private void updateState10(long longValue) {
      Iterator iterator = getLongByBlockPos(this).entrySet().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(14);
         Entry entry = (Entry)iterator.next();
         long longValue2 = longValue - (Long)entry.getValue();
         if (longValue2 >= 2L) {
            if (BlockPlacementUtils.isReplaceable(WorldRenderAccess.getWorld(mc), (class_2338)entry.getKey())) {
               int intValue = getIntegerByBlockPos(this).merge((class_2338)entry.getKey(), 1, (integer, integer2) -> Integer.sum(integer, integer2));
               if (intValue >= 3) {
                  Map longByBlockPos22 = getLongByBlockPos22(this);
                  class_2338 key = (class_2338)entry.getKey();
                  longByBlockPos22.put(key, longValue + 40L);
                  this.integerByBlockPos.remove(entry.getKey());
               }

               iterator.remove();
            } else if (longValue2 >= 20L) {
               this.integerByBlockPos.remove(entry.getKey());
               iterator.remove();
            }
         }
      }

      this.longByBlockPos2.values().removeIf(objectValue -> checkCondition5(longValue, objectValue));
   }

   public static class_638 getClientWorld(ScaffoldModule scaffoldModule) {
      return scaffoldModule.clientWorld;
   }

   public static float getFloatState8(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState8;
   }

   private float[] computeFloatArrayForClientPlayerEntity(class_746 clientPlayerEntity2, PredictedEntityPath predictedEntityPath, float floatValue) {
      float[] floatArray = new float[]{floatValue, this.computeFloat()};
      float[] floatArray2 = floatArray;
      if (getScaffoldPlacement(this) != null) {
         floatArray = new float[]{this.scaffoldPlacement.getYaw(), this.scaffoldPlacement.getPitch2()};
      } else {
         floatArray = null;
      }

      float[] floatArray3 = floatArray;
      if (this.scaffoldMode == ScaffoldMode.GROUND) {
         int intValue;
         label94: {
            if (getBooleanState6(this)) {
               if (!getBooleanState9(this)) {
                  intValue = 1;
                  break label94;
               }
            } else {
               ThreadLocalRandom.current().nextInt(17);
            }

            intValue = 0;
         }

         int intValue2 = intValue;
         if (floatArray3 != null
            && (intValue2 != 0 || this.blockPosSet.contains(getScaffoldPlacement(this).getCell2()))
            && !this.testClientPlayerEntity2(clientPlayerEntity2, floatValue)) {
            this.string2 = intValue2 != 0 ? "pacing takeoff" : "placing before takeoff";
            return floatArray3;
         } else {
            return floatArray2;
         }
      } else {
         double doubleValue2 = getRotationSpeedSetting(this).getValue() * 0.05;
         int intValue3 = predictedEntityPath != null && predictedEntityPath.getLandTick() >= 0 ? predictedEntityPath.getLandTick() : 40;
         if (getScaffoldMode(this) == ScaffoldMode.FORWARD) {
            if (getBlockPosList(this).isEmpty() || floatArray3 == null) {
               this.string2 = this.blockPosList.isEmpty() ? "landing covered" : "no face in reach yet";
               return floatArray2;
            }

            int intValue4 = this.computeInt2();
            float floatState62 = this.floatState6;
            float floatState72 = getFloatState7(this);
            float floatValue2 = floatArray3[0];
            int intValue5 = BlockPlacementUtils.max(floatState62, floatState72, floatValue2, floatArray3[1], doubleValue2) + intValue4;
            float floatValue3 = floatArray3[0];
            floatState72 = floatArray3[1];
            float floatValue4 = floatArray2[0];
            int intValue6 = BlockPlacementUtils.max(floatValue3, floatState72, floatValue4, floatArray2[1], doubleValue2) + intValue4;
            int intValue7 = intValue5 + 1;
            int intValue8 = this.blockPosList.size();
            int intValue9 = this.placeDelaySetting.intValue();
            int intValue10 = BlockPlacementUtils.computeInt(intValue3, intValue7, intValue8, intValue9, intValue6, 1);
            int intValue11;
            if (getTellyStyleSetting(this).equals("Short")) {
               intValue11 = getShortTurnDelaySetting(this).intValue();
            } else {
               intValue11 = getLongTurnDelaySetting(this).intValue();
            }

            int intValue112 = intValue11;
            if (this.intState8 < intValue112 + getIntState4(this) && intValue10 > 0) {
               String string3 = intValue10 < intValue112 - getIntState8(this) ? " (early turn)" : "";
               int intState82 = getIntState8(this);
               setString2(this, "forward " + intState82 + "/" + intValue112 + string3);
               return floatArray2;
            }

            setScaffoldMode(this, ScaffoldMode.TURN);
         }

         if (this.scaffoldMode == ScaffoldMode.RETURN && !getBlockPosList(this).isEmpty() && floatArray3 != null) {
            setScaffoldMode(this, ScaffoldMode.TURN);
         }

         if (this.scaffoldMode == ScaffoldMode.TURN) {
            if (!getBlockPosList(this).isEmpty()) {
               if (floatArray3 != null) {
                  ThreadLocalRandom.current().nextInt(8);
                  if (getScaffoldPlacement(this).getReady2()) {
                     setFloatState5(this, class_3532.method_15363(getScaffoldPlacement(this).getPitch2(), 60.0F, 88.0F));
                  }

                  return floatArray3;
               }

               ThreadLocalRandom.current().nextInt(11);
            }

            if (!getBlockPosList(this).isEmpty()) {
               setString2(this, "no face in reach");
            }

            setScaffoldMode(this, ScaffoldMode.RETURN);
         }

         return floatArray2;
      }
   }

   private static class_243 createVec3d(class_746 clientPlayerEntity2, class_238 box) {
      return new class_243(
         WorldRenderAccess.getX(box.method_1005()),
         WorldRenderAccess.getMinY(box) + (clientPlayerEntity2.method_23320() - clientPlayerEntity2.method_23318()),
         box.method_1005().field_1350
      );
   }

   private boolean testClientPlayerEntity4(class_746 clientPlayerEntity2) {
      String selected = getIceSetting(this).getSelected();
      switch (selected.hashCode()) {
         case -1330760800:
            if (selected.equals("Vertical Motion")) {
               return Math.abs(WorldRenderAccess.getY(clientPlayerEntity2.method_18798())) <= this.iceMotionThresholdSetting.getValue();
            }
            break;
         case 570950790:
            if (selected.equals("Grounded")) {
               return clientPlayerEntity2.method_24828();
            }
      }

      ThreadLocalRandom.current().nextInt(7);
      return false;
   }

   private Double computeDoubleForClientPlayerEntity(class_746 clientPlayerEntity2, class_243 vec3d2, boolean booleanValue) {
      class_638 world15 = WorldRenderAccess.getWorld(mc);
      List boxes22 = BlockPlacementUtils.computePredictedEntityPathForClientPlayerEntity(
            clientPlayerEntity2, world15, vec3d2, booleanValue, false, 0.0F, Double.NaN, 40
         )
         .getBoxes22();
      int intValue = class_3532.method_15357(clientPlayerEntity2.method_23318() - 0.001);

      label35:
      for (int intValue2 = intValue; intValue2 >= intValue - 6; intValue2--) {
         ThreadLocalRandom.current().nextInt(17);

         for (int intValue3 = 1; intValue3 < boxes22.size(); intValue3++) {
            double minY = ((class_238)boxes22.get(intValue3)).field_1322;
            double intValue22 = intValue2;
            if (minY < intValue22 - 1.0E-6) {
               if (intValue3 < 0) {
                  return (double)intValue2;
               }

               class_243 center = ((class_238)boxes22.get(intValue3)).method_1005();
               class_2338 blockPos3 = class_2338.method_49637(center.field_1352, intValue2 - 1, WorldRenderAccess.getZ(center));
               class_638 world3 = WorldRenderAccess.getWorld(mc);
               List list = BlockPlacementUtils.computeListForWorld(world3, blockPos3, 3, objectValue -> this.testBlockPos((class_2338)objectValue), Set.of());
               if (!list.isEmpty()) {
                  if (list.size() + 1 <= intValue3) {
                     return (double)intValue2;
                  }

                  ThreadLocalRandom.current().nextInt(4);
               }
               continue label35;
            }
         }

         return (double)intValue2;
      }

      ThreadLocalRandom.current().nextInt(5);
      return null;
   }

   public static String getLabel(ScaffoldMode scaffoldMode2) {
      return scaffoldMode2.label;
   }

   private class_243 computeVec3dForBox(class_238 box) {
      class_243 center = box.method_1005();
      int intValue = BlockPlacementUtils.floor(this.doubleValue);
      if (BlockPlacementUtils.testWorld(WorldRenderAccess.getWorld(mc), class_2338.method_49637(center.field_1352, intValue, WorldRenderAccess.getZ(center)))) {
         return center;
      }

      class_243 vec3d2 = center;
      double doubleValue52 = Double.MAX_VALUE;
      double[] doubleArray = new double[]{box.field_1323 + 0.001, WorldRenderAccess.getMaxX(box) - 0.001};
      int length = doubleArray.length;
      int intValue2 = 0;

      while (intValue2 < length) {
         double doubleValue3 = doubleArray[intValue2];
         double[] doubleArray2 = new double[]{box.field_1321 + 0.001, 0.0};
         double maxZ = WorldRenderAccess.getMaxZ(box);
         doubleArray2[1] = maxZ - 0.001;

         for (double doubleValue4 : doubleArray2) {
            class_2338 blockPos3 = class_2338.method_49637(doubleValue3, intValue, doubleValue4);
            if (BlockPlacementUtils.testWorld(mc.field_1687, blockPos3)) {
               double x = blockPos3.method_10263();
               class_243 vec3d3 = new class_243(x + 0.5, WorldRenderAccess.getY(center), blockPos3.method_10260() + 0.5);
               double doubleValue5 = vec3d3.method_1025(center);
               if (doubleValue5 < doubleValue52) {
                  doubleValue52 = doubleValue5;
                  vec3d2 = vec3d3;
               }
            }
         }

         intValue2++;
         ThreadLocalRandom.current().nextInt(3);
      }

      return vec3d2;
   }

   private void updateStateForBlockPos(class_2338 blockPos3, boolean booleanValue) {
      if (this.blockPosSet2.contains(blockPos3)) {
         if (booleanValue) {
            this.blockPosSet.add(blockPos3);
         }
      } else {
         class_638 world12 = WorldRenderAccess.getWorld(mc);

         for (class_2338 blockPos4 : BlockPlacementUtils.computeListForWorld(
            world12, blockPos3, 3, objectValue -> this.testBlockPos((class_2338)objectValue), this.blockPosSet2
         )) {
            if (getBlockPosSet2(this).add(blockPos4)) {
               getBlockPosList(this).add(blockPos4);
            }

            if (booleanValue) {
               getBlockPosSet(this).add(blockPos4);
            }
         }
      }
   }

   public static class_2338 getBlockPos2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blockPos2;
   }

   private float[] computeFloatArray() {
      if (this.scaffoldPlacement != null) {
         if (this.scaffoldPlacement.getReady2()) {
            setFloatState5(this, class_3532.method_15363(getScaffoldPlacement(this).getPitch2(), 60.0F, 88.0F));
         }

         return new float[]{this.scaffoldPlacement.getYaw(), getScaffoldPlacement(this).getPitch2()};
      } else {
         float[] floatArray;
         if (this.booleanState3) {
            floatArray = new float[]{this.floatState6, this.floatState7};
            ThreadLocalRandom.current().nextInt(6);
         } else {
            floatArray = null;
         }

         return floatArray;
      }
   }

   public static DoubleSetting getHumanizationSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.humanizationSetting;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState2(false);
      this.updateState15();
   }

   public static void setYaw3(ScaffoldModule scaffoldModule, float yaw32) {
      scaffoldModule.yaw3 = yaw32;
   }

   private int computeInt2() {
      double value = this.smoothingSetting.getValue();
      byte byteValue;
      if (value > 0.0) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      return byteValue + (this.humanizationSetting.getValue() > 0.0 ? 1 : 0);
   }

   public static int getIntState4(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState4;
   }

   @Override
   public void onEnable() {
      this.updateState15();
   }

   public static DoubleSetting getShortTurnDelaySetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.shortTurnDelaySetting;
   }

   public static boolean getBooleanState3(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState3;
   }

   public static float getFloatState2(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState2;
   }

   private void updateStateForPredictedEntityPath2(PredictedEntityPath predictedEntityPath, int intValue, boolean booleanValue) {
      List boxes22 = predictedEntityPath.getBoxes22();
      int intValue2 = BlockPlacementUtils.floor(getDoubleValue(this));
      class_243 center2 = this.computeVec3dForBox((class_238)boxes22.get(0));

      for (int intValue3 = 0; intValue3 <= intValue && intValue3 < boxes22.size(); intValue3++) {
         ThreadLocalRandom.current().nextInt(5);
         class_238 box = (class_238)boxes22.get(intValue3);
         double minY5 = WorldRenderAccess.getMinY(box);
         double doubleValue2 = this.doubleValue;
         if (minY5 < doubleValue2 - 0.001) {
            break;
         }

         class_243 center = box.method_1005();
         if (BlockPlacementUtils.testWorld5(WorldRenderAccess.getWorld(mc), box, getDoubleValue(this))) {
            center2 = this.computeVec3dForBox(box);
         } else {
            for (int[] intArray : BlockPlacementUtils.computeList(
               center2.field_1352, WorldRenderAccess.getZ(center2), WorldRenderAccess.getX(center), WorldRenderAccess.getZ(center)
            )) {
               int intValue4 = intArray[0];
               class_2338 blockPos3 = new class_2338(intValue4, intValue2, intArray[1]);
               if (!BlockPlacementUtils.testWorld(mc.field_1687, blockPos3)) {
                  this.updateStateForBlockPos(blockPos3, booleanValue);
                  int intValue5 = this.blockPosList.size();
                  if (intValue5 >= 10) {
                     return;
                  }
               }
            }

            center2 = center;
         }
      }
   }

   private void updateState11(boolean booleanValue) {
      if (!booleanValue || this.blockPosList.isEmpty()) {
         setBlockPos(this, null);
      } else if (getScaffoldPlacement(this) != null) {
         setBlockPos(this, getScaffoldPlacement(this).getCell2());
         this.blockPos2 = getScaffoldPlacement(this).getSupport2();
         this.direction = this.scaffoldPlacement.getFace();
      } else {
         ThreadLocalRandom.current().nextInt(7);
      }
   }

   @EventHandler(priority = -50)
   private void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         class_746 player = mc.field_1724;
         if (this.clientPlayerEntity != null && (player != this.clientPlayerEntity || WorldRenderAccess.getWorld(mc) != this.clientWorld)) {
            this.updateState2(false);
            this.updateState15();
         }

         int intValue3 = getIntState(this);
         this.intState = intValue3 + 1;
         if (player.method_5805()
            && !player.method_7325()
            && !player.method_31549().field_7479
            && !player.method_5765()
            && WorldRenderAccess.getCurrentScreen(mc) == null) {
            long currentTick22 = ActionSchedulers.getCurrentTick22();
            if (!getBooleanState2(this)) {
               setFloatState6(this, player.method_36454());
               setFloatState7(this, player.method_36455());
            }

            long longState6 = this.longState;
            if (longState6 != Long.MIN_VALUE && getLongState(this) < currentTick22) {
               this.longState = Long.MIN_VALUE;
            }

            this.updateState10(currentTick22);
            int intState32 = this.computeIntForClientPlayerEntity(player);
            if (intState32 < 0) {
               this.updateState3("no usable blocks");
               return;
            }

            ThreadLocalRandom.current().nextInt(11);
            class_1799 stack = player.method_31548().method_5438(intState32);
            this.updateStateForClientPlayerEntity4(player);
            this.updateStateForClientPlayerEntity6(player);
            int intValue5 = computeInt(WorldRenderAccess.getOptions(mc).field_1894.method_1434(), WorldRenderAccess.getOptions(mc).field_1881.method_1434());
            int intValue6 = computeInt(
               WorldRenderAccess.getLeftKey(mc.field_1690).method_1434(), WorldRenderAccess.getRightKey(WorldRenderAccess.getOptions(mc)).method_1434()
            );
            int intValue7 = intValue5 == 0 && intValue6 == 0 ? 0 : 1;
            float floatValue = this.computeFloatForClientPlayerEntity(player);
            float floatValue2 = MovementInputOverride.computeFloat(floatValue, intValue5, intValue6);
            class_243 vec3d2 = BlockPlacementUtils.computeVec3d(floatValue, intValue5, intValue6);
            boolean onGround = player.method_24828();
            if (onGround) {
               ThreadLocalRandom.current().nextInt(9);
               this.x4 = player.method_23317();
               this.z2 = player.method_23321();
            } else {
               ThreadLocalRandom.current().nextInt(14);
            }

            float yaw = player.method_36454();
            int[] intArray;
            if (intValue7 != 0 && getMovementFixSetting(this).getValue() && RotationManager.computeVec3d(this) != null) {
               intArray = MovementInputOverride.computeIntArray(floatValue, intValue5, intValue6, yaw);
            } else {
               intArray = new int[]{intValue5, intValue6};
            }

            int[] intArray2 = intArray;
            class_243 vec3d3 = BlockPlacementUtils.computeVec3d(yaw, intArray2[0], intArray2[1]);
            int intValue;
            if (player.method_5624() && intArray2[0] > 0) {
               intValue = 1;
            } else {
               intValue = 0;
            }

            int intValue4 = intValue;
            this.updateStateForClientPlayerEntity2(player, onGround, intValue7 != 0, vec3d3, intValue4 != 0);
            boolean pressed = WorldRenderAccess.getJumpKey(mc.field_1690).method_1434();
            this.updateState9(floatValue2, intValue7 != 0, onGround, currentTick22);
            int intValue9 = this.equals2() && intValue7 != 0 && (!this.tellyOnlyHoldingJumpSetting.getValue() || pressed) && !getBooleanState8(this) ? 1 : 0;
            this.updateStateForClientPlayerEntity(player, intValue9 != 0, onGround);
            class_243 vec3d4 = this.computeVec3dForClientPlayerEntity(player);
            getBlockPosList(this).clear();
            getBlockPosSet2(this).clear();
            this.blockPosSet.clear();
            setScaffoldPlacement(this, null);
            setBooleanState6(this, false);
            this.booleanState9 = true;
            PredictedEntityPath predictedEntityPath = null;
            if (intValue9 != 0 && getScaffoldMode(this) != ScaffoldMode.GROUND) {
               predictedEntityPath = BlockPlacementUtils.computePredictedEntityPathForClientPlayerEntity(
                  player, mc.field_1687, vec3d3, intValue4 != 0, false, 0.0F, getDoubleValue(this), 40
               );
               this.updateStateForPredictedEntityPath(predictedEntityPath, floatValue2);
            }

            PredictedEntityPath predictedEntityPath2;
            if (predictedEntityPath != null) {
               predictedEntityPath2 = predictedEntityPath;
            } else {
               class_638 world = WorldRenderAccess.getWorld(mc);
               double doubleValue3 = getDoubleValue(this);
               predictedEntityPath2 = BlockPlacementUtils.computePredictedEntityPathForClientPlayerEntity(
                  player, world, vec3d3, intValue4 != 0, false, 0.0F, doubleValue3, 7
               );
            }

            PredictedEntityPath predictedEntityPath22 = predictedEntityPath2;
            if (predictedEntityPath == null) {
               this.updateStateForPredictedEntityPath2(predictedEntityPath22, 3, true);
               this.updateStateForPredictedEntityPath2(predictedEntityPath22, 7, false);
            } else {
               getBlockPosSet(this).addAll(this.blockPosList);
            }

            if (intValue9 != 0 && this.scaffoldMode == ScaffoldMode.GROUND && intValue7 != 0) {
               class_638 world2 = mc.field_1687;
               double doubleValue5 = getDoubleValue(this);
               PredictedEntityPath predictedEntityPath4 = BlockPlacementUtils.computePredictedEntityPathForClientPlayerEntity(
                  player, world2, vec3d2, true, true, floatValue2, doubleValue5, 40
               );
               setBooleanState6(this, this.testPredictedEntityPath(predictedEntityPath4));
               this.booleanState9 = !getBooleanState6(this) || this.testClientPlayerEntity(player, predictedEntityPath4, floatValue2, currentTick22);
            }

            int byteValue3;
            if (intValue9 == 0) {
               byteValue3 = !this.blockPosList.isEmpty() ? 1 : 0;
            } else if (this.scaffoldMode == ScaffoldMode.GROUND) {
               byte byteValue;
               if (!getBooleanState6(this) && this.blockPosSet.isEmpty()) {
                  byteValue = 0;
               } else {
                  byteValue = 1;
                  ThreadLocalRandom.current().nextInt(9);
               }

               byteValue3 = byteValue;
            } else {
               byteValue3 = !getBooleanState5(this) && getBlockPosList(this).isEmpty() ? 0 : 1;
            }

            setIntState2(this, byteValue3 != 0 ? 0 : this.intState2 + 1);
            int intValue2;
            if (byteValue3 != 0 || this.booleanState3 && getIntState2(this) <= 3) {
               intValue2 = 1;
            } else {
               intValue2 = 0;
            }

            int intValue22 = intValue2;
            longState6 = 1251755345L;
            intValue3 = 1251755345;
            byte byteValue2 = 0;
            if (intValue22 != 0
               && InventoryUtils.computeInt() != intState32
               && WorldRenderAccess.getInteractionManager(mc) != null
               && CombatTickBudget.checkCondition2()) {
               this.updateState12(intState32);
               longState6 = 100160797L;
               byteValue2 = 1;
            }

            int intValue12 = getBooleanState7(this)
                  && this.floatState > 2.0F
                  && !Float.isNaN(getFloatState2(this))
                  && Math.abs(this.floatState - this.floatState2) < 0.001F
               ? 1
               : 0;
            this.string2 = "";
            if (intValue22 != 0 && !this.blockPosList.isEmpty()) {
               if (intValue12 != 0) {
                  this.string2 = "varying the turn";
               } else {
                  this.updateStateForClientPlayerEntity3(player, intState32, vec3d4, currentTick22, byteValue2 != 0);
               }
            }

            class_243 vec3d5 = createVec3d(player, predictedEntityPath22.get(1));
            float floatValue3 = intValue7 != 0 && getMovementFixSetting(this).getValue() ? floatValue2 : Float.NaN;
            if (intValue22 != 0 && !this.blockPosList.isEmpty()) {
               this.scaffoldPlacement = this.computeScaffoldPlacementForClientPlayerEntity(player, vec3d5, stack, floatValue3);
            }

            if (this.string2.isEmpty()) {
               String string22;
               if (intValue22 == 0) {
                  string22 = "no gap ahead";
               } else if (getBlockPosList(this).isEmpty()) {
                  string22 = "footing ok";
               } else if (this.scaffoldPlacement == null) {
                  string22 = "no face to place against";
               } else if (getScaffoldPlacement(this).getReady2()) {
                  ThreadLocalRandom.current().nextInt(12);
                  string22 = "aim set";
               } else {
                  string22 = "turning to the face";
               }

               setString2(this, string22);
            }

            double doubleValue2 = getHumanizationSetting(this).getValue() / 100.0;
            if (!this.blockPosSet.isEmpty()) {
               this.intState5 = 0;
            } else if (intValue22 != 0 && !this.booleanState4 && !getBooleanState3(this) && doubleValue2 > 0.0) {
               double doubleValue4 = this.humanizedRandom.computeLong3(40.0, 40.0 + 200.0 * doubleValue2);
               setIntState5(this, (int)Math.round(doubleValue4 / 50.0));
            }

            setBooleanState4(this, intValue22 != 0);
            float[] floatArray = null;
            if (intValue22 != 0 && getIntState5(this) > 0) {
               intValue3 = getIntState5(this);
               setIntState5(this, intValue3 - 1);
               this.string2 = "reacting";
            } else if (intValue22 != 0) {
               floatArray = intValue9 != 0 ? this.computeFloatArrayForClientPlayerEntity(player, predictedEntityPath, floatValue2) : this.computeFloatArray();
            }

            if (floatArray != null) {
               class_2338 blockPos3 = getScaffoldPlacement(this) != null && getScaffoldPlacement(this).getReady2() ? this.scaffoldPlacement.getCell2() : null;
               BiPredicate biPredicate = (objectValue, objectValue2) -> this.testBlockPos2(
                  blockPos3, player, vec3d5, stack, (Float)objectValue, (Float)objectValue2
               );
               float floatValue4 = floatArray[0];
               this.updateStateForClientPlayerEntity7(
                  player,
                  floatValue4,
                  floatArray[1],
                  getScaffoldPlacement(this) != null && this.blockPosSet.contains(getScaffoldPlacement(this).getCell2()),
                  intValue12 != 0,
                  biPredicate
               );
            } else if (this.booleanState3 && (intValue22 == 0 || getIntState5(this) <= 0)) {
               this.updateState13();
            }

            this.updateState11(intValue22 != 0);
            this.updateStateForClientPlayerEntity8(player, intValue9 != 0, onGround, intValue7 != 0, floatValue2, vec3d2, intValue22 != 0);
            return;
         }

         this.updateState3("paused");
      }
   }

   private void updateStateForVec3d(long longState42, int intValue, class_243 vec3d2, class_238 box, class_2338 blockPos3) {
      class_746 player = mc.field_1724;
      if (this.isEnabled()) {
         ThreadLocalRandom.current().nextInt(10);
         if (player != null && player == this.clientPlayerEntity && mc.field_1687 == getClientWorld(this) && ActionSchedulers.getCurrentTick22() == longState42
            )
          {
            if (WorldRenderAccess.getCurrentScreen(mc) == null) {
               if (mc.field_1761 != null
                  && player.method_5805()
                  && !player.method_6115()
                  && InventoryUtils.computeInt() == intValue
                  && RotationManager.computeVec3d(this) != null
                  && CombatTickBudget.checkCondition4()) {
                  if (box.method_991(player.method_5829()).method_994(new class_238(blockPos3))) {
                     setString2(this, "next tick (cell in this tick's motion)");
                     return;
                  }

                  BlockHitTarget blockHitTarget = this.computeBlockHitTargetForClientPlayerEntity(player, vec3d2, player.method_6047());
                  if (blockHitTarget != null && blockHitTarget.getCell().equals(blockPos3)) {
                     this.updateStateForClientPlayerEntity5(player, blockHitTarget, longState42);
                     return;
                  }

                  return;
               }
            } else {
               ThreadLocalRandom.current().nextInt(5);
            }
         }
      }
   }

   private static class_243 computeVec3dForVec3d(class_243 vec3d2) {
      return vec3d2;
   }

   public static void setIntState3(ScaffoldModule scaffoldModule, int intState32) {
      scaffoldModule.intState3 = intState32;
   }

   private void updateStateForClientPlayerEntity6(class_746 clientPlayerEntity2) {
      if (getRotationSetting(this).equals("Legit")) {
         if (this.booleanState3 && !Float.isNaN(this.yaw2)) {
            this.yaw3 = this.yaw3 + RotationMath.wrapDegrees(getYaw2(this), clientPlayerEntity2.method_36454());
            return;
         }

         this.yaw3 = clientPlayerEntity2.method_36454();
      }
   }

   public static Map<class_2338, Long> getLongByBlockPos22(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longByBlockPos2;
   }

   public static BooleanSetting getDiagonalTellySetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.diagonalTellySetting;
   }

   public static long getLongState(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longState;
   }

   public static DoubleSetting getLowStockSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.lowStockSetting;
   }

   public static void setClientPlayerEntity(ScaffoldModule scaffoldModule, class_746 clientPlayerEntity2) {
      scaffoldModule.clientPlayerEntity = clientPlayerEntity2;
   }

   private static boolean checkCondition5(long longValue, Long objectValue) {
      byte byteValue;
      if (objectValue <= longValue) {
         byteValue = 1;
      } else {
         byteValue = 0;
         ThreadLocalRandom.current().nextInt(17);
         ThreadLocalRandom.current().nextInt(12);
      }

      return byteValue != 0;
   }

   public static void setFloatState4(ScaffoldModule scaffoldModule, float floatState42) {
      scaffoldModule.floatState4 = floatState42;
   }

   public static void setFloatState6(ScaffoldModule scaffoldModule, float floatState62) {
      scaffoldModule.floatState6 = floatState62;
   }

   public static void setIntState2(ScaffoldModule scaffoldModule, int intState22) {
      scaffoldModule.intState2 = intState22;
   }

   private float computeFloatForClientPlayerEntity(class_746 clientPlayerEntity2) {
      if (this.rotationSetting.equals("Silent")) {
         float yaw;
         if (RotationManager.computeVec3d(this) != null) {
            yaw = RotationManager.computeFloat6();
         } else {
            ThreadLocalRandom.current().nextInt(3);
            yaw = clientPlayerEntity2.method_36454();
         }

         return yaw;
      } else {
         return this.yaw3;
      }
   }

   public static String getString(ScaffoldModule scaffoldModule) {
      return scaffoldModule.string;
   }

   @Override
   public float getFloatConstant2() {
      return 92.0F;
   }

   public static Set<String> getStringSet(ScaffoldModule scaffoldModule) {
      return scaffoldModule.stringSet;
   }

   @Override
   public void updateState() {
      HudLayout hudLayout2 = getHudLayout(this);
      hudLayout2.setAlignmentAndInsets(HudHorizontalAlignment.CENTRE, HudVerticalAlignment.BOTTOM, 0.0F, 64.0F);
   }

   public static BooleanSetting getSilentItemDisplaySetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.silentItemDisplaySetting;
   }

   public static boolean getBooleanState5(ScaffoldModule scaffoldModule) {
      return scaffoldModule.booleanState5;
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      label14:
      if (getBooleanState2(this)) {
         if (after.yaw() == this.floatState6) {
            ThreadLocalRandom.current().nextInt(8);
            if (after.pitch() == getFloatState7(this)) {
               break label14;
            }
         }

         this.floatState = Math.abs(after.yaw() - this.floatState6);
         setBooleanState7(this, true);
      }

      this.booleanState2 = true;
      this.floatState6 = after.yaw();
      this.floatState7 = after.pitch();
      this.vec3d = after.sentEye();
   }

   public static class_243 getVec3d(ScaffoldModule scaffoldModule) {
      return scaffoldModule.vec3d;
   }

   @Override
   public float getFloatConstant() {
      return 30.0F;
   }

   public static class_746 getClientPlayerEntity(ScaffoldModule scaffoldModule) {
      return scaffoldModule.clientPlayerEntity;
   }

   private boolean testBlockPos2(
      class_2338 blockPos3, class_746 clientPlayerEntity2, class_243 vec3d2, class_1799 itemStack, Float objectValue, Float objectValue2
   ) {
      return blockPos3 == null || this.testClientPlayerEntity6(clientPlayerEntity2, vec3d2, itemStack, objectValue, objectValue2, blockPos3);
   }

   public static int getIntState6(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState6;
   }

   private void updateStateForClientPlayerEntity7(
      class_746 clientPlayerEntity2, float floatValue, float floatValue2, boolean booleanValue, boolean booleanValue2, BiPredicate biPredicate
   ) {
      float floatValue3 = RotationMath.wrapDegrees(this.floatState6, floatValue);
      float floatValue4 = floatValue2 - this.floatState7;
      double doubleValue2 = Math.hypot(floatValue3, floatValue4);
      double value;
      if (booleanValue) {
         value = 0.0;
      } else {
         value = this.humanizationSetting.getValue() / 100.0;
         ThreadLocalRandom.current().nextInt(4);
      }

      double value3 = value;
      double doubleValue3 = Math.hypot(getFloatState3(this), getFloatState4(this));
      double doubleValue52 = 1.0;
      if (!booleanValue) {
         value = this.smoothingSetting.getValue();
         if (value > 0.0) {
            double value2 = getSmoothingSetting(this).getValue();
            HumanizedRandom humanizedRandom2 = this.humanizedRandom;
            double doubleValue5 = 1.0 - value2 * humanizedRandom2.computeDouble4(0.82, 1.0, 0.05);
            if (doubleValue2 * (1.0 - doubleValue5) > 15.0) {
               doubleValue52 = doubleValue5;
            }
         }
      }

      if (value3 > 0.0 && doubleValue2 > 0.001) {
         double doubleValue6 = Math.max(doubleValue3 * 2.6, 30.0 + (1.0 - value3) * 60.0);
         doubleValue52 = Math.min(doubleValue52, doubleValue6 / doubleValue2);
      }

      float floatState32 = (float)(floatValue3 * doubleValue52);
      float floatState42 = (float)(floatValue4 * doubleValue52);
      if (value3 > 0.0) {
         if (doubleValue2 > 30.0 && doubleValue3 < 1.0) {
            this.floatState8 = this.humanizedRandom.checkCondition(0.5) ? 1.0F : -1.0F;
         }

         value = doubleValue2 * (1.0 - doubleValue52);
         if (value > 4.0) {
            double floatState82 = getFloatState8(this);
            floatState42 += (float)(floatState82 * Math.min(3.0, Math.abs(floatState32) * 0.05) * value3);
         } else if (doubleValue2 < 0.5) {
            double doubleValue7 = System.currentTimeMillis() / 1000.0;
            float floatValue7 = (float)(getHumanizedRandom(this).sample(doubleValue7 * 1.3) * 0.35 * value3);
            float floatValue8 = (float)(getHumanizedRandom(this).sample(doubleValue7 * 1.7 + 40.0) * 0.35 * 0.7 * value3);
            if (biPredicate.test(getFloatState6(this) + floatState32 + floatValue7, this.floatState7 + floatState42 + floatValue8)) {
               floatState32 += floatValue7;
               floatState42 += floatValue8;
            }
         }
      }

      setFloatState3(this, floatState32);
      setFloatState4(this, floatState42);
      floatState32 += this.floatState6;
      floatState42 = RotationMath.clamp(this.floatState7 + floatState42);
      if (booleanValue2 && Math.abs(floatState32 - this.floatState6) < 0.01F && Math.abs(floatState42 - getFloatState7(this)) < 0.01F) {
         float floatValue9 = RotationMath.computeFloat2((Double)mc.field_1690.method_42495().method_41753());
         HumanizedRandom humanizedRandom3 = getHumanizedRandom(this);
         floatState32 += humanizedRandom3.checkCondition(0.5) ? floatValue9 : -floatValue9;
      }

      class_243 eyePos = clientPlayerEntity2.method_33571();
      class_243 vec3d2 = RotationMath.computeVec3d(floatState32, floatState42);
      class_243 vec3d3 = eyePos.method_1019(vec3d2.method_1021(8.0));
      ActionPriority high = ActionPriority.HIGH;
      Supplier supplier = () -> computeVec3dForVec3d(vec3d3);
      RotationProfile rotationProfile = RotationProfile.createRotationProfile()
         .withMaxRotationSpeed(getRotationSpeedSetting(this).getValue())
         .withSilentAim(getRotationSetting(this).equals("Silent"));
      RotationProfile rotationProfile2 = rotationProfile.computeRotationProfile7(true);
      RotationProfile rotationProfile3 = rotationProfile2.computeRotationProfile4(0.0);
      RotationManager.updateStateForActionPriority(this, high, supplier, rotationProfile3.computeRotationProfile3(0.0).computeRotationProfile9(0L));
      setBooleanState3(this, RotationManager.computeVec3d(this) != null && !RotationManager.checkCondition());
      if (getBooleanState3(this)) {
         RotationManager.updateState11(this, getFloatState6(this), this.floatState7);
         this.yaw2 = clientPlayerEntity2.method_36454();
      }
   }

   private static void updateStateForBox(class_238 box, Color color, float thickness) {
      double[] doubleArray = new double[]{WorldRenderAccess.getMinX(box), WorldRenderAccess.getMaxX(box)};
      double[] doubleArray2 = new double[]{box.field_1322, WorldRenderAccess.getMaxY(box)};
      double[] doubleArray22 = doubleArray2;
      doubleArray2 = new double[]{box.field_1321, box.field_1324};
      double[] doubleArray23 = doubleArray2;
      class_243[] vec3dArray = new class_243[8];
      int intValue = 0;

      do {
         double doubleValue2 = doubleArray[(1 | ~intValue) - ~intValue];
         int intValue2 = intValue >> 1;
         vec3dArray[intValue] = ProjectionMatrices.computeVec3dForVec3d(
            new class_243(doubleValue2, doubleArray22[intValue2 & 1], doubleArray23[intValue >> 2 & 1])
         );
      } while (++intValue < 8);

      int[][] intArrayArray = new int[12][];
      int[] intArray = new int[]{0, 1};
      intArrayArray[0] = intArray;
      int[] intArray2 = new int[]{2, 3};
      intArrayArray[1] = intArray2;
      int[] intArray3 = new int[]{4, 0};
      intArray3[1] = 5;
      intArrayArray[2] = intArray3;
      int[] intArray4 = new int[]{6, 7};
      intArrayArray[3] = intArray4;
      int[] intArray5 = new int[]{0, 0};
      intArray5[1] = 2;
      intArrayArray[4] = intArray5;
      intArrayArray[5] = new int[]{1, 3};
      int[] intArray6 = new int[]{4, 6};
      intArrayArray[6] = intArray6;
      int[] intArray7 = new int[]{5, 7};
      intArrayArray[7] = intArray7;
      int[] intArray8 = new int[]{0, 4};
      intArrayArray[8] = intArray8;
      int[] intArray9 = new int[]{1, 5};
      intArrayArray[9] = intArray9;
      int[] intArray10 = new int[]{2, 6};
      intArrayArray[10] = intArray10;
      int[] intArray11 = new int[]{3, 7};
      intArrayArray[11] = intArray11;
      int[][] intArrayArray2 = intArrayArray;
      int[][] intArrayArray22 = intArrayArray2;
      int length = intArrayArray2.length;

      for (int intValue3 = 0; intValue3 < length; intValue3++) {
         int[] intArray12 = intArrayArray22[intValue3];
         class_243 vec3d2 = vec3dArray[intArray12[0]];
         class_243 vec3d3 = vec3dArray[intArray12[1]];
         if (testVec3d(vec3d2)) {
            if (!testVec3d(vec3d3)) {
               ThreadLocalRandom.current().nextInt(7);
            } else {
               HudBloomRenderer.drawLine(
                  (float)vec3d2.field_1352,
                  (float)WorldRenderAccess.getY(vec3d2),
                  (float)WorldRenderAccess.getX(vec3d3),
                  (float)WorldRenderAccess.getY(vec3d3),
                  thickness,
                  color
               );
            }
         }
      }
   }

   private void updateState12(int intState32) {
      InventoryUtils.updateState3(intState32);
      ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
      CombatTickBudget.setBooleanState222();
      this.intState3 = intState32;
      if (this.booleanState) {
         HotbarSwapCoordinator.updateState3(this, intState32);
      }
   }

   public static DoubleSetting getSmoothingSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.smoothingSetting;
   }

   private Boolean equals() {
      return getIceSetting(this).equals("Vertical Motion");
   }

   public static Map<class_2338, Integer> getIntegerByBlockPos(ScaffoldModule scaffoldModule) {
      return scaffoldModule.integerByBlockPos;
   }

   private boolean testClientPlayerEntity5(class_746 clientPlayerEntity2) {
      class_238 boundingBox = clientPlayerEntity2.method_5829();
      int amplifier;
      if (clientPlayerEntity2.method_6059(class_1294.field_5913)) {
         amplifier = clientPlayerEntity2.method_6112(WorldRenderAccess.getJUMP_BOOST()).method_5578();
         amplifier++;
      } else {
         amplifier = 0;
      }

      double doubleValue2 = 1.25 + 0.1 * amplifier;
      return !mc.field_1687
         .method_8587(
            clientPlayerEntity2,
            new class_238(
               WorldRenderAccess.getMinX(boundingBox),
               WorldRenderAccess.getMaxY(boundingBox),
               boundingBox.field_1321,
               WorldRenderAccess.getMaxX(boundingBox),
               boundingBox.field_1325 + doubleValue2,
               WorldRenderAccess.getMaxZ(boundingBox)
            )
         );
   }

   public static long getLongState3(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longState3;
   }

   private Boolean computeBoolean() {
      return this.equals2() && getTellyStyleSetting(this).equals("Long") ? true : false;
   }

   private void updateStateForThemeSnapshot(ThemeSnapshot themeSnapshot) {
      int intValue = this.computeIntForClientPlayerEntity2(mc.field_1724);
      String text = String.valueOf(intValue);
      String label;
      if (intValue == 1) {
         ThreadLocalRandom.current().nextInt(10);
         label = "block";
      } else {
         label = "blocks";
      }

      String label2 = label;
      if (this.diagnosticsSetting.getValue()) {
         label = getLabel(getScaffoldMode(this));
         String string5;
         if (getString2(this).isEmpty()) {
            string5 = "";
         } else {
            String string22 = this.string2;
            string5 = " - " + string22;
         }

         String string52 = string5;
         String label3 = label;
         label = label3 + string52;
      } else {
         label = null;
      }

      String label4 = label;
      float floatValue = HudBloomRenderer.measureText(text, 12.0F, FontFace.SEMIBOLD);
      float floatValue2 = HudBloomRenderer.measureText(label2, 10.0F, FontFace.MEDIUM);
      float floatValue3;
      if (label4 == null) {
         floatValue3 = 0.0F;
      } else {
         floatValue3 = HudBloomRenderer.measureText(label4, 8.0F, FontFace.MEDIUM);
      }

      float floatValue32 = floatValue3;
      float floatValue5 = Math.max(floatValue + 4.0F + floatValue2, floatValue32);
      float width = floatValue5 + 10.0F;
      float floatValue6 = HudBloomRenderer.measureFontHeight(12.0F, FontFace.SEMIBOLD);
      float height = floatValue6 + 10.0F + (label4 == null ? 0.0F : HudBloomRenderer.measureFontHeight(8.0F, FontFace.MEDIUM) + 2.0F);
      this.updateState4(width, height);
      float x3 = this.hudLayout.getX();
      float y3 = getHudLayout(this).getY();
      LegacyUiTheme.updateStateForThemeSnapshot(x3, y3, width, height, 180, false, true, false, false, themeSnapshot);
      int intValue2 = getLowStockSetting(this).intValue();
      Color color;
      if (intValue <= 0) {
         color = new Color(255, 70, 70);
      } else if (intValue < intValue2) {
         color = new Color(255, 90, 80);
      } else {
         float floatValue7 = (float)intValue / (intValue2 * 4);
         color = LegacyUiTheme.computeColorForThemeSnapshot(themeSnapshot, class_3532.method_15363(floatValue7, 0.0F, 1.0F));
      }

      Color color2 = color;
      HudBloomRenderer.drawText(text, x3 + 5.0F, y3 + 5.0F, 12.0F, color2, FontFace.SEMIBOLD);
      float x = x3 + 5.0F + floatValue + 4.0F;
      float y = y3 + 5.0F + 1.5F;
      HudBloomRenderer.drawText(label2, x, y, 10.0F, LegacyUiTheme.createColor(Color.WHITE, 0.824F), FontFace.MEDIUM);
      if (label4 != null) {
         ThreadLocalRandom.current().nextInt(4);
         float x2 = x3 + 5.0F;
         float floatValue8 = y3 + 5.0F + floatValue6;
         float y2 = floatValue8 + 2.0F;
         Color white = WorldRenderAccess.getWHITE();
         HudBloomRenderer.drawText(label4, x2, y2, 8.0F, LegacyUiTheme.createColor(white, 0.667F), FontFace.MEDIUM);
      }
   }

   private void updateState13() {
      setFloatState4(this, 0.0F);
      this.floatState3 = 0.0F;
      RotationManager.updateState9(this);
      setBooleanState3(this, false);
      setYaw2(this, Float.NaN);
   }

   private int computeIntForClientPlayerEntity2(class_746 clientPlayerEntity2) {
      int intValue = 0;

      for (int intValue2 = 0; intValue2 < 9; intValue2++) {
         class_1799 stack = clientPlayerEntity2.method_31548().method_5438(intValue2);
         if (this.testItemStack(stack)) {
            intValue += stack.method_7947();
         }
      }

      return intValue;
   }

   public static float getFloatState5(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState5;
   }

   public static int getIntState72(ScaffoldModule scaffoldModule) {
      return scaffoldModule.intState7;
   }

   private static boolean testVec3d(class_243 vec3d2) {
      return vec3d2 != null
         && Double.isFinite(WorldRenderAccess.getX(vec3d2))
         && Double.isFinite(vec3d2.field_1351)
         && vec3d2.field_1350 >= 0.0
         && WorldRenderAccess.getZ(vec3d2) < 1.0;
   }

   private void updateState14(long longValue) {
      if (this.longState == longValue) {
         this.longState = Long.MIN_VALUE;
      }
   }

   private Boolean valueOf() {
      return !getBlocksSetting(this).equals("Safe");
   }

   public static DoubleSetting getLongTurnDelaySetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.longTurnDelaySetting;
   }

   private void updateState15() {
      setClientPlayerEntity(this, null);
      setClientWorld(this, null);
      this.intState6 = this.intState3 = -1;
      this.booleanState = false;
      this.doubleValue = null;
      setScaffoldMode(this, ScaffoldMode.NORMAL);
      setIntState8(this, 0);
      setBooleanState5(this, false);
      setBooleanState6(this, false);
      setBooleanState8(this, false);
      this.longState2 = Long.MIN_VALUE;
      setFloatState5(this, 80.0F);
      this.booleanState3 = false;
      this.yaw2 = Float.NaN;
      this.intState2 = 0;
      this.blockPosList.clear();
      getBlockPosSet2(this).clear();
      this.blockPosSet.clear();
      this.scaffoldPlacement = null;
      setBlockPos(this, this.blockPos2 = null);
      this.direction = null;
      this.booleanState2 = false;
      setVec3d(this, null);
      this.booleanState7 = false;
      this.floatState2 = Float.NaN;
      this.longState4 = this.longState = Long.MIN_VALUE;
      getLongArrayDeque(this).clear();
      this.longState5 = this.humanizedRandom.computeLong2(0L, Long.MAX_VALUE);
      this.floatState3 = this.floatState4 = 0.0F;
      this.intState5 = 0;
      setBooleanState4(this, false);
      setIntState4(this, 0);
      setLongState3(this, Long.MIN_VALUE);
      this.intState7 = Integer.MIN_VALUE;
      this.longByBlockPos.clear();
      this.integerByBlockPos.clear();
      this.longByBlockPos2.clear();
      this.string2 = "";
   }

   private boolean equals2() {
      return this.modeSetting.equals("Telly");
   }

   public static ChoiceSetting getBlocksSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.blocksSetting;
   }

   public static class_2350 getDirection(ScaffoldModule scaffoldModule) {
      return scaffoldModule.direction;
   }

   private void updateStateForClientPlayerEntity8(
      class_746 clientPlayerEntity2,
      boolean booleanValue4,
      boolean booleanValue5,
      boolean booleanValue6,
      float floatValue,
      class_243 vec3d2,
      boolean booleanValue7
   ) {
      Boolean booleanValue = null;
      int intValue2 = 0;
      if (this.booleanState8 && booleanValue5 && booleanValue6 && booleanValue7) {
         booleanValue = WorldRenderAccess.getFALSE();
         if (getString2(this).isEmpty() || getString2(this).equals("aim set")) {
            this.string2 = "diagonal: sprint bridging";
         }
      }

      if (booleanValue4 && this.scaffoldMode == ScaffoldMode.GROUND && booleanValue7) {
         byte byteValue;
         if (Math.abs(RotationMath.wrapDegrees(clientPlayerEntity2.method_36454(), floatValue)) <= 12.0F) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue2 = byteValue;
         int intValue;
         if (byteValue2 != 0
            && booleanValue5
            && booleanValue6
            && this.booleanState6
            && this.booleanState9
            && !this.testClientPlayerEntity5(clientPlayerEntity2)
            && !this.testClientPlayerEntity3(clientPlayerEntity2)) {
            intValue = 1;
         } else {
            intValue = 0;
         }

         int intValue3 = intValue;
         if (getAutoJumpSetting(this).getValue()) {
            booleanValue = intValue3 != 0;
         } else if (mc.field_1690.field_1903.method_1434()) {
            booleanValue = intValue3 != 0 ? null : Boolean.FALSE;
         }

         intValue2 = intValue3 != 0 && this.checkCondition6() ? 1 : 0;
         if (intValue3 == 0 && getBooleanState6(this)) {
            this.string2 = !this.booleanState9 ? "pacing takeoff" : (byteValue2 != 0 ? getString2(this) : "aligning takeoff");
         }
      }

      Boolean booleanValue3 = null;
      if (getEdgeSneakSetting(this).getValue()) {
         if (booleanValue5) {
            if (booleanValue6 && intValue2 == 0 && (!booleanValue4 || getScaffoldMode(this) == ScaffoldMode.GROUND)) {
               double value = this.edgeDistanceSetting.getValue();
               class_238 box = clientPlayerEntity2.method_5829().method_989(vec3d2.field_1352 * value, 0.0, vec3d2.field_1350 * value);
               if (!BlockPlacementUtils.testWorld5(WorldRenderAccess.getWorld(mc), box, getDoubleValue(this))) {
                  setIntState7(this, getIntState(this) + this.sneakReleaseSetting.intValue());
               }

               if (getIntState(this) <= getIntState72(this)) {
                  booleanValue3 = Boolean.TRUE;
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(17);
         }
      }

      if (intValue2 != 0) {
         booleanValue3 = Boolean.FALSE;
      }

      Boolean booleanValue2 = null;
      if (booleanValue7) {
         Boolean objectValue;
         label108: {
            String selected = getSprintSetting(this).getSelected();
            switch (selected.hashCode()) {
               case 79183:
                  if (selected.equals("Off")) {
                     objectValue = Boolean.FALSE;
                     break label108;
                  }
                  break;
               case 2052559:
                  if (selected.equals("Auto")) {
                     objectValue = WorldRenderAccess.getTRUE();
                     break label108;
                  }
            }

            objectValue = null;
         }

         booleanValue2 = objectValue;
         if (this.sprintSetting.equals("Off") && clientPlayerEntity2.method_5624()) {
            clientPlayerEntity2.method_5728(false);
         }
      }

      Float objectValue2 = null;
      if (getMovementFixSetting(this).getValue() && RotationManager.computeVec3d(this) != null) {
         objectValue2 = this.rotationSetting.equals("Silent") ? RotationManager.computeFloat6() : getYaw3(this);
      }

      MovementInputOverride.checkCondition2(this, booleanValue, booleanValue3, booleanValue2, objectValue2);
   }

   public static void setIntState6(ScaffoldModule scaffoldModule, int intState62) {
      scaffoldModule.intState6 = intState62;
   }

   private static String toString(class_1799 itemStack) {
      return class_7923.field_41178.method_10221(itemStack.method_7909()).toString();
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (this.isWorldUnavailable()) {
         ThreadLocalRandom.current().nextInt(3);
      } else if (WorldRenderAccess.getCurrentScreen(mc) == null || WorldRenderAccess.getCurrentScreen(mc) instanceof class_408) {
         byte byteValue;
         if (getBlockCounterSetting(this).getValue() && !GlCapabilities.checkCondition3()) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue2;
         label82: {
            byteValue2 = byteValue;
            if (this.placementPreviewSetting.getValue()) {
               if (this.blockPos != null && !GlCapabilities.checkCondition5()) {
                  byteValue = 1;
                  break label82;
               }
            } else {
               byteValue = 25;
               ThreadLocalRandom.current().nextInt(17);
            }

            byteValue = 0;
         }

         byte byteValue3 = byteValue;
         if (byteValue2 != 0 || byteValue3 != 0) {
            ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
            UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForRender2DEvent(render2DEvent);

            label94: {
               Throwable throwable;
               label95: {
                  label71: {
                     try {
                        if (byteValue3 == 0) {
                           break label71;
                        }
                     } catch (Throwable failure) {
                        throwable = failure;
                        break label95;
                     }

                     try {
                        this.updateStateForColor(LegacyUiTheme.computeColorForThemeSnapshot2(themeSnapshot));
                     } catch (Throwable failure2) {
                        throwable = failure2;
                        break label95;
                     }
                  }

                  try {
                     if (byteValue2 == 0) {
                        break label94;
                     }
                  } catch (Throwable failure3) {
                     throwable = failure3;
                     break label95;
                  }

                  try {
                     this.updateStateForThemeSnapshot(themeSnapshot);
                     break label94;
                  } catch (Throwable failure4) {
                     throwable = failure4;
                  }
               }

               Throwable throwable2 = throwable;
               if (uiRenderBackend != null) {
                  try {
                     uiRenderBackend.close();
                  } catch (Throwable failure5) {
                     throwable2.addSuppressed(failure5);
                  }
               } else {
                  byteValue = 19;
                  ThreadLocalRandom.current().nextInt(11);
               }

               throw UncheckedExceptions.rethrow(throwable2);
            }

            if (uiRenderBackend != null) {
               uiRenderBackend.close();
            }
         }
      }
   }

   public static ChoiceSetting getSprintSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.sprintSetting;
   }

   private void updateStateForVec3d2(long longState42, int intValue, class_243 vec3d2, class_238 box, class_2338 blockPos3) {
      try {
         this.updateStateForVec3d(longState42, intValue, vec3d2, box, blockPos3);
      } catch (Throwable failure) {
         Throwable throwable = failure;

         Throwable throwable2;
         while (true) {
            try {
               throwable2 = throwable;
               break;
            } catch (Throwable failure2) {
               throwable = failure2;
            }
         }

         this.longState = Long.MIN_VALUE;
         throw UncheckedExceptions.rethrow(throwable2);
      }

      this.longState = Long.MIN_VALUE;
   }

   private Boolean computeBoolean2() {
      return this.equals2() && getTellyStyleSetting(this).equals("Short") ? true : false;
   }

   private boolean testClientPlayerEntity6(
      class_746 clientPlayerEntity2, class_243 vec3d2, class_1799 itemStack, float floatValue, float floatValue2, class_2338 blockPos3
   ) {
      ThreadLocalRandom.current().nextInt(7);
      BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
         WorldRenderAccess.getWorld(mc), clientPlayerEntity2, vec3d2, floatValue, floatValue2, itemStack
      );
      return blockHitTarget != null
         && blockHitTarget.getCell().equals(blockPos3)
         && BlockPlacementUtils.testWorld2(mc.field_1687, blockHitTarget.getState2(), blockPos3);
   }

   private int computeInt3(long longValue) {
      int intValue = this.maxPlacesPerSecondSetting.intValue();
      return longValue <= this.longState2 ? Math.max(intValue, 11) : intValue;
   }

   private void updateStateForClientPlayerEntity9(class_746 clientPlayerEntity2, class_1269 actionResult) {
      if (actionResult instanceof class_9860 var3 && var3.comp_2909() == class_9861.field_52427) {
         if (this.swingSetting.equals("Hidden") && mc.method_1562() != null) {
            mc.method_1562().method_52787(new class_2879(WorldRenderAccess.getMAIN_HAND()));
         } else {
            clientPlayerEntity2.method_6104(WorldRenderAccess.getMAIN_HAND());
         }
      }
   }

   public static BooleanSetting getEdgeSneakSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.edgeSneakSetting;
   }

   private ScaffoldPlacement computeScaffoldPlacementForClientPlayerEntity(
      class_746 clientPlayerEntity2, class_243 vec3d2, class_1799 itemStack, float floatValue
   ) {
      ScaffoldPlacement scaffoldPlacement2;
      label49: {
         BlockHitTarget blockHitTarget = InteractionActions.computeBlockHitTargetForWorld(
            WorldRenderAccess.getWorld(mc), clientPlayerEntity2, vec3d2, this.floatState6, this.floatState7, itemStack
         );
         if (blockHitTarget != null) {
            ThreadLocalRandom.current().nextInt(9);
            if (getBlockPosSet2(this).contains(blockHitTarget.getCell())
               && BlockPlacementUtils.testWorld2(mc.field_1687, blockHitTarget.getState2(), blockHitTarget.getCell())) {
               class_2338 cell = blockHitTarget.getCell();
               class_2338 blockPos3 = blockHitTarget.getHit2().method_17777();
               class_2350 side = blockHitTarget.getHit2().method_17780();
               class_243 pos = blockHitTarget.getHit2().method_17784();
               scaffoldPlacement2 = new ScaffoldPlacement(cell, blockPos3, side, pos, this.floatState6, this.floatState7, true);
               break label49;
            }
         }

         scaffoldPlacement2 = null;
      }

      ScaffoldPlacement scaffoldPlacement22 = scaffoldPlacement2;
      if (scaffoldPlacement22 != null) {
         double doubleValue2 = BlockPlacementUtils.computeDouble3(this.floatState6, floatValue);
         if (doubleValue2 <= 4.0) {
            return scaffoldPlacement22;
         }
      }

      ScaffoldPlacement scaffoldPlacement52 = null;

      for (class_2338 blockPos4 : getBlockPosList(this)) {
         if (BlockPlacementUtils.testWorld3(WorldRenderAccess.getWorld(mc), blockPos4)) {
            class_638 world10 = WorldRenderAccess.getWorld(mc);
            float floatState62 = this.floatState6;
            float floatState72 = this.floatState7;
            ScaffoldPlacement scaffoldPlacement5 = BlockPlacementUtils.computeScaffoldPlacementForWorld(
               world10, clientPlayerEntity2, vec3d2, blockPos4, itemStack, floatState62, floatState72, 0.2, getLongState5(this), floatValue
            );
            if (scaffoldPlacement5 != null) {
               if (scaffoldPlacement5.getReady2()) {
                  if (scaffoldPlacement22 != null) {
                     float floatState63 = getFloatState6(this);
                     float floatValue2 = getFloatState7(this);
                     double doubleValue3 = BlockPlacementUtils.computeDouble2(
                        floatState63, floatValue2, new float[]{getFloatState6(this), getFloatState7(this)}, floatValue
                     );
                     floatValue2 = getFloatState6(this);
                     float floatState73 = this.floatState7;
                     float[] floatArray = new float[]{scaffoldPlacement5.getYaw(), scaffoldPlacement5.getPitch2()};
                     if (doubleValue3 <= BlockPlacementUtils.computeDouble2(floatValue2, floatState73, floatArray, floatValue)) {
                        return scaffoldPlacement22;
                     }
                  }

                  return scaffoldPlacement5;
               }

               if (scaffoldPlacement52 == null) {
                  scaffoldPlacement52 = scaffoldPlacement5;
               }
            }
         }
      }

      return scaffoldPlacement22 != null ? scaffoldPlacement22 : scaffoldPlacement52;
   }

   private static class_238 computeBoxForBlockPos(class_2338 blockPos3, class_2350 direction2) {
      class_238 box = new class_238(blockPos3);

      return switch (ScaffoldDirectionSwitchMap.intArray2[direction2.ordinal()]) {
         case 1 -> new class_238(
            box.field_1323, box.field_1325, WorldRenderAccess.getMinZ(box), box.field_1320, box.field_1325 + 0.002, WorldRenderAccess.getMaxZ(box)
         );
         case 2 -> new class_238(box.field_1323, box.field_1322 - 0.002, box.field_1321, box.field_1320, box.field_1322, box.field_1324);
         case 3 -> new class_238(
            box.field_1323,
            WorldRenderAccess.getMinY(box),
            box.field_1321 - 0.002,
            WorldRenderAccess.getMaxX(box),
            WorldRenderAccess.getMaxY(box),
            box.field_1321
         );
         case 4 -> new class_238(
            box.field_1323,
            WorldRenderAccess.getMinY(box),
            WorldRenderAccess.getMaxZ(box),
            WorldRenderAccess.getMaxX(box),
            box.field_1325,
            box.field_1324 + 0.002
         );
         case 5 -> new class_238(
            WorldRenderAccess.getMinX(box) - 0.002,
            box.field_1322,
            WorldRenderAccess.getMinZ(box),
            WorldRenderAccess.getMinX(box),
            WorldRenderAccess.getMaxY(box),
            box.field_1324
         );
         case 6 -> new class_238(
            WorldRenderAccess.getMaxX(box),
            WorldRenderAccess.getMinY(box),
            WorldRenderAccess.getMinZ(box),
            WorldRenderAccess.getMaxX(box) + 0.002,
            WorldRenderAccess.getMaxY(box),
            box.field_1324
         );
         default -> throw new MatchException(null, null);
      };
   }

   private boolean checkCondition6() {
      ThreadLocalRandom.current().nextInt(5);
      return getAutoJumpSetting(this).getValue() || WorldRenderAccess.getJumpKey(mc.field_1690).method_1434();
   }

   private Boolean computeBoolean3() {
      return this.equals2() && getAutoJumpSetting(this).getValue() ? true : false;
   }

   public static BooleanSetting getPauseJumpWithBoostSetting(ScaffoldModule scaffoldModule) {
      return scaffoldModule.pauseJumpWithBoostSetting;
   }

   public static float getFloatState3(ScaffoldModule scaffoldModule) {
      return scaffoldModule.floatState3;
   }

   private List computeListForBox(double doubleValue2, double doubleValue3, class_238 box, float floatValue, double doubleValue4) {
      class_243 vec3d2 = class_243.method_1030(0.0F, floatValue).method_1021(doubleValue4);
      int intValue = BlockPlacementUtils.floor(this.doubleValue);
      ArrayList arrayList = new ArrayList();
      BiPredicate biPredicate = (objectValue, objectValue2) -> this.checkCondition4(intValue, (Integer)objectValue, (Integer)objectValue2);

      for (int[] intArray : BlockPlacementUtils.computeListForBiPredicate(
         doubleValue2,
         doubleValue3,
         box.method_1005().field_1352 + WorldRenderAccess.getX(vec3d2),
         WorldRenderAccess.getZ(box.method_1005()) + vec3d2.field_1350,
         biPredicate
      )) {
         class_2338 blockPos3 = new class_2338(intArray[0], intValue, intArray[1]);
         if (!BlockPlacementUtils.testWorld(mc.field_1687, blockPos3)) {
            arrayList.add(blockPos3);
         }
      }

      return arrayList;
   }
}
