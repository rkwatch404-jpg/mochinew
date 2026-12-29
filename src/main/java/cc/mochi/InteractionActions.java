package cc.mochi262;

import cc.mochi262.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_3959.class_3960;

public class InteractionActions {
   public static boolean testMinecraftClient(class_310 minecraftClient) {
      return testMinecraftClient2(minecraftClient, "combat.use.place.generic");
   }

   public static class_3965 computeBlockHitResultForMinecraftClient(class_310 minecraftClient) {
      return minecraftClient.field_1765 != null && PlayerHitAccess.getCrosshairTarget(minecraftClient).method_17783() == PlayerHitAccess.getBLOCK()
         ? (class_3965)minecraftClient.field_1765
         : null;
   }

   private static boolean testClientPlayerEntity(class_746 clientPlayerEntity, class_1297 entity) {
      return entity != clientPlayerEntity && !entity.method_7325() && entity.method_5863();
   }

   private static boolean testWorld(class_1937 world, class_2338 blockPos, class_2680 blockState, class_2350 direction, class_243 vec3d) {
      class_265 outlineShape = blockState.method_26218(world, blockPos);
      class_238 box = outlineShape.method_1110() ? new class_238(blockPos) : outlineShape.method_1107().method_996(blockPos);

      return switch (InteractionDirectionSwitchMap.intArray3[direction.ordinal()]) {
         case 1 -> PlayerHitAccess.getY(vec3d) >= box.field_1325 ? 1 : 0;
         case 2 -> vec3d.field_1351 <= box.field_1322 ? 1 : 0;
         case 3 -> {
            if (PlayerHitAccess.getZ(vec3d) <= box.field_1321) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 4 -> {
            if (PlayerHitAccess.getZ(vec3d) >= box.field_1324) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 5 -> {
            if (PlayerHitAccess.getX(vec3d) <= box.field_1323) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 6 -> {
            if (PlayerHitAccess.getX(vec3d) >= PlayerHitAccess.getMaxX(box)) {
               yield 1;
            } else {
               yield 0;
            }
         }
         default -> throw new MatchException(null, null);
      } != 0;
   }

   public static boolean testMinecraftClient2(class_310 minecraftClient, String string) {
      if (minecraftClient.field_1724 == null || minecraftClient.field_1687 == null || PlayerHitAccess.getInteractionManager(minecraftClient) == null) {
         return false;
      }

      if (PlayerHitAccess.getCurrentScreen(minecraftClient) != null) {
         return false;
      }

      if (PlayerHitAccess.getCrosshairTarget(minecraftClient) != null) {
         ThreadLocalRandom.current().nextInt(15);
         if (minecraftClient.field_1765.method_17783() == PlayerHitAccess.getBLOCK()) {
            ThreadLocalRandom.current().nextInt(6);
            class_1799 stackInHand = minecraftClient.field_1724.method_5998(PlayerHitAccess.getMAIN_HAND());
            if (!stackInHand.method_7960() && stackInHand.method_45435(PlayerHitAccess.getWorld(minecraftClient).method_45162())) {
               ThreadLocalRandom.current().nextInt(16);
               if (PlayerHitAccess.getInteractionManager(minecraftClient).method_2920() == PlayerHitAccess.getSPECTATOR()) {
                  return false;
               }

               ((MinecraftClientAccessor)minecraftClient).invokeDoItemUse();
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public static boolean testMinecraftClient3(class_310 minecraftClient) {
      if (PlayerHitAccess.getPlayer(minecraftClient) == null
         || minecraftClient.field_1687 == null
         || PlayerHitAccess.getInteractionManager(minecraftClient) == null) {
         return false;
      }

      if (minecraftClient.field_1755 != null) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(15);
      if (PlayerHitAccess.getCrosshairTarget(minecraftClient) == null
         || PlayerHitAccess.getCrosshairTarget(minecraftClient).method_17783() != PlayerHitAccess.getBLOCK()) {
         return false;
      }

      if (minecraftClient.field_1724.method_6115()) {
         return false;
      }

      class_1799 stackInHand = minecraftClient.field_1724.method_5998(class_1268.field_5808);
      return !stackInHand.method_7960() && stackInHand.method_45435(minecraftClient.field_1687.method_45162());
   }

   public static BlockHitTarget computeBlockHitTargetForWorld(
      class_1937 world, class_746 clientPlayerEntity, class_243 vec3d, float floatValue, float floatValue2, class_1799 itemStack
   ) {
      if (world != null
         && clientPlayerEntity != null
         && vec3d != null
         && itemStack != null
         && !itemStack.method_7960()
         && itemStack.method_7909() instanceof class_1747 var6
         && itemStack.method_45435(world.method_45162())
         && clientPlayerEntity.method_31549().field_7476) {
         double blockInteractionRange = clientPlayerEntity.method_55754();
         class_243 vec3d2 = BlockInteractUtils.computeVec3d(floatValue2, floatValue);
         class_3965 blockHitResult = world.method_17742(
            new class_3959(
               vec3d, vec3d.method_1019(vec3d2.method_1021(blockInteractionRange)), class_3960.field_17559, PlayerHitAccess.getNONE(), clientPlayerEntity
            )
         );
         if (blockHitResult instanceof class_3965 var11 && blockHitResult.method_17783() == PlayerHitAccess.getBLOCK() && !var11.method_17781()) {
            class_2338 blockPos = var11.method_17777();
            class_2680 blockState = world.method_8320(blockPos);
            if (!BlockPlacementUtils.testBlockState(blockState) && testWorld(world, blockPos, blockState, var11.method_17780(), vec3d)) {
               class_243 pos = var11.method_17784();
               double doubleValue = Math.min(clientPlayerEntity.method_55755(), vec3d.method_1022(pos));
               if (doubleValue > 1.0E-4) {
                  class_243 vec3d3 = vec3d.method_1019(vec3d2.method_1021(doubleValue));
                  if (class_1675.method_37226(
                        world,
                        clientPlayerEntity,
                        vec3d,
                        vec3d3,
                        new class_238(vec3d, vec3d3).method_1014(1.0),
                        entity -> testClientPlayerEntity(clientPlayerEntity, entity),
                        0.0F
                     )
                     != null) {
                     ThreadLocalRandom.current().nextInt(14);
                     return null;
                  }

                  ThreadLocalRandom.current().nextInt(9);
               }

               class_1750 placementContext = var6.method_16356(new class_1750(clientPlayerEntity, class_1268.field_5808, itemStack, var11));
               if (placementContext != null && placementContext.method_7716()) {
                  class_2338 blockPos2 = placementContext.method_8037();
                  if (world.method_31606(blockPos2)) {
                     return null;
                  }

                  class_2680 placementState = var6.method_7711().method_9605(placementContext);
                  return placementState != null
                        && placementState.method_26184(world, blockPos2)
                        && world.method_8628(placementState, blockPos2, class_3726.method_16195(clientPlayerEntity))
                     ? new BlockHitTarget(var11, blockPos2, placementState)
                     : null;
               } else {
                  return null;
               }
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
}
