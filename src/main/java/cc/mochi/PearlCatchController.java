package cc.mochi262;

import cc.mochi262.event.impl.combat.PearlThrowEvent;
import cc.mochi262.event.impl.combat.ShieldDrainEvent;
import cc.mochi262.event.impl.player.MovementSendEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1684;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2604;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;

public final class PearlCatchController implements MinecraftAccess {
   private Set<Integer> integerSet;
   private boolean booleanState;
   private boolean booleanState2;
   private ProjectilePath projectilePath;
   private long currentTick223;
   private final Object object;
   private PearlCatchOptions pearlCatchOptions;
   private PearlCatchSolution pearlCatchSolution;
   private FlickState flickState;
   private boolean booleanState3;
   private float floatState;
   private boolean booleanState4;
   private long longState;
   private int intState;
   private class_638 clientWorld;
   private long currentTick224;
   private int intState2;
   private long longState2;
   private volatile int id;
   private int selectedSlot;
   private long currentTick225;
   private int intState3;
   private final AtomicReference<EntityMotionSnapshot> atomicReference = new AtomicReference<>();
   private float yaw3;
   private class_746 clientPlayerEntity;
   private int intState4;
   private class_243 vec3d;
   private String string;
   private int intState5;
   private boolean booleanState5;

   private void updateState() {
      if (!getBooleanState4(this) && this.projectilePath != null) {
         ThreadLocalRandom.current().nextInt(13);
         EntityMotionSnapshot andSet = getAtomicReference(this).getAndSet(null);
         if (andSet == null) {
            Iterator iterator = MinecraftClientAccess52.getWorld(mc).method_18112().iterator();

            while (iterator.hasNext()) {
               ThreadLocalRandom.current().nextInt(3);
               class_1297 entity = (class_1297)iterator.next();
               if (entity instanceof class_1684 entity2) {
                  if (entity2.method_24921() == getClientPlayerEntity(this) && !entity2.method_31481() && !this.integerSet.contains(entity2.method_5628())) {
                     ThreadLocalRandom.current().nextInt(14);
                     andSet = new EntityMotionSnapshot(entity2.method_5628(), entity2.method_73189(), entity2.method_18798());
                     break;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(17);
               }
            }
         }

         if (andSet != null) {
            int intValue = this.computeIntForVec3d(andSet.getPosition2());
            if (intValue >= 0) {
               this.projectilePath = ProjectileSimulator.computeProjectileSimulatorForWorld2(
                     MinecraftClientAccess52.getWorld(mc),
                     getClientPlayerEntity(this),
                     mc.field_1687.method_8469(andSet.getId()),
                     andSet.getPosition2(),
                     andSet.getVelocity(),
                     intValue,
                     getProjectilePath(this).checkCondition(intValue)
                  )
                  .computeProjectilePath(160);
               setBooleanState4(this, true);
               setIntState(this, andSet.getId());
               setId(this, Integer.MIN_VALUE);
            }
         }
      }
   }

   public static float getYaw3(PearlCatchController pearlCatchController) {
      return pearlCatchController.yaw3;
   }

   public static PearlCatchOptions getPearlCatchOptions(PearlCatchController pearlCatchController) {
      return pearlCatchController.pearlCatchOptions;
   }

   public void updateStateForPacket(class_2596 packet) {
      int id2 = this.id;
      if (id2 != Integer.MIN_VALUE && packet instanceof class_2604 var3 && var3.method_11169() == class_1299.field_6082 && var3.method_11166() == id2) {
         this.atomicReference
            .compareAndSet(
               null,
               new EntityMotionSnapshot(var3.method_11167(), new class_243(var3.method_11175(), var3.method_11174(), var3.method_11176()), var3.method_73084())
            );
      }
   }

   public static void setBooleanState2(PearlCatchController pearlCatchController, boolean booleanState22) {
      pearlCatchController.booleanState2 = booleanState22;
   }

   public static boolean getBooleanState3(PearlCatchController pearlCatchController) {
      return pearlCatchController.booleanState3;
   }

   private boolean checkCondition() {
      ShieldDrainEvent shieldDrainEvent = new ShieldDrainEvent();
      MochiClient.INSTANCE.getMochiEventBus().post(shieldDrainEvent);
      return shieldDrainEvent.isActive();
   }

   public static class_746 getClientPlayerEntity(PearlCatchController pearlCatchController) {
      return pearlCatchController.clientPlayerEntity;
   }

   public static ProjectilePath getProjectilePath(PearlCatchController pearlCatchController) {
      return pearlCatchController.projectilePath;
   }

   private void updateState2() {
      if (getPearlCatchSolution(this) != null) {
         setIntState3(this, getIntState(this));
         long longValue = this.currentTick225 + this.pearlCatchSolution.getCatchAge();
         setLongState(this, longValue + 3L);
      }

      if (this.pearlCatchOptions.getSwapBack()) {
         this.updateState8();
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }

      RotationManager.updateState9(getObject(this));
      setString(this, "Charge thrown");
      this.updateState6();
   }

   public static FlickState getFlickState(PearlCatchController pearlCatchController) {
      return pearlCatchController.flickState;
   }

   public static Object getObject(PearlCatchController pearlCatchController) {
      return pearlCatchController.object;
   }

   public static int getSelectedSlot(PearlCatchController pearlCatchController) {
      return pearlCatchController.selectedSlot;
   }

   private void updateState3() {
      if (!getPearlCatchOptions(this).getMacro() && this.flickState != FlickState.IDLE && getClientPlayerEntity(this) != null) {
         if (this.currentTick224 != ActionSchedulers.getCurrentTick22()) {
            int intValue2 = switch (getFlickState(this)) {
               case PREPARE -> this.checkCondition8(this.computeFloat3(), this.computeFloat(), this.pearlCatchOptions.getFlickSpeed2()) ? 1 : 0;
               case FLICK -> {
                  if (getPearlCatchSolution(this) != null
                     && !this.checkCondition8(getPearlCatchSolution(this).getYaw(), getPearlCatchSolution(this).getPitch(), this.computeFloat2())) {
                     yield 0;
                  } else {
                     yield 1;
                  }
               }
               case DONE -> {
                  int intValue = 13;
                  ThreadLocalRandom.current().nextInt(7);
                  if (getPearlCatchSolution(this) != null && !this.checkCondition8(this.pearlCatchSolution.getYaw(), this.pearlCatchSolution.getPitch(), 1.4F)) {
                     yield 0;
                  } else {
                     yield 1;
                  }
               }
               default -> 1;
            };
            if (intValue2 == 0) {
               this.updateState12("Look held elsewhere");
            }

            return;
         }

         ThreadLocalRandom.current().nextInt(7);
      }
   }

   private boolean checkCondition2() {
      if (MinecraftClientAccess52.getPlayer(mc) != null
         && MinecraftClientAccess52.getWorld(mc) != null
         && mc.field_1761 != null
         && mc.field_1755 == null
         && MinecraftClientAccess52.getPlayer(mc).method_5805()
         && !MinecraftClientAccess52.getPlayer(mc).method_7325()) {
         ThreadLocalRandom.current().nextInt(10);
         return true;
      } else {
         return false;
      }
   }

   private PearlCatchSolution computePearlCatchSolutionForMovementSnapshot(int intValue, MovementSnapshot movementSnapshot) {
      float yaw32 = this.yaw3;
      float floatState2 = this.floatState;
      double doubleValue = computeDouble();
      int intValue2 = (int)Math.floor(1.4F / doubleValue);
      int intValue3 = Math.max(1, (intValue2 + 3) / 4);
      RotationLimit rotationLimit = RotationLimit.createRotationLimit(yaw32, floatState2);
      ArrayList arrayList = new ArrayList();

      for (int intValue4 = -intValue2; intValue4 <= intValue2; intValue4 += intValue3) {
         for (int intValue5 = -intValue2; intValue5 <= intValue2; intValue5 += intValue3) {
            arrayList.add(computeFloatArray(yaw32, floatState2, intValue4, intValue5, doubleValue));
         }
      }

      if (getPearlCatchSolution(this) != null) {
         arrayList.add(
            computeFloatArray(
               yaw32,
               floatState2,
               clamp(class_3532.method_15393(getPearlCatchSolution(this).getYaw() - yaw32), doubleValue, intValue2),
               clamp(this.pearlCatchSolution.getPitch() - floatState2, doubleValue, intValue2),
               doubleValue
            )
         );
      }

      PearlCatchSolution pearlCatchSolution2 = PearlCatchSolver.computePearlCatchSolutionForWorld3(
         mc.field_1687,
         getClientPlayerEntity(this),
         getProjectilePath(this),
         intValue,
         movementSnapshot,
         this.pearlCatchOptions.getMaxCatch2(),
         arrayList,
         rotationLimit
      );
      if (pearlCatchSolution2 != null && intValue3 != 1) {
         int intValue6 = clamp(class_3532.method_15393(pearlCatchSolution2.getYaw() - yaw32), doubleValue, intValue2);
         int intValue7 = clamp(pearlCatchSolution2.getPitch() - floatState2, doubleValue, intValue2);
         arrayList.clear();
         int intValue8 = ~intValue2 + 1;
         int intValue9 = intValue6 - intValue3;
         int intValue10 = Math.max(intValue8, intValue9 + 1);

         while (true) {
            int intValue11 = intValue6 + intValue3;
            if (intValue10 > Math.min(intValue2, intValue11 - 1)) {
               PearlCatchSolution pearlCatchSolution3 = PearlCatchSolver.computePearlCatchSolutionForWorld3(
                  MinecraftClientAccess52.getWorld(mc),
                  getClientPlayerEntity(this),
                  getProjectilePath(this),
                  intValue,
                  movementSnapshot,
                  this.pearlCatchOptions.getMaxCatch2(),
                  arrayList,
                  rotationLimit
               );
               if (pearlCatchSolution3 != null && pearlCatchSolution3.computeDouble() >= pearlCatchSolution2.computeDouble()) {
                  return pearlCatchSolution3;
               }

               return pearlCatchSolution2;
            }

            for (int intValue12 = Math.max(-intValue2, intValue7 - intValue3 + 1); intValue12 <= Math.min(intValue2, intValue7 + intValue3 - 1); intValue12++) {
               arrayList.add(computeFloatArray(yaw32, floatState2, intValue10, intValue12, doubleValue));
            }

            intValue10++;
         }
      } else {
         return pearlCatchSolution2;
      }
   }

   public static FlickState getIDLE() {
      return FlickState.IDLE;
   }

   public static PearlCatchSolution getPearlCatchSolution(PearlCatchController pearlCatchController) {
      return pearlCatchController.pearlCatchSolution;
   }

   public String computeString() {
      String string2 = String.valueOf(this.flickState);
      boolean booleanState42 = this.booleanState4;
      String string3;
      if (getPearlCatchSolution(this) == null) {
         string3 = "none";
      } else {
         float yaw = this.pearlCatchSolution.getYaw();
         float pitch = getPearlCatchSolution(this).getPitch();
         int throwAge2 = getPearlCatchSolution(this).getThrowAge2();
         float confidence2 = this.pearlCatchSolution.getConfidence2();
         int catchAge = this.pearlCatchSolution.getCatchAge();
         int throwAge22 = throwAge2;
         float pitch2 = pitch;
         float yaw2 = yaw;
         string3 = yaw2 + "/" + pitch2 + " throw@" + throwAge22 + " catch@" + catchAge + " conf=" + confidence2;
      }

      long currentTick22 = ActionSchedulers.getCurrentTick22();
      long currentTick2252 = this.currentTick225;
      String string4 = getString(this);
      long currentTick22522 = currentTick2252;
      long currentTick222 = currentTick22;
      String string32 = string3;
      boolean booleanState422 = booleanState42;
      String string22 = string2;
      return string22 + " refined=" + booleanState422 + " plan=" + string32 + " tick=" + currentTick222 + " shot=" + currentTick22522 + " outcome=" + string4;
   }

   private void updateState4() {
      int intValue = (int)(ActionSchedulers.getCurrentTick22() - getCurrentTick225(this));
      if (!this.checkCondition2()
         || mc.field_1687 != this.clientWorld
         || this.clientPlayerEntity != mc.field_1724
         || getClientPlayerEntity(this).method_31548().method_67532() != getSelectedSlot(this)) {
         this.updateState12("Slot lost");
      } else if (intValue > getPearlCatchOptions(this).max()) {
         ThreadLocalRandom.current().nextInt(16);
         this.updateState12("Charge not thrown in time");
      } else {
         if (!getClientPlayerEntity(this).method_31548().method_5438(this.intState5).method_31574(MinecraftClientAccess52.getWIND_CHARGE())) {
            setIntState5(this, this.computeIntForItem(class_1802.field_49098));
            if (this.intState5 < 0) {
               this.updateState12("No wind charge");
               return;
            }
         }

         if (intValue >= getPearlCatchOptions(this).getMinDelay()
            && !this.checkCondition7()
            && CombatTickBudget.checkCondition4()
            && !getClientPlayerEntity(this).method_6115()
            && !this.checkCondition3(getIntState5(this))
            && !this.checkCondition()
            && !getBooleanState3(this)) {
            if (this.testItem2(this.intState5, class_1802.field_49098)) {
               setFlickState(this, FlickState.DONE);
            }
         }
      }
   }

   public static class_243 getVec3d(PearlCatchController pearlCatchController) {
      return pearlCatchController.vec3d;
   }

   public static float getFloatState(PearlCatchController pearlCatchController) {
      return pearlCatchController.floatState;
   }

   public static void setPearlCatchSolution(PearlCatchController pearlCatchController, PearlCatchSolution pearlCatchSolution2) {
      pearlCatchController.pearlCatchSolution = pearlCatchSolution2;
   }

   private void updateState5() {
      if (this.checkCondition2() && !mc.field_1724.method_6115() && !this.checkCondition7()) {
         int intState42 = this.computeIntForItem(class_1802.field_8634);
         int intState52 = this.computeIntForItem(class_1802.field_49098);
         if (intState42 >= 0 && intState52 >= 0 && !this.checkCondition3(intState42) && !this.checkCondition3(intState52)) {
            if (this.pearlCatchOptions.getMacro() || !RotationManager.getBooleanState() || RotationManager.computeVec3d(getObject(this)) != null) {
               this.clientPlayerEntity = mc.field_1724;
               setClientWorld(this, MinecraftClientAccess52.getWorld(mc));
               setIntState4(this, intState42);
               setIntState5(this, intState52);
               this.intState2 = this.selectedSlot = this.clientPlayerEntity.method_31548().method_67532();
               setLongState22(this, ActionSchedulers.getCurrentTick22());
               this.string = "Running";
               if (!getPearlCatchOptions(this).getMacro()) {
                  if (RotationManager.computeVec3d(this.object) != null) {
                     this.flickState = FlickState.PREPARE;
                     this.booleanState2 = false;
                     return;
                  }

                  ThreadLocalRandom.current().nextInt(5);
               }

               this.updateState13();
               if (this.flickState != FlickState.IDLE) {
                  setBooleanState2(this, false);
               }
            }
         }
      }
   }

   private float computeFloat() {
      ThreadLocalRandom.current().nextInt(8);
      return RotationManager.checkCondition4() ? RotationManager.computeFloat() : mc.field_1724.method_36455();
   }

   public static void setIntState4(PearlCatchController pearlCatchController, int intState42) {
      pearlCatchController.intState4 = intState42;
   }

   public static void setClientWorld(PearlCatchController pearlCatchController, class_638 clientWorld2) {
      pearlCatchController.clientWorld = clientWorld2;
   }

   private boolean testItem(class_1792 item, long longValue) {
      if (this.clientPlayerEntity == null
         || this.clientPlayerEntity != MinecraftClientAccess52.getPlayer(mc)
         || MinecraftClientAccess52.getWorld(mc) != getClientWorld(this)
         || mc.field_1761 == null
         || longValue != ActionSchedulers.getCurrentTick22()
         || !getClientPlayerEntity(this).method_6047().method_31574(item)
         || this.clientPlayerEntity.method_7357().method_7904(this.clientPlayerEntity.method_6047())
         || this.clientPlayerEntity.method_6115()
         || !CombatTickBudget.checkCondition4()) {
         return false;
      }

      if (!this.pearlCatchOptions.getMacro() && RotationManager.computeVec3d(this.object) == null) {
         return false;
      }

      class_1269 actionResult = mc.field_1761.method_2919(getClientPlayerEntity(this), class_1268.field_5808);
      if (!actionResult.method_23665()) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(3);
      CombatTickBudget.enableBooleanState4();
      if (actionResult instanceof class_9860 var5 && var5.comp_2909() == MinecraftClientAccess52.getCLIENT()) {
         getClientPlayerEntity(this).method_6104(class_1268.field_5808);
         ThreadLocalRandom.current().nextInt(9);
      }

      if (item == class_1802.field_8634) {
         MochiClient.INSTANCE.getMochiEventBus().post(new PearlThrowEvent());
      }

      return true;
   }

   public static long getCurrentTick223(PearlCatchController pearlCatchController) {
      return pearlCatchController.currentTick223;
   }

   public static AtomicReference<EntityMotionSnapshot> getAtomicReference(PearlCatchController pearlCatchController) {
      return pearlCatchController.atomicReference;
   }

   private static double computeDouble() {
      double doubleValue = RotationMath.computeFloat2((Double)mc.field_1690.method_42495().method_41753());
      double doubleValue2;
      if (doubleValue > 0.0) {
         doubleValue2 = doubleValue;
      } else {
         ThreadLocalRandom.current().nextInt(17);
         doubleValue2 = 0.05;
      }

      return doubleValue2;
   }

   private void updateState6() {
      this.flickState = FlickState.IDLE;
      setClientPlayerEntity(this, null);
      this.clientWorld = null;
      int intState52 = this.selectedSlot = -1;
      setIntState2(this, intState52);
      this.intState4 = this.intState5 = intState52;
      setCurrentTick225(this, Long.MIN_VALUE);
      setLongState22(this, Long.MIN_VALUE);
      setProjectilePath(this, null);
      this.booleanState4 = false;
      this.intState = -1;
      setPearlCatchSolution(this, null);
      setBooleanState3(this, false);
      this.id = Integer.MIN_VALUE;
      this.atomicReference.set(null);
      setIntegerSet(this, Set.of());
   }

   private static int clamp(float floatValue, double doubleValue, int intValue) {
      return class_3532.method_15340((int)Math.round(floatValue / doubleValue), -intValue, intValue);
   }

   private void updateState7() {
      if (getBooleanState3(this)) {
         this.booleanState3 = false;
         this.updateState12("Use expired");
      } else {
         ThreadLocalRandom.current().nextInt(17);
      }
   }

   private boolean checkCondition3(int intValue) {
      byte byteValue = 21;
      ThreadLocalRandom.current().nextInt(16);
      if (intValue >= 0 && MinecraftClientAccess52.getPlayer(mc) != null) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         boolean var4;
         if (!stack.method_7960() && !mc.field_1724.method_7357().method_7904(stack)) {
            var4 = false;
         } else {
            var4 = true;
         }

         return var4;
      } else {
         return true;
      }
   }

   public static String getString(PearlCatchController pearlCatchController) {
      return pearlCatchController.string;
   }

   private int computeIntForVec3d(class_243 vec3d2) {
      int startAge2 = this.projectilePath.getStartAge2();
      double maxValue = Double.MAX_VALUE;

      for (int startAge22 = getProjectilePath(this).getStartAge2(); startAge22 <= this.projectilePath.getStartAge2() + 4; startAge22++) {
         class_243 vec3d3 = getProjectilePath(this).computeVec3d(startAge22);
         if (vec3d3 == null) {
            break;
         }

         double doubleValue = vec3d3.method_1025(vec3d2);
         if (doubleValue < maxValue) {
            maxValue = doubleValue;
            startAge2 = startAge22;
         }
      }

      return maxValue <= 1.0 ? startAge2 : -1;
   }

   private boolean checkCondition4() {
      int intValue = this.computeIntForItem(class_1802.field_8634);
      int intValue2 = this.computeIntForItem(MinecraftClientAccess52.getWIND_CHARGE());
      if (intValue >= 0 && intValue2 >= 0) {
         if (this.checkCondition3(intValue)) {
            return true;
         }

         if (this.checkCondition3(intValue2)) {
            return true;
         }
      }

      if (this.longState == Long.MIN_VALUE) {
         return false;
      }

      if (ActionSchedulers.getCurrentTick22() <= getLongState(this)) {
         class_1297 entityById;
         if (getIntState3(this) >= 0) {
            entityById = mc.field_1687.method_8469(this.intState3);
         } else {
            entityById = null;
         }

         class_1297 entityById2 = entityById;
         if (getIntState3(this) < 0) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(4);
         if (entityById2 != null && !entityById2.method_31481()) {
            return true;
         }
      }

      setIntState3(this, -1);
      setLongState(this, Long.MIN_VALUE);
      return false;
   }

   private float computeFloat2() {
      float floatValue = class_3532.method_15393(this.pearlCatchSolution.getYaw() - this.yaw3);
      float floatValue2 = this.pearlCatchSolution.getPitch() - getFloatState(this);
      float floatValue3 = (float)Math.sqrt(floatValue * floatValue + floatValue2 * floatValue2);
      int intValue = (int)(ActionSchedulers.getCurrentTick22() - getCurrentTick225(this));
      int intValue2 = Math.max(1, getPearlCatchSolution(this).getThrowAge2() - intValue);
      return Math.min(getPearlCatchOptions(this).getFlickSpeed2(), Math.max(0.1F, floatValue3 / intValue2));
   }

   public static void setProjectilePath(PearlCatchController pearlCatchController, ProjectilePath projectilePath2) {
      pearlCatchController.projectilePath = projectilePath2;
   }

   public static int getIntState3(PearlCatchController pearlCatchController) {
      return pearlCatchController.intState3;
   }

   public static int getIntState5(PearlCatchController pearlCatchController) {
      return pearlCatchController.intState5;
   }

   public static boolean getBooleanState2(PearlCatchController pearlCatchController) {
      return pearlCatchController.booleanState2;
   }

   public static void setLongState(PearlCatchController pearlCatchController, long longState3) {
      pearlCatchController.longState = longState3;
   }

   public static void setFlickState(PearlCatchController pearlCatchController, FlickState flickState2) {
      pearlCatchController.flickState = flickState2;
   }

   public static void setIntState5(PearlCatchController pearlCatchController, int intState52) {
      pearlCatchController.intState5 = intState52;
   }

   public static void setCurrentTick225(PearlCatchController pearlCatchController, long currentTick2252) {
      pearlCatchController.currentTick225 = currentTick2252;
   }

   public static void setYaw3(PearlCatchController pearlCatchController, float yaw32) {
      pearlCatchController.yaw3 = yaw32;
   }

   private void updateState8() {
      if (getClientPlayerEntity(this) != null && this.clientPlayerEntity == mc.field_1724 && mc.field_1761 != null && this.intState2 >= 0) {
         ThreadLocalRandom.current().nextInt(12);
         if (getSelectedSlot(this) != this.intState2 && this.clientPlayerEntity.method_31548().method_67532() == this.selectedSlot) {
            if (CombatTickBudget.checkCondition2()) {
               ThreadLocalRandom.current().nextInt(11);
               this.clientPlayerEntity.method_31548().method_61496(getIntState22(this));
               ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
               CombatTickBudget.setBooleanState222();
            } else {
               CombatTickBudget.updateState6(this.intState2);
            }

            this.selectedSlot = this.intState2;
            return;
         }
      }
   }

   private int computeIntForItem(class_1792 item) {
      if (mc.field_1724 == null) {
         return -1;
      }

      for (int intValue = 0; intValue < 9; intValue++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_31574(item)) {
            return intValue;
         }
      }

      return -1;
   }

   private static float[] computeFloatArray(float floatValue, float floatValue2, int intValue, int intValue2, double doubleValue) {
      return new float[]{floatValue + (float)(intValue * doubleValue), class_3532.method_15363(floatValue2 + (float)(intValue2 * doubleValue), -90.0F, 90.0F)};
   }

   public static void setClientPlayerEntity(PearlCatchController pearlCatchController, class_746 clientPlayerEntity2) {
      pearlCatchController.clientPlayerEntity = clientPlayerEntity2;
   }

   private MovementSnapshot createMovementSnapshot() {
      return new MovementSnapshot(
         ProjectileLaunchMath.createVec3d2(this.clientPlayerEntity.method_73189(), this.computeDouble2()),
         getVec3d(this),
         getClientPlayerEntity(this).method_24828()
      );
   }

   public boolean checkCondition5() {
      byte byteValue;
      if (getFlickState(this) != FlickState.IDLE) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      ThreadLocalRandom.current().nextInt(12);
      return byteValue != 0;
   }

   public static FlickState getPREPARE() {
      return FlickState.PREPARE;
   }

   public void updateState9() {
      this.updateState12("Stopped");
      setBooleanState2(this, false);
      this.currentTick223 = Long.MIN_VALUE;
      this.intState3 = -1;
      this.longState = Long.MIN_VALUE;
      this.booleanState = false;
      setBooleanState5(this, false);
      setVec3d(this, class_243.field_1353);
   }

   public static void setPearlCatchOptions(PearlCatchController pearlCatchController, PearlCatchOptions pearlCatchOptions2) {
      pearlCatchController.pearlCatchOptions = pearlCatchOptions2;
   }

   public static void setIntState(PearlCatchController pearlCatchController, int intState6) {
      pearlCatchController.intState = intState6;
   }

   public static long getLongState(PearlCatchController pearlCatchController) {
      return pearlCatchController.longState;
   }

   public static void setBooleanState3(PearlCatchController pearlCatchController, boolean booleanState32) {
      pearlCatchController.booleanState3 = booleanState32;
   }

   public static int getIntState(PearlCatchController pearlCatchController) {
      return pearlCatchController.intState;
   }

   public static void setIntState2(PearlCatchController pearlCatchController, int intState22) {
      pearlCatchController.intState2 = intState22;
   }

   public static void setLongState22(PearlCatchController pearlCatchController, long longState22) {
      pearlCatchController.longState2 = longState22;
   }

   public static boolean getBooleanState5(PearlCatchController pearlCatchController) {
      return pearlCatchController.booleanState5;
   }

   private boolean checkCondition6() {
      if (this.checkCondition2() && mc.field_1687 == this.clientWorld && this.clientPlayerEntity == mc.field_1724 && this.projectilePath != null) {
         ThreadLocalRandom.current().nextInt(8);
         if (this.clientPlayerEntity.method_31548().method_67532() == getSelectedSlot(this)) {
            return true;
         }
      }

      return false;
   }

   public static long getCurrentTick225(PearlCatchController pearlCatchController) {
      return pearlCatchController.currentTick225;
   }

   public static void setIntState3(PearlCatchController pearlCatchController, int intState32) {
      pearlCatchController.intState3 = intState32;
   }

   private void updateState10() {
      if (this.pearlCatchOptions.getMacro()) {
         this.updateState4();
      } else {
         int intValue = (int)(ActionSchedulers.getCurrentTick22() - getCurrentTick225(this));
         if (this.checkCondition6() && !this.checkCondition9()) {
            if (intValue > getPearlCatchOptions(this).max()) {
               this.updateState12("No catch in time");
               return;
            }

            if (!this.clientPlayerEntity.method_31548().method_5438(getIntState5(this)).method_31574(class_1802.field_49098)) {
               setIntState5(this, this.computeIntForItem(class_1802.field_49098));
               if (this.intState5 < 0) {
                  this.updateState12("No wind charge");
                  return;
               }
            }

            this.updateState();
            PearlCatchSolution pearlCatchSolution2 = this.computePearlCatchSolutionForProjectilePath(
               this.projectilePath, intValue, this.yaw3, getFloatState(this)
            );
            byte byteValue;
            if (!this.booleanState4
               && pearlCatchSolution2 != null
               && intValue < this.pearlCatchOptions.getMinDelay() + getPearlCatchOptions(this).getSpawnWait()) {
               byteValue = 1;
            } else {
               byteValue = 0;
            }

            byte byteValue2 = byteValue;
            if (intValue >= getPearlCatchOptions(this).getMinDelay()
               && byteValue2 == 0
               && !this.checkCondition7()
               && this.testPearlCatchSolution(intValue, pearlCatchSolution2)) {
               return;
            }

            if (pearlCatchSolution2 == null) {
               if (intValue >= this.pearlCatchOptions.getMinDelay()) {
                  return;
               }

               this.updateState12("No catch ahead");
               return;
            }

            byteValue = 16;
            ThreadLocalRandom.current().nextInt(14);
            setPearlCatchSolution(this, pearlCatchSolution2);
            return;
         }

         this.updateState12("Pearl or slot lost");
      }
   }

   public static void setFloatState(PearlCatchController pearlCatchController, float floatState2) {
      pearlCatchController.floatState = floatState2;
   }

   public static void setCurrentTick223(PearlCatchController pearlCatchController, long currentTick2232) {
      pearlCatchController.currentTick223 = currentTick2232;
   }

   public static void setBooleanState5(PearlCatchController pearlCatchController, boolean booleanState52) {
      pearlCatchController.booleanState5 = booleanState52;
   }

   public static boolean getBooleanState4(PearlCatchController pearlCatchController) {
      return pearlCatchController.booleanState4;
   }

   private double computeDouble2() {
      return mc.field_1724.method_23320() - mc.field_1724.method_23318();
   }

   public static int getIntState4(PearlCatchController pearlCatchController) {
      return pearlCatchController.intState4;
   }

   public static class_638 getClientWorld(PearlCatchController pearlCatchController) {
      return pearlCatchController.clientWorld;
   }

   public static void setVec3d(PearlCatchController pearlCatchController, class_243 vec3d2) {
      pearlCatchController.vec3d = vec3d2;
   }

   private boolean checkCondition7() {
      byte byteValue;
      if (this.vec3d.method_1027() > 16.0) {
         byteValue = 16;
         ThreadLocalRandom.current().nextInt(14);
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(7);
      } else {
         byteValue = 0;
         ThreadLocalRandom.current().nextInt(9);
         ThreadLocalRandom.current().nextInt(16);
      }

      return byteValue != 0;
   }

   private boolean checkCondition8(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = class_3532.method_15393(floatValue - this.yaw3);
      float floatValue5 = class_3532.method_15363(floatValue2, -90.0F, 90.0F) - this.floatState;
      float floatValue6 = (float)Math.sqrt(floatValue4 * floatValue4 + floatValue5 * floatValue5);
      float floatValue7 = floatValue6 > floatValue3 ? floatValue3 / floatValue6 : 1.0F;
      float floatValue8 = getYaw3(this) + floatValue4 * floatValue7;
      float floatValue9 = this.floatState + floatValue5 * floatValue7;
      float floatValue10 = class_3532.method_15363(floatValue9, -90.0F, 90.0F);
      class_746 clientPlayerEntity7 = getClientPlayerEntity(this);
      class_243 vec3d2 = clientPlayerEntity7.method_33571().method_1019(computeVec3d(floatValue8, floatValue10));
      Object object2 = getObject(this);
      ActionPriority high = ActionPriority.HIGH;
      Supplier supplier = () -> computeVec3dForClientPlayerEntity(clientPlayerEntity7, vec3d2);
      RotationProfile rotationProfile = RotationProfile.createRotationProfile();
      RotationProfile rotationProfile2 = rotationProfile.withMaxRotationSpeed(3600.0)
         .withSilentAim(getPearlCatchOptions(this).getSilent())
         .computeRotationProfile7(true);
      RotationProfile rotationProfile3 = rotationProfile2.computeRotationProfile4(0.0);
      RotationProfile rotationProfile4 = rotationProfile3.computeRotationProfile3(0.0);
      RotationManager.updateStateForActionPriority(object2, high, supplier, rotationProfile4.computeRotationProfile9(0L));
      if (RotationManager.computeVec3d(getObject(this)) == null) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(17);
      RotationManager.updateState11(this.object, getYaw3(this), this.floatState);
      this.currentTick224 = ActionSchedulers.getCurrentTick22();
      return true;
   }

   private MovementSnapshot computeMovementSnapshot(int intValue) {
      class_243 entityPos = MinecraftClientAccess52.getPlayer(mc).method_73189();
      boolean onGround = MinecraftClientAccess52.getPlayer(mc).method_24828();
      double y2 = MinecraftClientAccess52.getY(entityPos);
      double y = this.vec3d.field_1351;
      if (!onGround) {
         ThreadLocalRandom.current().nextInt(7);
         double y3 = MinecraftClientAccess52.getY(MinecraftClientAccess52.getPlayer(mc).method_18798());

         for (int intValue2 = 0; intValue2 < intValue; intValue2++) {
            y2 += y3;
            y = y3;
            y3 = (y3 - 0.08) * 0.98;
         }
      }

      class_243 vec3d2 = new class_243(
         entityPos.field_1352 + this.vec3d.field_1352 * intValue, y2, MinecraftClientAccess52.getZ(entityPos) + this.vec3d.field_1350 * intValue
      );
      return new MovementSnapshot(
         ProjectileLaunchMath.createVec3d2(vec3d2, this.computeDouble2()),
         new class_243(MinecraftClientAccess52.getX(getVec3d(this)), y, getVec3d(this).field_1350),
         onGround
      );
   }

   public static void setId(PearlCatchController pearlCatchController, int id2) {
      pearlCatchController.id = id2;
   }

   public static void setString(PearlCatchController pearlCatchController, String string2) {
      pearlCatchController.string = string2;
   }

   private PearlCatchSolution computePearlCatchSolutionForProjectilePath(ProjectilePath projectilePath2, int intValue, float floatValue, float floatValue2) {
      PearlCatchSolution pearlCatchSolution32 = null;

      for (int intValue2 = Math.max(intValue + 1, this.pearlCatchOptions.getMinDelay()); intValue2 <= getPearlCatchOptions(this).max(); intValue2++) {
         RotationLimit rotationLimit = new RotationLimit(floatValue, floatValue2, (intValue2 - intValue) * getPearlCatchOptions(this).getFlickSpeed2() + 1.4F);
         class_638 world4 = MinecraftClientAccess52.getWorld(mc);
         class_746 player = mc.field_1724;
         MovementSnapshot movementSnapshot = this.computeMovementSnapshot(intValue2 - intValue);
         int maxCatch2 = this.pearlCatchOptions.getMaxCatch2();
         PearlCatchSolution pearlCatchSolution3 = PearlCatchSolver.computePearlCatchSolutionForWorld2(
            world4, player, projectilePath2, intValue2, movementSnapshot, maxCatch2, rotationLimit, false
         );
         if (pearlCatchSolution3 != null) {
            if (pearlCatchSolution3.getConfidence2() < getPearlCatchOptions(this).getMinConfidence2()) {
               ThreadLocalRandom.current().nextInt(8);
            } else {
               if (pearlCatchSolution32 == null || pearlCatchSolution3.computeDouble() > pearlCatchSolution32.computeDouble() + 0.1) {
                  pearlCatchSolution32 = pearlCatchSolution3;
               }

               double doubleValue = pearlCatchSolution32.computeDouble();
               if (doubleValue >= 0.9) {
                  break;
               }
            }
         }
      }

      return pearlCatchSolution32;
   }

   public PearlCatchController(Object object2) {
      this.id = Integer.MIN_VALUE;
      this.integerSet = Set.of();
      this.flickState = FlickState.IDLE;
      this.intState4 = -1;
      this.intState5 = -1;
      this.intState2 = -1;
      this.selectedSlot = -1;
      this.longState2 = Long.MIN_VALUE;
      this.currentTick225 = Long.MIN_VALUE;
      this.intState = -1;
      this.vec3d = class_243.field_1353;
      this.currentTick223 = Long.MIN_VALUE;
      this.intState3 = -1;
      this.longState = Long.MIN_VALUE;
      this.currentTick224 = Long.MIN_VALUE;
      this.string = "Idle";
      this.object = object2;
   }

   private float computeFloat3() {
      return RotationManager.checkCondition4() ? RotationManager.computeFloat6() : MinecraftClientAccess52.getPlayer(mc).method_36454();
   }

   public void updateStateForPearlCatchOptions(PearlCatchOptions pearlCatchOptions2, boolean booleanState6) {
      setPearlCatchOptions(this, pearlCatchOptions2);
      if (mc.field_1724 != null) {
         byte byteValue = 16;
         ThreadLocalRandom.current().nextInt(10);
         if (mc.field_1687 != null) {
            if (!getBooleanState5(this)) {
               this.yaw3 = MinecraftClientAccess52.getPlayer(mc).method_36454();
               setFloatState(this, mc.field_1724.method_36455());
            }

            this.vec3d = ProjectileLaunchMath.createVec3d(MinecraftClientAccess52.getPlayer(mc));
            long currentTick22 = ActionSchedulers.getCurrentTick22();
            if (booleanState6 && !this.booleanState) {
               setBooleanState2(this, true);
               this.currentTick223 = currentTick22;
            }

            this.booleanState = booleanState6;

            RuntimeException runtimeException;
            label193: {
               label181: {
                  label194: {
                     try {
                        if (this.flickState != FlickState.IDLE) {
                           break label194;
                        }
                     } catch (RuntimeException failure) {
                        runtimeException = failure;
                        break label193;
                     }

                     try {
                        if (this.checkCondition4()) {
                           break label194;
                        }
                     } catch (RuntimeException failure2) {
                        runtimeException = failure2;
                        break label193;
                     }

                     try {
                        byteValue = 0;
                        break label181;
                     } catch (RuntimeException failure3) {
                        runtimeException = failure3;
                        break label193;
                     }
                  }

                  try {
                     byteValue = 1;
                  } catch (RuntimeException failure4) {
                     runtimeException = failure4;
                     break label193;
                  }
               }

               byte byteValue2;
               label195: {
                  try {
                     byteValue2 = byteValue;
                     if (!getBooleanState2(this)) {
                        break label195;
                     }
                  } catch (RuntimeException failure5) {
                     runtimeException = failure5;
                     break label193;
                  }

                  try {
                     if (byteValue2 == 0) {
                        break label195;
                     }
                  } catch (RuntimeException failure6) {
                     runtimeException = failure6;
                     break label193;
                  }

                  try {
                     setCurrentTick223(this, currentTick22);
                  } catch (RuntimeException failure7) {
                     runtimeException = failure7;
                     break label193;
                  }
               }

               label196: {
                  try {
                     if (!this.booleanState2) {
                        break label196;
                     }
                  } catch (RuntimeException failure8) {
                     runtimeException = failure8;
                     break label193;
                  }

                  try {
                     long longValue = currentTick22 - getCurrentTick223(this);
                     if (longValue <= 10L) {
                        break label196;
                     }
                  } catch (RuntimeException failure9) {
                     runtimeException = failure9;
                     break label193;
                  }

                  try {
                     setBooleanState2(this, false);
                  } catch (RuntimeException failure10) {
                     runtimeException = failure10;
                     break label193;
                  }
               }

               label146: {
                  label145: {
                     label144: {
                        label197: {
                           try {
                              switch (getFlickState(this)) {
                                 case PREPARE:
                                    break label144;
                                 case FLICK:
                                    break label197;
                                 case DONE:
                                    break label145;
                                 case IDLE:
                                    break;
                                 default:
                                    break label146;
                              }
                           } catch (RuntimeException failure11) {
                              runtimeException = failure11;
                              break label193;
                           }

                           label129: {
                              try {
                                 if (getBooleanState2(this)) {
                                    break label129;
                                 }
                              } catch (RuntimeException failure12) {
                                 runtimeException = failure12;
                                 break label193;
                              }

                              try {
                                 if (!booleanState6) {
                                    break label146;
                                 }
                              } catch (RuntimeException failure13) {
                                 runtimeException = failure13;
                                 break label193;
                              }
                           }

                           try {
                              if (byteValue2 != 0) {
                                 break label146;
                              }
                           } catch (RuntimeException failure14) {
                              runtimeException = failure14;
                              break label193;
                           }

                           try {
                              this.updateState5();
                              break label146;
                           } catch (RuntimeException failure15) {
                              runtimeException = failure15;
                              break label193;
                           }
                        }

                        try {
                           this.updateState10();
                           break label146;
                        } catch (RuntimeException failure16) {
                           runtimeException = failure16;
                           break label193;
                        }
                     }

                     try {
                        this.updateState11();
                        break label146;
                     } catch (RuntimeException failure17) {
                        runtimeException = failure17;
                        break label193;
                     }
                  }

                  try {
                     this.updateState2();
                  } catch (RuntimeException failure18) {
                     runtimeException = failure18;
                     break label193;
                  }
               }

               try {
                  this.updateState3();
                  return;
               } catch (RuntimeException failure19) {
                  runtimeException = failure19;
               }
            }

            RuntimeException runtimeException2 = runtimeException;
            String simpleName = runtimeException2.getClass().getSimpleName();
            this.updateState12("Error: " + simpleName);
            return;
         }
      }

      if (this.flickState != FlickState.IDLE) {
         this.updateState12("No world");
      }
   }

   private void updateState11() {
      if (this.checkCondition2() && mc.field_1687 == this.clientWorld) {
         long longValue = ActionSchedulers.getCurrentTick22() - this.longState2;
         if (longValue <= 20L) {
            float floatValue = (float)Math.max(0.35F, computeDouble() * 0.5 + 0.01);
            if (Math.abs(class_3532.method_15393(getYaw3(this) - this.computeFloat3())) <= floatValue
               && Math.abs(this.floatState - this.computeFloat()) <= floatValue) {
               ThreadLocalRandom.current().nextInt(9);
               this.updateState13();
            }

            return;
         }
      }

      this.updateState12("Prepare timeout");
   }

   public static int getIntState22(PearlCatchController pearlCatchController) {
      return pearlCatchController.intState2;
   }

   private static class_243 computeVec3d(float floatValue, float floatValue2) {
      double doubleValue = Math.toRadians(floatValue);
      double doubleValue2 = Math.toRadians(floatValue2);
      double doubleValue3 = Math.cos(doubleValue2);
      double doubleValue4 = Math.max(doubleValue3, 1.0E-4);
      class_243 vec3d2 = new class_243(-Math.sin(doubleValue) * doubleValue4, -Math.sin(doubleValue2), Math.cos(doubleValue) * doubleValue4);
      return vec3d2.method_1021(10.0);
   }

   private void updateState12(String string2) {
      if (getFlickState(this) != FlickState.IDLE || this.clientPlayerEntity != null) {
         ActionSchedulers.updateState4(this.object);
         this.updateState8();
         RotationManager.updateState9(this.object);
         setString(this, string2);
         this.updateState6();
      }
   }

   private static class_243 computeVec3dForClientPlayerEntity(class_746 clientPlayerEntity2, class_243 vec3d2) {
      return clientPlayerEntity2 == mc.field_1724 ? vec3d2 : null;
   }

   private boolean testItem2(int selectedSlot2, class_1792 item) {
      if (!this.booleanState3 && mc.field_1761 != null) {
         if (getClientPlayerEntity(this).method_31548().method_67532() != selectedSlot2) {
            if (!CombatTickBudget.checkCondition2()) {
               return false;
            }

            this.clientPlayerEntity.method_31548().method_61496(selectedSlot2);
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess52.getInteractionManager(mc))
               .mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
            this.selectedSlot = selectedSlot2;
         } else {
            ThreadLocalRandom.current().nextInt(8);
         }

         long currentTick22 = ActionSchedulers.getCurrentTick22();
         setBooleanState3(this, true);
         ActionSchedulers.schedule2(this.object, () -> this.updateStateForItem(item, currentTick22), () -> this.updateState7());
         return true;
      } else {
         return false;
      }
   }

   public void updateStateForAfter(MovementSendEvent.After after) {
      setBooleanState5(this, true);
      setYaw3(this, after.yaw());
      setFloatState(this, after.pitch());
   }

   private boolean testPearlCatchSolution(int intValue, PearlCatchSolution pearlCatchSolution2) {
      if (CombatTickBudget.checkCondition4() && !this.clientPlayerEntity.method_6115()) {
         ThreadLocalRandom.current().nextInt(3);
         if (!this.checkCondition3(this.intState5) && !this.checkCondition() && !getBooleanState3(this)) {
            MovementSnapshot movementSnapshot = this.createMovementSnapshot();
            PearlCatchSolution pearlCatchSolution3 = this.computePearlCatchSolutionForMovementSnapshot(intValue, movementSnapshot);
            if (pearlCatchSolution3 != null && !(pearlCatchSolution3.getConfidence2() < this.pearlCatchOptions.getMinConfidence2())) {
               if (pearlCatchSolution2 != null && intValue < getPearlCatchOptions(this).max()) {
                  double doubleValue = pearlCatchSolution3.computeDouble();
                  if (doubleValue < 0.9) {
                     double doubleValue2 = pearlCatchSolution2.computeDouble();
                     double doubleValue3 = pearlCatchSolution3.computeDouble();
                     if (doubleValue2 > doubleValue3 + 0.1) {
                        return false;
                     }
                  }
               }

               if (!this.checkCondition8(pearlCatchSolution3.getYaw(), pearlCatchSolution3.getPitch(), 180.0F)) {
                  ThreadLocalRandom.current().nextInt(17);
                  return false;
               }

               PearlCatchSolution pearlCatchSolution4 = PearlCatchSolver.computePearlCatchSolutionForWorld(
                  MinecraftClientAccess52.getWorld(mc),
                  getClientPlayerEntity(this),
                  getProjectilePath(this),
                  intValue,
                  movementSnapshot,
                  this.clientPlayerEntity.method_36454(),
                  this.clientPlayerEntity.method_36455(),
                  this.pearlCatchOptions.getMaxCatch2()
               );
               if (pearlCatchSolution4 != null && !(pearlCatchSolution4.getConfidence2() < getPearlCatchOptions(this).getMinConfidence2())) {
                  if (!this.testItem2(this.intState5, class_1802.field_49098)) {
                     return false;
                  }

                  setPearlCatchSolution(this, pearlCatchSolution4);
                  setFlickState(this, FlickState.DONE);
                  return true;
               }

               return false;
            }

            return false;
         }
      }

      return false;
   }

   public static void setIntegerSet(PearlCatchController pearlCatchController, Set integerSet2) {
      pearlCatchController.integerSet = integerSet2;
   }

   private void updateState13() {
      if (CombatTickBudget.checkCondition4() && !this.checkCondition() && !this.checkCondition3(getIntState4(this))) {
         ThreadLocalRandom.current().nextInt(13);
         if (!this.checkCondition3(getIntState5(this))) {
            if (getPearlCatchOptions(this).getMacro()) {
               if (!this.testItem2(this.intState4, class_1802.field_8634)) {
                  ThreadLocalRandom.current().nextInt(17);
                  this.updateState12("Pearl use refused");
                  return;
               }

               setFlickState(this, FlickState.FLICK);
               setCurrentTick225(this, ActionSchedulers.getCurrentTick22());
               return;
            }

            if (!this.checkCondition8(this.computeFloat3(), this.computeFloat(), getPearlCatchOptions(this).getFlickSpeed2())) {
               this.updateState12("Look held elsewhere");
               return;
            }

            ThreadLocalRandom.current().nextInt(17);
            float yaw = getClientPlayerEntity(this).method_36454();
            float pitch = this.clientPlayerEntity.method_36455();
            ProjectilePath projectilePath2 = ProjectileSimulator.computeProjectileSimulatorForWorld(
                  MinecraftClientAccess52.getWorld(mc), this.clientPlayerEntity, yaw, pitch, this.vec3d, null
               )
               .computeProjectilePath(160);
            PearlCatchSolution pearlCatchSolution2 = this.computePearlCatchSolutionForProjectilePath(projectilePath2, 0, yaw, pitch);
            if (pearlCatchSolution2 == null) {
               this.updateState12("No catch for this look");
               return;
            }

            HashSet hashSet = new HashSet();

            for (class_1297 entity : MinecraftClientAccess52.getWorld(mc).method_18112()) {
               if (entity instanceof class_1684) {
                  hashSet.add(entity.method_5628());
               }
            }

            this.integerSet = Set.copyOf(hashSet);
            this.atomicReference.set(null);
            this.id = getClientPlayerEntity(this).method_5628();
            if (!this.testItem2(getIntState4(this), class_1802.field_8634)) {
               this.updateState12("Pearl use refused");
               return;
            }

            this.flickState = FlickState.FLICK;
            this.currentTick225 = ActionSchedulers.getCurrentTick22();
            setProjectilePath(this, projectilePath2);
            this.booleanState4 = false;
            setIntState(this, -1);
            this.pearlCatchSolution = pearlCatchSolution2;
            return;
         }
      }

      if (getFlickState(this) == FlickState.IDLE) {
         this.updateState6();
      }
   }

   private boolean checkCondition9() {
      if (this.intState < 0) {
         return false;
      }

      class_1297 entityById = MinecraftClientAccess52.getWorld(mc).method_8469(getIntState(this));
      return entityById == null || entityById.method_31481();
   }

   public static FlickState getFLICK() {
      return FlickState.FLICK;
   }

   public static void setBooleanState4(PearlCatchController pearlCatchController, boolean booleanState42) {
      pearlCatchController.booleanState4 = booleanState42;
   }

   private void updateStateForItem(class_1792 item, long longValue) {
      setBooleanState3(this, false);
      if (!this.testItem(item, longValue)) {
         String string2;
         if (item == class_1802.field_8634) {
            string2 = "Pearl use failed";
         } else {
            ThreadLocalRandom.current().nextInt(9);
            ThreadLocalRandom.current().nextInt(10);
            string2 = "Charge use failed";
         }

         this.updateState12(string2);
      }
   }
}
