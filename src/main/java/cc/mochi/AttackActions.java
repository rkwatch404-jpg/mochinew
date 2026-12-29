package cc.mochi;

import cc.mochi.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult.Type;

public class AttackActions {
   private static boolean booleanState = false;

   public static boolean testMinecraftClient(Minecraft minecraftClient, String string) {
      if (MinecraftClientAccess28.getPlayer(minecraftClient) == null
         || MinecraftClientAccess28.getWorld(minecraftClient) == null
         || MinecraftClientAccess28.getInteractionManager(minecraftClient) == null) {
         return false;
      } else if (getAttackCooldown(minecraftClient) > 0) {
         ThreadLocalRandom.current().nextInt(16);
         return false;
      } else if (minecraftClient.hitResult == null) {
         return false;
      } else {
         ItemStack stackInHand = minecraftClient.player.lambda$readAdditionalSaveData$7(InteractionHand.MAIN_HAND);
         if (!stackInHand.lambda$validateStrict$8() && !stackInHand.lambda$static$2(MinecraftClientAccess28.getWorld(minecraftClient).enabledFeatures())) {
            return false;
         } else if (MinecraftClientAccess28.getInteractionManager(minecraftClient).getPlayerMode() == MinecraftClientAccess28.getSPECTATOR()) {
            return false;
         } else if (minecraftClient.hitResult.getType() == Type.ENTITY && !((EntityHitResult)minecraftClient.hitResult).getEntity().isAlive()
            )
          {
            return false;
         } else if (!CombatTickBudget.checkCondition3()) {
            return false;
         } else if ((
               minecraftClient.hitResult.getType() == Type.ENTITY
                  ? ((EntityHitResult)MinecraftClientAccess28.getCrosshairTarget(minecraftClient)).getEntity()
                  : null
            ) instanceof Player var6
            && FriendManager.testPlayerEntity(var6)) {
            return false;
         } else {
            booleanState = true;

            try {
               ((MinecraftClientAccessor)minecraftClient).invokeDoAttack();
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

               booleanState = false;
               throw UncheckedExceptions.rethrow(throwable2);
            }

            setBooleanState(false);
            return true;
         }
      }
   }

   public static boolean testMinecraftClient2(Minecraft minecraftClient, Entity entity, String string, double doubleValue) {
      if (minecraftClient.player != null
         && MinecraftClientAccess28.getWorld(minecraftClient) != null
         && minecraftClient.gameMode != null
         && entity != null) {
         if (minecraftClient.missTime <= 0) {
            if (entity.isAlive()) {
               if (entity.isAttackable()) {
                  double doubleValue2 = Math.max(3.0, doubleValue);
                  double doubleValue3 = doubleValue2 + 0.001;
                  if (entity.getBoundingBox().hasNaN(MinecraftClientAccess28.getPlayer(minecraftClient).getEyePosition()) > doubleValue3 * doubleValue3) {
                     return false;
                  }

                  ItemStack stackInHand = minecraftClient.player.lambda$readAdditionalSaveData$7(InteractionHand.MAIN_HAND);
                  if (!stackInHand.lambda$validateStrict$8() && !stackInHand.lambda$static$2(MinecraftClientAccess28.getWorld(minecraftClient).enabledFeatures())) {
                     return false;
                  }

                  if (minecraftClient.gameMode.getPlayerMode() == GameType.SPECTATOR) {
                     return false;
                  }

                  if (entity instanceof Player var8 && FriendManager.testPlayerEntity(var8)) {
                     return false;
                  }

                  setBooleanState(true);

                  label77: {
                     Throwable throwable;
                     label56: {
                        try {
                           minecraftClient.gameMode.lambda$startDestroyBlock$1(MinecraftClientAccess28.getPlayer(minecraftClient), entity);
                           if (minecraftClient.player.isSpectator()) {
                              break label77;
                           }
                        } catch (Throwable failure) {
                           throwable = failure;
                           break label56;
                        }

                        try {
                           minecraftClient.player.lambda$addAdditionalSaveData$2(MinecraftClientAccess28.getMAIN_HAND());
                           break label77;
                        } catch (Throwable failure2) {
                           throwable = failure2;
                        }
                     }

                     Throwable throwable2;
                     while (true) {
                        try {
                           throwable2 = throwable;
                           break;
                        } catch (Throwable failure3) {
                           throwable = failure3;
                        }
                     }

                     setBooleanState(false);
                     throw UncheckedExceptions.rethrow(throwable2);
                  }

                  setBooleanState(false);
                  return true;
               }

               ThreadLocalRandom.current().nextInt(15);
            } else {
               ThreadLocalRandom.current().nextInt(17);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int getAttackCooldown(Minecraft minecraftClient) {
      return minecraftClient.missTime;
   }

   public static boolean getBooleanState2() {
      return getBooleanState();
   }

   public static void setBooleanState(boolean booleanState2) {
      booleanState = booleanState2;
   }

   public static boolean getBooleanState() {
      return booleanState;
   }

   public static boolean testMinecraftClient3(Minecraft minecraftClient) {
      if (minecraftClient.player != null) {
         if (minecraftClient.level != null && minecraftClient.gameMode != null) {
            if (getAttackCooldown(minecraftClient) > 0) {
               return false;
            }

            if (minecraftClient.hitResult == null) {
               return false;
            }

            if (MinecraftClientAccess28.getPlayer(minecraftClient).isUsingItem()) {
               return false;
            }

            ItemStack stackInHand = minecraftClient.player.lambda$readAdditionalSaveData$7(InteractionHand.MAIN_HAND);
            if (!stackInHand.lambda$validateStrict$8() && !stackInHand.lambda$static$2(MinecraftClientAccess28.getWorld(minecraftClient).enabledFeatures())) {
               return false;
            }

            if (minecraftClient.gameMode.getPlayerMode() == GameType.SPECTATOR) {
               return false;
            }

            if (minecraftClient.hitResult.getType() != MinecraftClientAccess28.getENTITY()) {
               return true;
            }

            Entity entity = ((EntityHitResult)minecraftClient.hitResult).getEntity();
            return entity.isAlive() && !(entity instanceof Player var4 && FriendManager.testPlayerEntity(var4));
         }
      } else {
         ThreadLocalRandom.current().nextInt(6);
      }

      return false;
   }

   public static boolean testMinecraftClient4(Minecraft minecraftClient, Entity entity, String string) {
      return testMinecraftClient2(minecraftClient, entity, string, 3.0);
   }

   public static boolean testMinecraftClient5(Minecraft minecraftClient) {
      return testMinecraftClient(minecraftClient, "combat.attack.generic");
   }
}
