package cc.mochi;

import cc.mochi.mixin.ClientPlayerInteractionManagerMixin;
import cc.mochi.mixin.KeyBindingAccessor;
import java.util.Collection;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.player.LocalPlayer;

public final class HeldItemOverride {
   private static int selectedSlot2 = -1;
   private static boolean booleanState;
   private static int intState = -1;
   private static long currentTick22 = Long.MIN_VALUE;
   private static ItemStack itemStack = ItemStack.EMPTY;
   private static boolean booleanState2;
   private static LocalPlayer clientPlayerEntity;
   private static Object object;
   private static long longState = Long.MIN_VALUE;

   public static boolean getBooleanState() {
      return booleanState;
   }

   public static Object getObject() {
      return object;
   }

   public static int computeIntForClientPlayerEntity(LocalPlayer clientPlayerEntity2) {
      return clientPlayerEntity2 == null
         ? -1
         : InventoryUtils.computeIntForPredicate2(objectValue -> testClientPlayerEntity2(clientPlayerEntity2, (ItemStack)objectValue));
   }

   public static boolean getBooleanState2() {
      return booleanState2;
   }

   public static EntityHitResult computeEntityHitResultForClientPlayerEntity(LocalPlayer clientPlayerEntity2, double doubleValue) {
      Vec3 eyePos = clientPlayerEntity2.getEyePosition();
      Vec3 rotationVec = clientPlayerEntity2.getRandomZ(1.0F);
      Vec3 vec3d = eyePos.reverse(rotationVec.z(doubleValue));
      AABB box = clientPlayerEntity2.getBoundingBox().clip(rotationVec.z(doubleValue));
      AABB box2 = box.getBottomCenter(1.0);
      EntityHitResult entityHitResult = ProjectileUtil.getMobArrow(clientPlayerEntity2, eyePos, vec3d, box2, entity -> testEntity(entity), doubleValue * doubleValue);
      if (entityHitResult == null) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(15);
      double doubleValue2 = eyePos.horizontal(entityHitResult.getLocation());
      if (doubleValue2 > doubleValue) {
         return null;
      }

      HitResult hitResult = clientPlayerEntity2.lambda$checkInsideBlocks$0(doubleValue2, 1.0F, false);
      return hitResult.getType() != MinecraftClientAccess47.getMISS() && eyePos.length(hitResult.getLocation()) < doubleValue2 * doubleValue2
         ? null
         : entityHitResult;
   }

   public static void setClientPlayerEntity(LocalPlayer clientPlayerEntity2) {
      clientPlayerEntity = clientPlayerEntity2;
   }

   public static void setLongState(long longState2) {
      longState = longState2;
   }

   public static boolean testClientPlayerEntity(LocalPlayer clientPlayerEntity2, Entity entity, float floatValue, float floatValue2) {
      if (clientPlayerEntity2 != null) {
         if (entity != null && testItemStack(clientPlayerEntity2.getMainHandItem())) {
            int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
            if (intValue >= 0 && intValue != clientPlayerEntity2.getInventory().createInventoryUpdatePacket()) {
               ItemStack stack = clientPlayerEntity2.getInventory().lambda$hasAnyOf$0(intValue);
               Vec3 eyePos = clientPlayerEntity2.getEyePosition();
               Vec3 vec3d = Vec3.lambda$static$1(floatValue2, floatValue);
               if (CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity2(clientPlayerEntity2, stack, eyePos, vec3d))) {
                  return false;
               }

               for (EntityHitResult entityHitResult : CombatPredicates.computeCollectionForClientPlayerEntity3(clientPlayerEntity2, stack, eyePos, vec3d, 0.0F)) {
                  if (entityHitResult.getEntity() == entity) {
                     return true;
                  }

                  ThreadLocalRandom.current().nextInt(10);
               }

               return false;
            }

            return false;
         }
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }

      return false;
   }

   public static long getLongState() {
      return longState;
   }

   public static int computeIntForClientPlayerEntity2(LocalPlayer clientPlayerEntity2, int intValue) {
      int intValue2 = computeIntForClientPlayerEntity(clientPlayerEntity2);
      if (intValue2 < 0) {
         return intValue;
      }

      ItemStack stack = clientPlayerEntity2.getInventory().lambda$hasAnyOf$0(intValue2);

      for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
         if (!clientPlayerEntity2.cannotAttackWithItem(stack, intValue3 - 1)) {
            ThreadLocalRandom.current().nextInt(11);
            return intValue3;
         }
      }

      return intValue;
   }

   public static void setIntState(int intState2) {
      intState = intState2;
   }

   public static void setBooleanState(boolean booleanState3) {
      booleanState = booleanState3;
   }

   public static void updateState() {
      if (object != null && booleanState2) {
         HotbarSwapCoordinator.updateState(getObject());
      }

      setObject(null);
      clientPlayerEntity = null;
      setIntState(-1);
      selectedSlot2 = -1;
      setItemStack(ItemStack.EMPTY);
      setLongState(Long.MIN_VALUE);
      booleanState2 = false;
      setBooleanState(false);
   }

   public static void updateStateForPlayerEntity(Player playerEntity, Entity entity) {
      double doubleValue = playerEntity.entityInteractionRange() + 0.001;
      if (entity.getBoundingBox().hasNaN(playerEntity.getEyePosition()) > doubleValue * doubleValue) {
         currentTick22 = ActionSchedulers.getCurrentTick22();
      }
   }

   public static boolean testMinecraftClient(Minecraft minecraftClient, Object object2, boolean booleanState22) {
      LocalPlayer clientPlayerEntity2 = MinecraftClientAccess47.getPlayer(minecraftClient);
      if (clientPlayerEntity2 != null
         && MinecraftClientAccess47.getWorld(minecraftClient) != null
         && MinecraftClientAccess47.getInteractionManager(minecraftClient) != null
         && getObject() == null
         && testItemStack(clientPlayerEntity2.getMainHandItem())
         && CombatTickBudget.checkCondition2()) {
         int selectedSlot = clientPlayerEntity2.getInventory().createInventoryUpdatePacket();
         int intState2 = computeIntForClientPlayerEntity(clientPlayerEntity2);
         if (intState2 >= 0 && intState2 != selectedSlot) {
            object = object2;
            clientPlayerEntity = clientPlayerEntity2;
            selectedSlot2 = selectedSlot;
            intState = intState2;
            itemStack = clientPlayerEntity2.getMainHandItem().copy();
            setLongState(ActionSchedulers.getCurrentTick22());
            setBooleanState2(booleanState22);
            if (booleanState22) {
               HotbarSwapCoordinator.updateStateForClientPlayerEntity(
                  object2, clientPlayerEntity2, MinecraftClientAccess47.getWorld(minecraftClient), selectedSlot
               );
               HotbarSwapCoordinator.updateState3(object2, intState2);
            }

            clientPlayerEntity2.getInventory().addResource(intState2);
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess47.getInteractionManager(minecraftClient))
               .mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
            long longValue = System.nanoTime();
            long longValue2 = longValue + 1000000L;
            long longValue3 = 1000000L;

            do {
               LockSupport.parkNanos(longValue3);
               longValue3 = longValue2 - System.nanoTime();
            } while (longValue3 > 0L);

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void setSelectedSlot2(int selectedSlot22) {
      selectedSlot2 = selectedSlot22;
   }

   public static void setBooleanState2(boolean booleanState22) {
      booleanState2 = booleanState22;
   }

   private static boolean testClientPlayerEntity2(LocalPlayer clientPlayerEntity2, ItemStack itemStack2) {
      return CombatPredicates.testItemStack(itemStack2) && itemStack2.lambda$static$2(clientPlayerEntity2.level().enabledFeatures());
   }

   public static boolean checkCondition() {
      return getObject() != null && getLongState() == ActionSchedulers.getCurrentTick22();
   }

   public static void updateStateForMinecraftClient(Minecraft minecraftClient) {
      if (object != null && getLongState() != ActionSchedulers.getCurrentTick22()) {
         updateStateForMinecraftClient2(minecraftClient);
      }

      if (getBooleanState()) {
         setBooleanState(false);
         if (minecraftClient.options != null) {
            if (MinecraftClientAccess47.getPlayer(minecraftClient) != null && !MinecraftClientAccess47.getUseKey(minecraftClient.options).isDown()) {
               KeyBindingAccessor useKey = (KeyBindingAccessor)minecraftClient.options.keyUse;
               useKey.setTimesPressed(useKey.getTimesPressed() + 1);
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }
   }

   public static void setItemStack(ItemStack itemStack2) {
      itemStack = itemStack2;
   }

   private HeldItemOverride() {
   }

   private static boolean testEntity(Entity entity) {
      return !entity.isSpectator() && entity.isPickable();
   }

   public static LivingEntity computeLivingEntityForClientPlayerEntity(LocalPlayer clientPlayerEntity2, boolean booleanValue, double doubleValue) {
      if (clientPlayerEntity2 != null) {
         if (testItemStack(clientPlayerEntity2.getMainHandItem())) {
            int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
            if (intValue >= 0 && intValue != clientPlayerEntity2.getInventory().createInventoryUpdatePacket()) {
               ItemStack stack = clientPlayerEntity2.getInventory().lambda$hasAnyOf$0(intValue);
               Vec3 eyePos = clientPlayerEntity2.getEyePosition();
               Vec3 vec3d = Vec3.lambda$static$1(clientPlayerEntity2.getXRot(), clientPlayerEntity2.getYHeadRot());
               if (!CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity2(clientPlayerEntity2, stack, eyePos, vec3d))) {
                  ThreadLocalRandom.current().nextInt(10);
                  if (!CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity(clientPlayerEntity2, stack))) {
                     Collection collection = CombatPredicates.computeCollectionForClientPlayerEntity3(clientPlayerEntity2, stack, eyePos, vec3d, 0.0F);
                     return CombatPredicates.computeLivingEntityForPlayerEntity(clientPlayerEntity2, eyePos, collection, booleanValue, doubleValue);
                  }
               }

               return null;
            }

            return null;
         }

         ThreadLocalRandom.current().nextInt(12);
      }

      return null;
   }

   public static double computeDoubleForClientPlayerEntity(LocalPlayer clientPlayerEntity2, double doubleValue) {
      double entityInteractionRange = clientPlayerEntity2.entityInteractionRange();
      int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
      if (intValue >= 0 && intValue != clientPlayerEntity2.getInventory().createInventoryUpdatePacket() && testItemStack(clientPlayerEntity2.getMainHandItem())) {
         AttackRange attackRangeComponent = (AttackRange)clientPlayerEntity2.getInventory()
            .lambda$hasAnyOf$0(intValue)
            .getOrDefault(MinecraftClientAccess47.getATTACK_RANGE());
         double entityInteractionRange2;
         if (attackRangeComponent == null) {
            entityInteractionRange2 = entityInteractionRange;
         } else {
            ThreadLocalRandom.current().nextInt(9);
            entityInteractionRange2 = Math.max(entityInteractionRange, Math.min(attackRangeComponent.maxRange(), doubleValue));
         }

         return entityInteractionRange2;
      } else {
         return entityInteractionRange;
      }
   }

   public static boolean checkCondition2() {
      if (currentTick22 != ActionSchedulers.getCurrentTick22()) {
         if (!checkCondition()) {
            return false;
         }

         ThreadLocalRandom.current().nextInt(4);
      }

      setBooleanState(true);
      return true;
   }

   public static void setObject(Object object2) {
      object = object2;
   }

   private static void updateStateForMinecraftClient2(Minecraft minecraftClient) {
      Object object2 = getObject();
      LocalPlayer clientPlayerEntity2 = clientPlayerEntity;
      int selectedSlot22 = selectedSlot2;
      int intState2 = intState;
      ItemStack itemStack2 = itemStack;
      boolean booleanState22 = getBooleanState2();
      object = null;
      setClientPlayerEntity(null);
      setIntState(-1);
      setSelectedSlot2(-1);
      itemStack = ItemStack.EMPTY;
      setLongState(Long.MIN_VALUE);
      booleanState2 = false;
      if (clientPlayerEntity2 != null && minecraftClient.player == clientPlayerEntity2) {
         ThreadLocalRandom.current().nextInt(13);
         if (MinecraftClientAccess47.getInteractionManager(minecraftClient) != null && clientPlayerEntity2.getInventory().createInventoryUpdatePacket() == intState2) {
            ThreadLocalRandom.current().nextInt(16);
            if (ItemStack.lambda$static$1(clientPlayerEntity2.getInventory().lambda$hasAnyOf$0(selectedSlot22), itemStack2)) {
               ThreadLocalRandom.current().nextInt(3);
               clientPlayerEntity2.getInventory().addResource(selectedSlot22);
               ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)minecraftClient.gameMode).mochi$syncSelectedSlot();
            }
         }
      }

      if (booleanState22) {
         HotbarSwapCoordinator.updateState4(object2);
      }
   }

   public static boolean testItemStack(ItemStack itemStack2) {
      if (!itemStack2.lambda$validateStrict$8()) {
         ThreadLocalRandom.current().nextInt(17);
         if (!itemStack2.has(MinecraftClientAccess47.getATTACK_RANGE())) {
            if (!itemStack2.lambda$static$2(ItemTags.SWORDS)
               && !itemStack2.lambda$static$2(ItemTags.AXES)
               && !itemStack2.lambda$static$2(MinecraftClientAccess47.getMACE())) {
               return false;
            }

            return true;
         }
      }

      return false;
   }

   public static boolean testClientPlayerEntity3(LocalPlayer clientPlayerEntity2) {
      computeIntForClientPlayerEntity(clientPlayerEntity2);
      return computeIntForClientPlayerEntity2(clientPlayerEntity2, 1) == 0;
   }
}
