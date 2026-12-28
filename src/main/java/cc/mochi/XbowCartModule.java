package cc.mochi;

import cc.mochi.event.impl.network.DisconnectEvent;
import cc.mochi.event.impl.player.MovementSendEvent;
import cc.mochi.event.impl.player.TickEndEvent;
import cc.mochi.event.impl.player.TickEvent;
import cc.mochi.event.impl.world.WorldChangeEvent;
import cc.mochi.mixin.ClientPlayerInteractionManagerMixin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1701;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_2241;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4770;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_239.class_240;

public final class XbowCartModule extends Module {
   private XbowCartState xbowCartState;
   private int intState;
   private class_243 vec3d;
   private float pitch2;
   private long longState;
   private final DoubleSetting doubleSetting;
   private final KeybindSetting activationKeySetting;
   private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Silent", "Silent", "Legit");
   private int intState2;
   private ShotAngle shotAngle;
   private final BooleanSetting silentSwapSetting;
   private class_243 vec3d2;
   private long currentTick222;
   private boolean booleanState;
   private final BooleanSetting safeFallbackSetting;
   private class_2338 blockPos;
   private class_2338 blockPos2;
   private final BooleanSetting safeModeSetting;
   private long longState2;
   private int intState3;
   private final List<Integer> integerList;
   private class_243 vec3d3;
   private class_638 clientWorld;
   private BlockPlacementPlan blockPlacementPlan;
   private int intState4;
   private class_746 clientPlayerEntity;
   private RotationProfile rotationProfile;
   private boolean on2;
   private float yaw2;
   private class_1792 item;
   private long currentTick223;

   private boolean testItemStack(class_1799 itemStack) {
      if (getItem(this) != null) {
         if (itemStack.method_31574(this.item)) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(4);
      } else {
         ThreadLocalRandom.current().nextInt(17);
      }

      return false;
   }

   public static XbowCartState getXbowCartState(XbowCartModule xbowCartModule) {
      return xbowCartModule.xbowCartState;
   }

   public static KeybindSetting getActivationKeySetting(XbowCartModule xbowCartModule) {
      return xbowCartModule.activationKeySetting;
   }

   public static XbowCartState getFIRE() {
      return XbowCartState.FIRE;
   }

   public static class_2338 getBlockPos(XbowCartModule xbowCartModule) {
      return xbowCartModule.blockPos;
   }

   private boolean checkCondition() {
      ThreadLocalRandom.current().nextInt(12);
      return this.computeItemStack2() == null || !mc.field_1687.method_8320(this.blockPos).method_45474();
   }

   public static class_2338 getBlockPos2(XbowCartModule xbowCartModule) {
      return xbowCartModule.blockPos2;
   }

   private int computeIntForPredicate(Predicate predicate, boolean booleanValue) {
      int intValue = InventoryUtils.computeInt();
      if (intValue >= 0 && predicate.test(MinecraftClientAccess53.getPlayer(mc).method_31548().method_5438(intValue))) {
         return intValue;
      } else {
         return booleanValue ? InventoryUtils.computeIntForPredicate(predicate) : InventoryUtils.computeIntForPredicate2(predicate);
      }
   }

   private class_3965 computeBlockHitResultForXbowCartState(XbowCartState xbowCartState2) {
      ThreadLocalRandom.current().nextInt(10);

      return switch (xbowCartState2) {
         case RAIL -> this.computeBlockHitResult3();
         case CART -> this.computeBlockHitResult4();
         case SLAB -> this.computeBlockHitResult();
         case FIRE -> this.computeBlockHitResult2();
         default -> null;
      };
   }

   private void updateStateForXbowCartState(XbowCartState xbowCartState2, long longState3) {
      class_746 player = mc.field_1724;
      if (this.isEnabled() && this.getCurrentTick22() == longState3) {
         if (this.longState2 == longState3) {
            if (this.xbowCartState == xbowCartState2
               && this.checkCondition10()
               && this.checkCondition3()
               && RotationManager.computeVec3d(this) != null
               && !player.method_6115()
               && InventoryUtils.computeInt() == getIntState(this)
               && this.computePredicateForXbowCartState(xbowCartState2).test(player.method_6047())
               && CombatTickBudget.checkCondition4()
               && !CombatTickBudget.getBooleanState5()
               && this.testXbowCartState2(xbowCartState2)) {
               boolean booleanValue;
               if (xbowCartState2 == XbowCartState.SHOOT) {
                  ThreadLocalRandom.current().nextInt(6);
                  booleanValue = this.checkCondition2();
               } else {
                  booleanValue = this.testXbowCartState(xbowCartState2);
               }

               boolean booleanValue2 = booleanValue;
               setLongState2(this, Long.MIN_VALUE);
               if (!booleanValue2) {
                  return;
               }

               this.longState = longState3;

               this.updateStateForXbowCartState3(switch (xbowCartState2) {
                  case RAIL -> XbowCartState.CART;
                  case CART -> this.computeXbowCartState();
                  case SLAB -> XbowCartState.FIRE;
                  case FIRE -> XbowCartState.SHOOT;
                  default -> XbowCartState.DONE;
               });
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(12);
         }
      }

      this.longState2 = Long.MIN_VALUE;
   }

   public static class_638 getClientWorld(XbowCartModule xbowCartModule) {
      return xbowCartModule.clientWorld;
   }

   public static void setShotAngle(XbowCartModule xbowCartModule, ShotAngle shotAngle2) {
      xbowCartModule.shotAngle = shotAngle2;
   }

   public static void setLongState2(XbowCartModule xbowCartModule, long longState22) {
      xbowCartModule.longState2 = longState22;
   }

   public static XbowCartState getRAIL() {
      return XbowCartState.RAIL;
   }

   public static XbowCartState getIDLE() {
      return XbowCartState.IDLE;
   }

   private class_243 computeVec3d() {
      class_746 player = mc.field_1724;
      return CartExplosionPlanner.computeVec3dForVec3d(
         new class_243(player.method_23317(), player.method_23318(), player.method_23321()), player.method_18381(player.method_18376())
      );
   }

   private boolean testBlockHitResult(class_3965 blockHitResult, class_2338 blockPos3) {
      if (blockHitResult != null
         && blockHitResult.method_17783() == MinecraftClientAccess53.getBLOCK()
         && blockHitResult.method_17777().equals(blockPos3)
         && blockHitResult.method_17780() == class_2350.field_11036
         && getBlockPos2(this).equals(BlockInteractUtils.computeBlockPosForBlockHitResult(blockHitResult))) {
         ThreadLocalRandom.current().nextInt(9);
         return true;
      } else {
         return false;
      }
   }

   public static BlockPlacementPlan getBlockPlacementPlan(XbowCartModule xbowCartModule) {
      return xbowCartModule.blockPlacementPlan;
   }

   public static int getIntState3(XbowCartModule xbowCartModule) {
      return xbowCartModule.intState3;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState5(true);
      setCurrentTick222(this, Long.MIN_VALUE);
   }

   public static float getPitch2(XbowCartModule xbowCartModule) {
      return xbowCartModule.pitch2;
   }

   @Override
   public void onEnable() {
      this.updateState4();
      this.currentTick222 = Long.MIN_VALUE;
      this.booleanState = this.checkCondition5();
   }

   @EventHandler(priority = -100)
   private void onTick(TickEvent tickEvent) {
      if (HotbarSelectionManager.getBooleanState32()) {
         HotbarSelectionManager.updateState2();
      }

      boolean booleanState2 = this.checkCondition5();
      byte byteValue;
      if (booleanState2 && !this.booleanState) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      this.booleanState = booleanState2;
      if (getXbowCartState(this) == XbowCartState.IDLE) {
         if (byteValue2 == 0) {
            return;
         }

         if (!this.checkCondition3() || RotationManager.computeVec3d(this) != null || HotbarSwapSession.checkCondition()) {
            return;
         }

         this.updateState2();
         if (getXbowCartState(this) == XbowCartState.IDLE) {
            return;
         }
      }

      if (!this.checkCondition10() || !mc.field_1724.method_5805()) {
         this.updateState5(true);
      } else if (getXbowCartState(this) == XbowCartState.DONE) {
         long longValue = this.getCurrentTick22() - this.currentTick223;
         if (longValue <= 6L && this.checkCondition3() && this.testBlockPos2(getBlockPos2(this))) {
            this.vec3d3 = CartExplosionPlanner.computeBoxForWorld(MinecraftClientAccess53.getWorld(mc), this.blockPos2).method_1005();
            this.updateStateForList(
               ProjectileAimPlanner.computeListForWorld3(MinecraftClientAccess53.getWorld(mc), MinecraftClientAccess53.getPlayer(mc), 1, this.yaw2), true
            );
         } else {
            this.updateState6();
         }
      } else {
         long currentTick22 = this.getCurrentTick22();
         if (this.longState2 != Long.MIN_VALUE && this.longState2 < currentTick22) {
            setLongState2(this, Long.MIN_VALUE);
         }

         if (currentTick22 - this.currentTick223 <= this.computeInt2()
            && this.checkCondition3()
            && !mc.field_1724.method_6115()
            && InventoryUtils.computeInt() == this.intState) {
            this.updateState();
            if (getXbowCartState(this) == XbowCartState.SHOOT) {
               if (InventoryUtils.computeIntForPredicate(objectValue -> testItemStack2((class_1799)objectValue)) < 0) {
                  this.updateState6();
                  return;
               }

               byteValue = 10;
               ThreadLocalRandom.current().nextInt(3);
            }

            List list = ProjectileAimPlanner.computeListForWorld3(MinecraftClientAccess53.getWorld(mc), mc.field_1724, 1, this.yaw2);
            if (!this.testList(list)) {
               this.updateState6();
            } else {
               int intValue = this.computeInt();
               if (intValue >= 0
                  && !this.computePredicateForXbowCartState(this.xbowCartState)
                     .test(MinecraftClientAccess53.getPlayer(mc).method_31548().method_5438(intValue))) {
                  HotbarSelectionManager.updateState(this);
               } else {
                  HotbarSelectionManager.updateState3(this);
                  if (this.xbowCartState != XbowCartState.SHOOT) {
                     this.updateStateForList(list, true);
                  } else if (!this.testVec3d(
                     new class_243(
                        mc.field_1724.method_23317(),
                        MinecraftClientAccess53.getPlayer(mc).method_23318(),
                        MinecraftClientAccess53.getPlayer(mc).method_23321()
                     )
                  )) {
                     int intValue2 = list.size();
                     this.updateStateForBox((class_238)list.get(Math.min(1, intValue2 - 1)));
                  }
               }
            }
         } else {
            this.updateState6();
         }
      }
   }

   private boolean testBlockPos(class_2338 blockPos3) {
      class_238 box = new class_238(blockPos3);
      Iterator iterator = this.computeList().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(16);
         class_238 box2 = (class_238)iterator.next();
         if (box.method_994(box2)) {
            return true;
         }
      }

      return false;
   }

   private class_3965 computeBlockHitResult() {
      class_1799 itemStack = this.computeItemStack2();
      if (itemStack != null && itemStack.method_7909() instanceof class_1747 var2) {
         class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResult2();
         if (testBlockHitResult2(blockHitResult)
            && CartExplosionPlanner.testWorld4(mc.field_1687, MinecraftClientAccess53.getPlayer(mc), var2, itemStack, getBlockPos(this), blockHitResult)) {
            class_2680 blockState = MinecraftClientAccess53.getWorld(mc).method_8320(blockHitResult.method_17777());
            if (!blockState.method_31709() && !blockState.method_26164(MinecraftClientAccess53.getRAILS())) {
               double x = getBlockPos(this).method_10263();
               double y = getBlockPos(this).method_10264();
               double z = this.blockPos.method_10260();
               double doubleValue = this.blockPos.method_10263() + 1;
               double y2 = this.blockPos.method_10264();
               class_238 box = new class_238(x, y, z, doubleValue, y2 + 0.5, getBlockPos(this).method_10260() + 1);
               class_238 boundingBox = MinecraftClientAccess53.getPlayer(mc).method_5829();
               class_238 box2 = boundingBox.method_989(
                  MinecraftClientAccess53.getPlayer(mc).field_6014 - mc.field_1724.method_23317(),
                  MinecraftClientAccess53.getPlayer(mc).field_6036 - MinecraftClientAccess53.getPlayer(mc).method_23318(),
                  MinecraftClientAccess53.getPlayer(mc).field_5969 - mc.field_1724.method_23321()
               );
               return !box.method_994(boundingBox) && !box.method_994(box2) ? blockHitResult : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState5(true);
      setCurrentTick222(this, Long.MIN_VALUE);
   }

   public static XbowCartState getDONE() {
      return XbowCartState.DONE;
   }

   private static boolean isOf(class_1799 itemStack) {
      return itemStack.method_31574(class_1802.field_8069);
   }

   private boolean checkCondition2() {
      class_746 player13 = MinecraftClientAccess53.getPlayer(mc);
      class_1799 mainHandStack = player13.method_6047();
      if (testItemStack2(mainHandStack) && !player13.method_7357().method_7904(mainHandStack)) {
         class_1269 actionResult = mc.field_1761.method_2919(player13, MinecraftClientAccess53.getMAIN_HAND());
         CombatTickBudget.enableBooleanState4();
         if (!(actionResult instanceof class_9860)) {
            return false;
         }

         updateStateForActionResult(actionResult);
         return true;
      } else {
         return false;
      }
   }

   @EventHandler
   private void onTickEnd(TickEndEvent tickEndEvent) {
      if (this.checkCondition8() && this.checkCondition10()) {
         int intState22 = this.computeInt();
         if (intState22 >= 0) {
            Predicate predicate = this.computePredicateForXbowCartState(getXbowCartState(this));
            if (!predicate.test(mc.field_1724.method_31548().method_5438(intState22))
               && HotbarSelectionManager.checkCondition2()
               && !CombatTickBudget.checkCondition()) {
               if (!mc.field_1724.method_6115()) {
                  if (InventoryUtils.computeInt() == intState22) {
                     int intValue2 = InventoryUtils.computeIntForPredicate(predicate);
                     if (intValue2 >= 0 && intValue2 != intState22) {
                        if (InventoryUtils.checkCondition2(intValue2, intState22)) {
                           getIntegerList(this).add(intValue2);
                           setIntState2(this, intState22);
                        }

                        return;
                     }

                     return;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(15);
               }
            }
         }
      }
   }

   public static ShotAngle getShotAngle(XbowCartModule xbowCartModule) {
      return xbowCartModule.shotAngle;
   }

   public static void setIntState4(XbowCartModule xbowCartModule, int intState42) {
      xbowCartModule.intState4 = intState42;
   }

   private static boolean testItemStack2(class_1799 itemStack) {
      if (!itemStack.method_31574(class_1802.field_8399)) {
         return false;
      }

      class_9278 chargedProjectilesComponent = (class_9278)itemStack.method_58694(MinecraftClientAccess53.getCHARGED_PROJECTILES());
      if (chargedProjectilesComponent != null) {
         ThreadLocalRandom.current().nextInt(13);
         if (!chargedProjectilesComponent.method_57442() && !chargedProjectilesComponent.method_57438(MinecraftClientAccess53.getFIREWORK_ROCKET())) {
            return true;
         }
      }

      return false;
   }

   public static class_1792 getItem(XbowCartModule xbowCartModule) {
      return xbowCartModule.item;
   }

   public static int getIntState(XbowCartModule xbowCartModule) {
      return xbowCartModule.intState;
   }

   private void updateState() {
      while (true) {
         XbowCartState cart2 = switch (getXbowCartState(this)) {
            case RAIL -> {
               if (this.testBlockPos3(this.blockPos2)) {
                  ThreadLocalRandom.current().nextInt(16);
                  yield XbowCartState.CART;
               } else {
                  yield null;
               }
            }
            case CART -> {
               if (this.testBlockPos2(getBlockPos2(this))) {
                  yield this.computeXbowCartState();
               } else {
                  yield null;
               }
            }
            case SLAB -> CartExplosionPlanner.testWorld3(mc.field_1687, this.blockPos) ? XbowCartState.FIRE : null;
            case FIRE -> MinecraftClientAccess53.getWorld(mc).method_8320(this.blockPlacementPlan.getCell2()).method_26164(class_3481.field_21952)
               ? XbowCartState.SHOOT
               : null;
            default -> null;
         };
         if (cart2 == null) {
            return;
         }

         this.updateStateForXbowCartState3(cart2);
      }
   }

   private static boolean isOf2(class_1799 itemStack) {
      return itemStack.method_31574(class_1802.field_8884);
   }

   private class_1799 computeItemStack(boolean booleanValue) {
      class_1799 stack2 = null;
      byte byteValue;
      if (booleanValue) {
         byteValue = 36;
      } else {
         byteValue = 9;
      }

      byte byteValue2 = byteValue;

      for (int intValue = 0; intValue < byteValue2; intValue++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (stack.method_31573(MinecraftClientAccess53.getWOODEN_SLABS())) {
            if (stack.method_7909() instanceof class_1747 var6) {
               if (CartExplosionPlanner.testBlockState(var6.method_7711().method_9564())) {
                  return stack;
               }

               if (stack2 == null) {
                  stack2 = stack;
               }
            } else {
               byteValue = 4;
               ThreadLocalRandom.current().nextInt(3);
            }
         }
      }

      return stack2;
   }

   public static long getLongState2(XbowCartModule xbowCartModule) {
      return xbowCartModule.longState2;
   }

   private boolean testBlockPos2(class_2338 blockPos3) {
      return !MinecraftClientAccess53.getWorld(mc)
         .method_8390(class_1701.class, new class_238(blockPos3).method_1014(0.05), tntMinecartEntity -> tntMinecartEntity.method_5805())
         .isEmpty();
   }

   private class_1799 computeItemStack2() {
      Predicate predicate = this.computePredicateForXbowCartState(XbowCartState.SLAB);
      int intValue = this.computeIntForPredicate(predicate, false);
      return intValue < 0 ? null : mc.field_1724.method_31548().method_5438(intValue);
   }

   private boolean checkCondition3() {
      return mc.field_1724 != null
         && MinecraftClientAccess53.getWorld(mc) != null
         && mc.field_1761 != null
         && MinecraftClientAccess53.getCurrentScreen(mc) == null
         && !mc.method_1493()
         && MinecraftClientAccess53.getPlayer(mc).method_5805()
         && !mc.field_1724.method_5765()
         && mc.field_1761.method_2920() != class_1934.field_9219;
   }

   private boolean testList(List list) {
      class_746 player16 = MinecraftClientAccess53.getPlayer(mc);
      class_243 vec3d4 = ProjectileAimPlanner.createVec3d(player16, (class_238)list.get(Math.min(1, list.size() - 1)));
      class_238 box = CartExplosionPlanner.computeBoxForBlockPos(this.blockPos2);
      if (this.xbowCartState == XbowCartState.SLAB && this.checkCondition()) {
         ThreadLocalRandom.current().nextInt(3);
         if (this.checkCondition4()) {
            return this.testList(list);
         }
      }
      BlockAim blockAim2 = switch (getXbowCartState(this)) {
         case RAIL -> !ProjectileAimPlanner.testWorld(MinecraftClientAccess53.getWorld(mc), getBlockPos2(this))
            ? null
            : ProjectileAimPlanner.computeBlockAimForWorld3(
               mc.field_1687, player16, vec3d4, getBlockPos2(this).method_10074(), class_2350.field_11036, this.blockPos2, this.yaw2
            );
         case CART -> {
            if (!this.testBlockPos3(getBlockPos2(this))) {
               yield null;
            } else {
               class_638 world = mc.field_1687;
               class_2338 blockPos22 = this.blockPos2;
               yield ProjectileAimPlanner.computeBlockAimForWorld2(world, player16, vec3d4, blockPos22, 0.0625, getYaw2(this));
            }
         }
         case SLAB -> {
            class_1799 itemStack = this.computeItemStack2();
            if (itemStack != null && mc.field_1687.method_8320(this.blockPos).method_45474()) {
               yield CartExplosionPlanner.computeBlockAimForWorld(mc.field_1687, player16, vec3d4, getBlockPos(this), itemStack, getYaw2(this), List.of(box));
            } else {
               yield null;
            }
         }
         case FIRE -> {
            if (!this.checkCondition7() && !this.checkCondition9()) {
               yield null;
            } else {
               yield CartExplosionPlanner.computeBlockAimForWorld2(mc.field_1687, player16, vec3d4, this.blockPlacementPlan, getYaw2(this), List.of(box));
            }
         }
         default -> null;
      };
      if (getXbowCartState(this) == XbowCartState.SHOOT) {
         if (!mc.field_1687.method_8320(this.blockPlacementPlan.getCell2()).method_26164(MinecraftClientAccess53.getFIRE())) {
            this.updateStateForXbowCartState3(XbowCartState.FIRE);
            return this.testList(list);
         } else {
            return true;
         }
      } else {
         if (blockAim2 != null) {
            setVec3d3(this, blockAim2.getPoint2());
         }

         if (this.xbowCartState == XbowCartState.SLAB) {
            this.intState4 = blockAim2 != null ? 0 : this.intState4 + 1;
            if (getIntState4(this) >= 6) {
               if (this.checkCondition4()) {
                  return this.testList(list);
               }
            } else {
               ThreadLocalRandom.current().nextInt(16);
            }
         }

         return blockAim2 != null || this.checkCondition6();
      }
   }

   private boolean checkCondition4() {
      if (!this.safeFallbackSetting.isOn()) {
         return false;
      } else {
         class_2338 blockPos9 = getBlockPos(this);
         class_1792 item2 = getItem(this);
         this.blockPos = null;
         setItem(this, null);
         if (!this.checkCondition9()) {
            setBlockPos(this, blockPos9);
            setItem(this, item2);
            return false;
         } else {
            this.updateStateForXbowCartState3(XbowCartState.FIRE);
            return true;
         }
      }
   }

   private void updateState2() {
      class_746 clientPlayerEntity2 = mc.field_1724;
      if (this.currentTick222 == Long.MIN_VALUE) {
         this.yaw2 = clientPlayerEntity2.method_36454();
         this.pitch2 = clientPlayerEntity2.method_36455();
      }

      class_2338 blockPos22 = this.computeBlockPos();
      if (blockPos22 != null) {
         boolean booleanValue = this.testBlockPos3(blockPos22);
         if (!booleanValue
            && (
               !ProjectileAimPlanner.testWorld(mc.field_1687, blockPos22)
                  || ProjectileAimPlanner.computeBlockAimForWorld3(
                        mc.field_1687,
                        clientPlayerEntity2,
                        clientPlayerEntity2.method_33571(),
                        blockPos22.method_10074(),
                        MinecraftClientAccess53.getUP(),
                        blockPos22,
                        this.yaw2
                     )
                     == null
            )) {
            return;
         }

         boolean booleanValue2 = this.testBlockPos2(blockPos22);
         List list = this.computeList();
         class_238 box = CartExplosionPlanner.computeBoxForBlockPos(blockPos22);

         for (class_238 box2 : list) {
            if (box2.method_994(box)) {
               ThreadLocalRandom.current().nextInt(10);
               return;
            }
         }

         if (booleanValue || this.computeIntForBlockPos(blockPos22) >= 0) {
            if (!booleanValue2) {
               Predicate predicate = objectValue -> isOf((class_1799)objectValue);
               if (this.computeIntForPredicate(predicate, false) < 0) {
                  return;
               }
            }

            if (this.computeIntForPredicate(objectValue2 -> isOf2((class_1799)objectValue2), false) >= 0) {
               this.item = null;
               boolean on = getSafeModeSetting(this).isOn();
               class_1799 itemStack = on ? this.computeItemStack(false) : null;
               CartCollisionScene cartCollisionScene = new CartCollisionScene(blockPos22, null, null, box, list);
               CartExplosionPlan cartExplosionPlan = on && itemStack == null
                  ? null
                  : CartExplosionPlanner.computeCartExplosionPlanForWorld(
                     MinecraftClientAccess53.getWorld(mc),
                     clientPlayerEntity2,
                     cartCollisionScene,
                     itemStack,
                     this.computeVec3d(),
                     clientPlayerEntity2.method_33571(),
                     this.yaw2
                  );
               if (cartExplosionPlan == null && on && this.safeFallbackSetting.isOn()) {
                  itemStack = null;
                  cartExplosionPlan = CartExplosionPlanner.computeCartExplosionPlanForWorld(
                     mc.field_1687, clientPlayerEntity2, cartCollisionScene, null, this.computeVec3d(), clientPlayerEntity2.method_33571(), this.yaw2
                  );
               }

               if (cartExplosionPlan == null) {
                  return;
               }

               if (itemStack != null) {
                  setItem(this, itemStack.method_7909());
               }

               this.clientPlayerEntity = clientPlayerEntity2;
               setClientWorld(this, MinecraftClientAccess53.getWorld(mc));
               this.blockPos2 = blockPos22;
               setBlockPos(this, cartExplosionPlan.getSlab() == null ? null : cartExplosionPlan.getSlab().getCell2());
               setBlockPlacementPlan(this, cartExplosionPlan.getFire2());
               this.on2 = this.silentSwapSetting.isOn();
               int intState32 = InventoryUtils.computeInt();
               setIntState(this, intState32);
               this.intState3 = intState32;
               if (this.on2) {
                  HotbarSwapCoordinator.updateStateForClientPlayerEntity(this, clientPlayerEntity2, getClientWorld(this), this.intState3);
               }

               getIntegerList(this).clear();
               this.longState2 = Long.MIN_VALUE;
               this.longState = Long.MIN_VALUE;
               RotationProfile rotationProfile2 = RotationProfile.createRotationProfile();
               double doubleValue = RotationSpeedScale.toPercentage(this.doubleSetting.getValue());
               RotationProfile rotationProfile3 = rotationProfile2.withMaxRotationSpeed(doubleValue * 21.6)
                  .computeRotationProfile10(1.0)
                  .withSilentAim(this.modeSetting.equals("Silent"));
               RotationProfile rotationProfile4 = rotationProfile3.computeRotationProfile7(true);
               this.rotationProfile = rotationProfile4.computeRotationProfile4(0.0).computeRotationProfile3(0.0).computeRotationProfile9(0L);
               this.updateStateForXbowCartState3(booleanValue ? (booleanValue2 ? this.computeXbowCartState() : XbowCartState.CART) : XbowCartState.RAIL);
               return;
            }
         }
      }
   }

   private int computeInt() {
      return getXbowCartState(this) == XbowCartState.SHOOT
            && InventoryUtils.computeIntForPredicate2(objectValue -> testItemStack2((class_1799)objectValue)) < 0
         ? getIntState(this)
         : -1;
   }

   public static List<Integer> getIntegerList(XbowCartModule xbowCartModule) {
      return xbowCartModule.integerList;
   }

   private int computeInt2() {
      double doubleValue = Math.max(1.0, RotationSpeedScale.toPercentage(getDoubleSetting(this).getValue()) * 21.6 * 0.05);
      return 12 + (int)Math.ceil(180.0 / doubleValue) + (getXbowCartState(this) == XbowCartState.SHOOT ? 12 : 0);
   }

   public static XbowCartState getSHOOT() {
      return XbowCartState.SHOOT;
   }

   public static RotationProfile getRotationProfile(XbowCartModule xbowCartModule) {
      return xbowCartModule.rotationProfile;
   }

   public static class_746 getClientPlayerEntity(XbowCartModule xbowCartModule) {
      return xbowCartModule.clientPlayerEntity;
   }

   public static void setVec3d(XbowCartModule xbowCartModule, class_243 vec3d4) {
      xbowCartModule.vec3d = vec3d4;
   }

   private static float computeFloat() {
      return RotationMath.computeFloat2((Double)mc.field_1690.method_42495().method_41753());
   }

   private boolean checkCondition5() {
      int keyCode = getActivationKeySetting(this).getKeyCode();
      return keyCode != -1 && keyCode != 0 && mc.field_1755 == null ? KeybindUtils.checkCondition2(keyCode) : false;
   }

   private static boolean testBlockHitResult2(class_3965 blockHitResult) {
      ThreadLocalRandom.current().nextInt(15);
      return blockHitResult != null
         && blockHitResult.method_17783() == class_240.field_1332
         && BlockInteractUtils.computeHitResult2() instanceof class_3965 var1
         && var1.method_17783() == MinecraftClientAccess53.getBLOCK()
         && var1.method_17777().equals(blockHitResult.method_17777())
         && var1.method_17780() == blockHitResult.method_17780();
   }

   public static void setCurrentTick222(XbowCartModule xbowCartModule, long currentTick2222) {
      xbowCartModule.currentTick222 = currentTick2222;
   }

   public static float getYaw2(XbowCartModule xbowCartModule) {
      return xbowCartModule.yaw2;
   }

   @Override
   public void onDisable() {
      if (getXbowCartState(this) != XbowCartState.IDLE) {
         ThreadLocalRandom.current().nextInt(3);
         this.updateState6();
      } else {
         this.updateState5(false);
         ThreadLocalRandom.current().nextInt(9);
      }
   }

   private long getCurrentTick22() {
      return ActionSchedulers.getCurrentTick22();
   }

   public static long getLongState(XbowCartModule xbowCartModule) {
      return xbowCartModule.longState;
   }

   public static void setItem(XbowCartModule xbowCartModule, class_1792 item2) {
      xbowCartModule.item = item2;
   }

   private boolean checkCondition6() {
      return switch (this.xbowCartState) {
         case RAIL -> ProjectileAimPlanner.testWorld(mc.field_1687, this.blockPos2) ? 1 : 0;
         case CART -> this.testBlockPos3(this.blockPos2) ? 1 : 0;
         case SLAB -> {
            int intValue = 17;
            ThreadLocalRandom.current().nextInt(9);
            yield mc.field_1687.method_8320(getBlockPos(this)).method_45474() ? 1 : 0;
         }
         case FIRE -> this.checkCondition7() ? 1 : 0;
         default -> 1;
      } != 0;
   }

   private boolean checkCondition7() {
      if (class_4770.method_30032(
         MinecraftClientAccess53.getWorld(mc), getBlockPlacementPlan(this).getCell2(), MinecraftClientAccess53.getPlayer(mc).method_5735()
      )) {
         if (!this.testBlockPos(this.blockPlacementPlan.getCell2())) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(7);
      }

      ThreadLocalRandom.current().nextInt(7);
      return false;
   }

   private void updateStateForBox(class_238 box) {
      class_746 player = mc.field_1724;
      if (MinecraftClientAccess53.getWorld(mc).method_8320(getBlockPlacementPlan(this).getCell2()).method_26164(class_3481.field_21952)) {
         double doubleValue = (MinecraftClientAccess53.getMinX(box) + MinecraftClientAccess53.getMaxX(box)) / 2.0;
         double minY = box.field_1322;
         double doubleValue2 = box.field_1321 + box.field_1324;
         class_243 vec3d4 = new class_243(doubleValue, minY, doubleValue2 / 2.0);
         class_243 vec3d5 = CartExplosionPlanner.computeVec3dForVec3d(vec3d4, player.method_18381(player.method_18376()));
         RotationStep rotationStep = new RotationStep(getYaw2(this), getPitch2(this), computeFloat());
         setShotAngle(
            this,
            CartExplosionPlanner.computeShotAngleForWorld(
               mc.field_1687, player, vec3d5, this.blockPos2, this.blockPlacementPlan.getCell2(), null, this.yaw2, rotationStep
            )
         );
         class_243 vec3d6;
         if (this.shotAngle != null) {
            vec3d6 = CartExplosionPlanner.computeVec3d(this.shotAngle.getYaw(), this.shotAngle.getPitch());
         } else {
            vec3d6 = CartExplosionPlanner.computeBoxForWorld(mc.field_1687, getBlockPos2(this)).method_1005().method_1020(player.method_33571()).method_1029();
         }

         class_243 vec3d62 = vec3d6;
         setVec3d(this, vec3d62);
         RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> computeVec3dForVec3d(vec3d62), this.rotationProfile);
         RotationManager.updateState11(this, this.yaw2, this.pitch2);
      }
   }

   private boolean testXbowCartState(XbowCartState xbowCartState2) {
      class_3965 blockHitResult = this.computeBlockHitResultForXbowCartState(xbowCartState2);
      if (blockHitResult == null) {
         ThreadLocalRandom.current().nextInt(13);
         return false;
      }

      int intValue = 19;
      ThreadLocalRandom.current().nextInt(16);
      class_1792 item2 = mc.field_1724.method_6047().method_7909();
      class_1269 actionResult = MinecraftClientAccess53.getInteractionManager(mc)
         .method_2896(mc.field_1724, MinecraftClientAccess53.getMAIN_HAND(), blockHitResult);

      int intValue2 = switch (xbowCartState2) {
         case RAIL -> {
            if (item2 instanceof class_1747 var6 && MinecraftClientAccess53.getWorld(mc).method_8320(this.blockPos2).method_27852(var6.method_7711())) {
               yield 1;
            }

            yield 0;
         }
         default -> 1;
         case SLAB -> CartExplosionPlanner.testWorld3(MinecraftClientAccess53.getWorld(mc), getBlockPos(this)) ? 1 : 0;
         case FIRE -> MinecraftClientAccess53.getWorld(mc).method_8320(this.blockPlacementPlan.getCell2()).method_26164(class_3481.field_21952) ? 1 : 0;
      };
      if (actionResult.method_23665()) {
         if (intValue2 != 0) {
            updateStateForActionResult(actionResult);
            return true;
         }

         int var8 = 10;
         ThreadLocalRandom.current().nextInt(4);
      }

      return false;
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      this.currentTick222 = this.getCurrentTick22();
      setYaw2(this, after.yaw());
      setPitch2(this, after.pitch());
   }

   private boolean testBlockPos3(class_2338 blockPos3) {
      class_2680 blockState = mc.field_1687.method_8320(blockPos3);
      if (blockState.method_26204() instanceof class_2241 block2 && !((class_2768)blockState.method_11654(block2.method_9474())).method_11897()) {
         ThreadLocalRandom.current().nextInt(4);
         return true;
      } else {
         return false;
      }
   }

   public XbowCartModule() {
      super(
         "Xbow Cart", "Places a rail, TNT minecart and fire where you look, then fires a loaded crossbow through the fire into the cart", ModuleCategory.COMBAT
      );
      this.activationKeySetting = new KeybindSetting("Activation Key", -1, false);
      this.doubleSetting = new NormalizedRotationSpeedSetting(this, "Rotation Speed", 1.0, 10.0, 10.0, 1.0);
      this.safeModeSetting = new BooleanSetting("Safe Mode", false);
      this.safeFallbackSetting = new BooleanSetting("Safe Fallback", true);
      this.silentSwapSetting = new BooleanSetting("Silent Swap", false);
      this.xbowCartState = XbowCartState.IDLE;
      this.longState = Long.MIN_VALUE;
      this.longState2 = Long.MIN_VALUE;
      this.intState2 = -1;
      this.intState3 = -1;
      this.intState = -1;
      this.integerList = new ArrayList<>();
      this.currentTick222 = Long.MIN_VALUE;
      Setting[] settingArray = new Setting[]{
         this.modeSetting, this.activationKeySetting, this.doubleSetting, this.safeModeSetting, this.safeFallbackSetting, this.silentSwapSetting
      };
      this.addSettings(settingArray);
      this.safeFallbackSetting.setVisibility(() -> this.safeModeSetting.isOn());
   }

   public static BooleanSetting getSafeModeSetting(XbowCartModule xbowCartModule) {
      return xbowCartModule.safeModeSetting;
   }

   private static void updateStateForActionResult(class_1269 actionResult) {
      if (actionResult instanceof class_9860 actionResult2 && actionResult2.comp_2909() == MinecraftClientAccess53.getCLIENT()) {
         MinecraftClientAccess53.getPlayer(mc).method_6104(class_1268.field_5808);
         ThreadLocalRandom.current().nextInt(9);
      }
   }

   private static class_243 computeVec3dForVec3d(class_243 vec3d4) {
      class_243 eyePos;
      if (mc.field_1724 == null) {
         eyePos = null;
      } else {
         eyePos = MinecraftClientAccess53.getPlayer(mc).method_33571();
         eyePos = eyePos.method_1019(vec3d4.method_1021(10.0));
      }

      return eyePos;
   }

   public static void setPitch2(XbowCartModule xbowCartModule, float pitch22) {
      xbowCartModule.pitch2 = pitch22;
   }

   private static void updateState3(int intState5) {
      if (CombatTickBudget.checkCondition2() && mc.field_1761 != null) {
         InventoryUtils.updateState3(intState5);
         ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
         CombatTickBudget.setBooleanState222();
      } else {
         CombatTickBudget.updateState6(intState5);
      }
   }

   private static boolean returnFalse(class_1799 itemStack) {
      return false;
   }

   private boolean testXbowCartState2(XbowCartState xbowCartState2) {
      int intValue;
      if (xbowCartState2 == XbowCartState.SHOOT) {
         intValue = this.testVec3d(
               new class_243(
                  MinecraftClientAccess53.getPlayer(mc).field_6014,
                  MinecraftClientAccess53.getPlayer(mc).field_6036,
                  MinecraftClientAccess53.getPlayer(mc).field_5969
               )
            )
            ? 1
            : 0;
      } else {
         intValue = 9;
         ThreadLocalRandom.current().nextInt(8);
         if (this.computeBlockHitResultForXbowCartState(xbowCartState2) != null) {
            intValue = 1;
         } else {
            intValue = 0;
         }
      }

      return intValue != 0;
   }

   private boolean checkCondition8() {
      if (getXbowCartState(this) != XbowCartState.RAIL && this.xbowCartState != XbowCartState.CART) {
         if (getXbowCartState(this) != XbowCartState.SLAB) {
            if (getXbowCartState(this) != XbowCartState.FIRE && getXbowCartState(this) != XbowCartState.SHOOT) {
               return false;
            }
         } else {
            ThreadLocalRandom.current().nextInt(17);
         }
      }

      return true;
   }

   public static void setBlockPlacementPlan(XbowCartModule xbowCartModule, BlockPlacementPlan blockPlacementPlan2) {
      xbowCartModule.blockPlacementPlan = blockPlacementPlan2;
   }

   public static int getIntState4(XbowCartModule xbowCartModule) {
      return xbowCartModule.intState4;
   }

   public static void setYaw2(XbowCartModule xbowCartModule, float yaw22) {
      xbowCartModule.yaw2 = yaw22;
   }

   private XbowCartState computeXbowCartState() {
      XbowCartState xbowCartState2;
      if (getBlockPos(this) != null) {
         xbowCartState2 = XbowCartState.SLAB;
         ThreadLocalRandom.current().nextInt(14);
      } else {
         xbowCartState2 = XbowCartState.FIRE;
      }

      return xbowCartState2;
   }

   private void updateState4() {
      this.xbowCartState = XbowCartState.IDLE;
      this.clientPlayerEntity = null;
      this.clientWorld = null;
      setBlockPos(this, null);
      this.blockPos2 = null;
      setBlockPlacementPlan(this, null);
      setItem(this, null);
      this.vec3d3 = this.vec3d2 = this.vec3d = null;
      setShotAngle(this, null);
      this.rotationProfile = null;
      this.on2 = false;
      setIntState2(this, -1);
      setIntState3(this, this.intState = -1);
      getIntegerList(this).clear();
      setLongState2(this, this.longState = Long.MIN_VALUE);
   }

   private List computeList() {
      ThreadLocalRandom.current().nextInt(10);
      List list = ProjectileAimPlanner.computeListForWorld3(mc.field_1687, MinecraftClientAccess53.getPlayer(mc), 8, getYaw2(this));
      ArrayList arrayList = new ArrayList();

      for (byte byteValue = 0; byteValue < list.size(); byteValue = (byte)(byteValue + 2)) {
         ThreadLocalRandom.current().nextInt(11);
         arrayList.add((class_238)list.get(byteValue));
      }

      return arrayList;
   }

   public static boolean getOn2(XbowCartModule xbowCartModule) {
      return xbowCartModule.on2;
   }

   private void updateState5(boolean booleanValue) {
      ActionSchedulers.updateState4(this);
      if (booleanValue) {
         RotationManager.updateState(this);
      }

      HotbarSwapCoordinator.updateState(this);
      HotbarSelectionManager.updateState3(this);
      this.updateState4();
   }

   @EventHandler
   private void onBeforeMovement(MovementSendEvent.Before before) {
      long currentTick22 = this.getCurrentTick22();
      if (this.checkCondition8() && this.checkCondition10()) {
         int intValue = 16;
         ThreadLocalRandom.current().nextInt(8);
         if (getLongState2(this) != currentTick22) {
            if (getLongState(this) != currentTick22) {
               if (this.checkCondition3() && RotationManager.computeVec3d(this) != null && !mc.field_1724.method_6115()) {
                  XbowCartState xbowCartState2 = getXbowCartState(this);
                  Predicate predicate = this.computePredicateForXbowCartState(xbowCartState2);
                  if (xbowCartState2 == XbowCartState.RAIL) {
                     intValue = this.computeIntForBlockPos(this.blockPos2);
                  } else {
                     intValue = this.computeIntForPredicate(predicate, false);
                  }

                  int intState5 = intValue;
                  if (xbowCartState2 == XbowCartState.SHOOT) {
                     if (intState5 < 0) {
                        return;
                     }

                     if (!this.testVec3d(new class_243(MinecraftClientAccess53.getPlayer(mc).field_6014, mc.field_1724.field_6036, mc.field_1724.field_5969))) {
                        return;
                     }
                  } else {
                     ThreadLocalRandom.current().nextInt(13);
                     if (!this.testXbowCartState2(xbowCartState2)) {
                        return;
                     }
                  }

                  ThreadLocalRandom.current().nextInt(5);
                  if (intState5 < 0) {
                     return;
                  }

                  if (InventoryUtils.computeInt() != intState5) {
                     if (!CombatTickBudget.checkCondition2()) {
                        return;
                     }

                     InventoryUtils.updateState3(intState5);
                     ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
                     CombatTickBudget.setBooleanState222();
                  }

                  this.intState = intState5;
                  if (getOn2(this)) {
                     HotbarSwapCoordinator.updateState3(this, intState5);
                     ThreadLocalRandom.current().nextInt(16);
                  }

                  setLongState2(this, currentTick22);
                  ActionSchedulers.schedule2(
                     this, () -> this.updateStateForXbowCartState2(xbowCartState2, currentTick22), () -> this.updateState7(currentTick22)
                  );
                  return;
               }

               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(10);
         }
      }
   }

   public static void setIntState(XbowCartModule xbowCartModule, int intState5) {
      xbowCartModule.intState = intState5;
   }

   private class_3965 computeBlockHitResult2() {
      class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResult2();
      return testBlockHitResult2(blockHitResult)
            && blockHitResult.method_17777().equals(getBlockPlacementPlan(this).getSupport2())
            && blockHitResult.method_17780() == this.blockPlacementPlan.getFace()
            && CartExplosionPlanner.testBlockState2(MinecraftClientAccess53.getWorld(mc).method_8320(blockHitResult.method_17777()))
            && class_4770.method_30032(mc.field_1687, getBlockPlacementPlan(this).getCell2(), mc.field_1724.method_5735())
            && !this.testBlockPos(getBlockPlacementPlan(this).getCell2())
         ? blockHitResult
         : null;
   }

   public static void setIntState2(XbowCartModule xbowCartModule, int intState22) {
      xbowCartModule.intState2 = intState22;
   }

   private void updateStateForList(List list, boolean booleanValue) {
      ThreadLocalRandom.current().nextInt(13);
      if (this.vec3d3 != null) {
         class_238 box = (class_238)list.get(0);
         class_238 box2 = (class_238)list.get(Math.min(1, list.size() - 1));
         this.vec3d2 = getVec3d3(this)
            .method_1023(
               box2.field_1323 - MinecraftClientAccess53.getMinX(box),
               box2.field_1322 - MinecraftClientAccess53.getMinY(box),
               MinecraftClientAccess53.getMinZ(box2) - box.field_1321
            );
         RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> this.getVec3d2(), getRotationProfile(this));
         if (booleanValue) {
            RotationManager.updateState11(this, this.yaw2, getPitch2(this));
         }
      }
   }

   private void updateStateForXbowCartState2(XbowCartState xbowCartState2, long longState3) {
      try {
         this.updateStateForXbowCartState(xbowCartState2, longState3);
      } catch (RuntimeException failure) {
         setLongState2(this, Long.MIN_VALUE);
      }
   }

   public static class_243 getVec3d3(XbowCartModule xbowCartModule) {
      return xbowCartModule.vec3d3;
   }

   private void updateState6() {
      ActionSchedulers.updateState4(this);
      RotationManager.updateState9(this);
      if (this.checkCondition10()) {
         if (!this.integerList.isEmpty()) {
            HotbarSwapSession.updateStateForClientPlayerEntity(this, getClientPlayerEntity(this), this.clientWorld, this.intState2, getIntegerList(this));
         }

         ThreadLocalRandom.current().nextInt(17);
         if (this.intState3 >= 0) {
            ThreadLocalRandom.current().nextInt(9);
            if (this.intState3 != getIntState(this) && InventoryUtils.computeInt() == getIntState(this)) {
               updateState3(getIntState3(this));
            }
         }
      }

      if (this.integerList.isEmpty() || !this.checkCondition10()) {
         HotbarSwapCoordinator.updateState4(this);
      }

      HotbarSelectionManager.updateState3(this);
      this.updateState4();
   }

   private boolean checkCondition9() {
      CartCollisionScene cartCollisionScene = new CartCollisionScene(
         this.blockPos2,
         getBlockPos(this),
         this.blockPos == null ? null : mc.field_1687.method_8320(this.blockPos),
         CartExplosionPlanner.computeBoxForBlockPos(getBlockPos2(this)),
         this.computeList()
      );
      CartExplosionPlan cartExplosionPlan = CartExplosionPlanner.computeCartExplosionPlanForWorld2(
         mc.field_1687, mc.field_1724, cartCollisionScene, this.computeVec3d(), MinecraftClientAccess53.getPlayer(mc).method_33571(), this.yaw2
      );
      if (cartExplosionPlan == null) {
         return false;
      }

      this.blockPlacementPlan = cartExplosionPlan.getFire2();
      setVec3d3(this, null);
      return true;
   }

   public static void setClientWorld(XbowCartModule xbowCartModule, class_638 clientWorld2) {
      xbowCartModule.clientWorld = clientWorld2;
   }

   private void updateState7(long longValue) {
      if (getLongState2(this) == longValue) {
         setLongState2(this, Long.MIN_VALUE);
      }
   }

   public static void setBlockPos(XbowCartModule xbowCartModule, class_2338 blockPos3) {
      xbowCartModule.blockPos = blockPos3;
   }

   public static DoubleSetting getDoubleSetting(XbowCartModule xbowCartModule) {
      return xbowCartModule.doubleSetting;
   }

   private class_2338 computeBlockPos() {
      class_239 crosshairTarget = mc.field_1765;
      if (crosshairTarget instanceof class_3966 crosshairTarget2 && crosshairTarget2.method_17782() instanceof class_1701 var3) {
         class_2338 blockPos3 = var3.method_24515();
         return mc.field_1687.method_8320(blockPos3).method_26164(class_3481.field_15463) ? blockPos3 : null;
      } else if (!(crosshairTarget instanceof class_3965 crosshairTarget3 && crosshairTarget3.method_17783() == class_240.field_1332)) {
         return null;
      } else {
         return MinecraftClientAccess53.getWorld(mc).method_8320(crosshairTarget3.method_17777()).method_26164(MinecraftClientAccess53.getRAILS())
            ? crosshairTarget3.method_17777()
            : BlockInteractUtils.computeBlockPosForBlockHitResult(crosshairTarget3);
      }
   }

   private boolean testItemStack3(class_1799 itemStack) {
      return ProjectileAimPlanner.testWorld2(mc.field_1687, itemStack.method_7909(), this.blockPos2);
   }

   public static void setIntState3(XbowCartModule xbowCartModule, int intState32) {
      xbowCartModule.intState3 = intState32;
   }

   public static XbowCartState getCART() {
      return XbowCartState.CART;
   }

   private Predicate computePredicateForXbowCartState(XbowCartState xbowCartState2) {
      return switch (xbowCartState2) {
         case RAIL -> objectValue -> this.testItemStack3((class_1799)objectValue);
         case CART -> objectValue2 -> isOf((class_1799)objectValue2);
         case SLAB -> objectValue3 -> this.testItemStack((class_1799)objectValue3);
         case FIRE -> objectValue4 -> isOf2((class_1799)objectValue4);
         case SHOOT -> objectValue5 -> testItemStack2((class_1799)objectValue5);
         default -> objectValue6 -> returnFalse((class_1799)objectValue6);
      };
   }

   private class_3965 computeBlockHitResult3() {
      class_2338 blockPos3 = getBlockPos2(this).method_10074();
      class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos2(getBlockPos2(this));
      if (this.testBlockHitResult(blockHitResult, blockPos3)
         && BlockInteractUtils.computeHitResult2() instanceof class_3965 var3
         && this.testBlockHitResult(var3, blockPos3)) {
         int intValue = this.computeIntForBlockPos(this.blockPos2);
         if (intValue >= 0 && MinecraftClientAccess53.getPlayer(mc).method_31548().method_5438(intValue).method_7909() instanceof class_1747 var5) {
            class_1750 itemPlacementContext = new class_1750(mc.field_1724, class_1268.field_5808, var5.method_7854(), blockHitResult);
            if (itemPlacementContext.method_8037().equals(this.blockPos2)) {
               ThreadLocalRandom.current().nextInt(13);
               if (itemPlacementContext.method_7716() && mc.field_1687.method_8320(this.blockPos2).method_26166(itemPlacementContext)) {
                  if (ProjectileAimPlanner.testWorld(MinecraftClientAccess53.getWorld(mc), this.blockPos2)) {
                     if (mc.field_1687.method_8628(var5.method_7711().method_9564(), getBlockPos2(this), class_3726.method_16195(mc.field_1724))) {
                        return blockHitResult;
                     }
                  } else {
                     ThreadLocalRandom.current().nextInt(3);
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private class_243 getVec3d2() {
      return this.vec3d2;
   }

   private boolean checkCondition10() {
      if (this.clientPlayerEntity != null && this.clientWorld != null && mc.field_1724 == this.clientPlayerEntity) {
         ThreadLocalRandom.current().nextInt(10);
         if (mc.field_1687 == getClientWorld(this)) {
            return true;
         }
      }

      return false;
   }

   private int computeIntForBlockPos(class_2338 blockPos3) {
      int intValue = InventoryUtils.computeInt();
      if (intValue >= 0) {
         ThreadLocalRandom.current().nextInt(6);
         if (ProjectileAimPlanner.testWorld2(mc.field_1687, mc.field_1724.method_31548().method_5438(intValue).method_7909(), blockPos3)) {
            return intValue;
         }
      }

      return ProjectileAimPlanner.computeIntForWorld(MinecraftClientAccess53.getWorld(mc), blockPos3);
   }

   public static XbowCartState getSLAB() {
      return XbowCartState.SLAB;
   }

   private class_3965 computeBlockHitResult4() {
      class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos3(this.blockPos2);
      if (blockHitResult != null) {
         if (BlockInteractUtils.computeHitResult2() instanceof class_3965 var2) {
            if (var2.method_17783() == class_240.field_1332
               && var2.method_17777().equals(this.blockPos2)
               && this.testBlockPos3(this.blockPos2)
               && !this.testBlockPos2(getBlockPos2(this))) {
               return blockHitResult;
            }
         } else {
            ThreadLocalRandom.current().nextInt(16);
         }
      }

      return null;
   }

   private boolean testVec3d(class_243 vec3d4) {
      class_746 player19 = MinecraftClientAccess53.getPlayer(mc);
      if (getShotAngle(this) != null) {
         long currentTick2222 = this.currentTick222;
         long currentTick22 = this.getCurrentTick22();
         if (currentTick2222 == currentTick22 - 1L
            && MinecraftClientAccess53.getWorld(mc).method_8320(getBlockPlacementPlan(this).getCell2()).method_26164(MinecraftClientAccess53.getFIRE())
            && CartExplosionPlanner.testWorld2(MinecraftClientAccess53.getWorld(mc), getBlockPos2(this))) {
            float yaw;
            float pitch;
            double doubleValue;
            label39: {
               yaw = player19.method_36454();
               pitch = player19.method_36455();
               class_243 vec3d5 = CartExplosionPlanner.computeVec3dForVec3d(vec3d4, player19.method_18381(player19.method_18376()));
               doubleValue = CartExplosionPlanner.computeDoubleForWorld(
                  MinecraftClientAccess53.getWorld(mc), player19, vec3d5, yaw, pitch, this.blockPos2, this.blockPlacementPlan.getCell2()
               );
               if (yaw == getYaw2(this)) {
                  ThreadLocalRandom.current().nextInt(14);
                  if (pitch == this.pitch2) {
                     break label39;
                  }
               }

               doubleValue = Math.min(
                  doubleValue,
                  CartExplosionPlanner.computeDoubleForWorld(
                     mc.field_1687, player19, vec3d5, getYaw2(this), this.pitch2, getBlockPos2(this), this.blockPlacementPlan.getCell2()
                  )
               );
            }

            if (doubleValue < 0.03) {
               return false;
            }

            float floatValue = Math.abs(class_3532.method_15393(yaw - getShotAngle(this).getYaw()));
            currentTick22 = 3554866723L;
            int intValue;
            if (floatValue < 0.01F && Math.abs(pitch - this.shotAngle.getPitch()) < 0.01F) {
               intValue = 1;
            } else {
               intValue = 0;
            }

            int intValue2 = intValue;
            return intValue2 != 0 || doubleValue >= this.shotAngle.getMargin();
         }
      }

      return false;
   }

   private void updateStateForXbowCartState3(XbowCartState xbowCartState2) {
      this.xbowCartState = xbowCartState2;
      this.currentTick223 = this.getCurrentTick22();
      this.vec3d3 = this.vec3d = null;
      this.shotAngle = null;
      setIntState4(this, 0);
   }

   public static void setVec3d3(XbowCartModule xbowCartModule, class_243 vec3d32) {
      xbowCartModule.vec3d3 = vec3d32;
   }
}
