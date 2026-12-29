package cc.mochi;

import cc.mochi.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1934;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public class AttackActions {
   private static boolean booleanState = false;

   public static boolean testMinecraftClient(class_310 minecraftClient, String string) {
      if (MinecraftClientAccess28.getPlayer(minecraftClient) == null
         || MinecraftClientAccess28.getWorld(minecraftClient) == null
         || MinecraftClientAccess28.getInteractionManager(minecraftClient) == null) {
         return false;
      } else if (getAttackCooldown(minecraftClient) > 0) {
         ThreadLocalRandom.current().nextInt(16);
         return false;
      } else if (minecraftClient.field_1765 == null) {
         return false;
      } else {
         class_1799 stackInHand = minecraftClient.field_1724.method_5998(class_1268.field_5808);
         if (!stackInHand.method_7960() && !stackInHand.method_45435(MinecraftClientAccess28.getWorld(minecraftClient).method_45162())) {
            return false;
         } else if (MinecraftClientAccess28.getInteractionManager(minecraftClient).method_2920() == MinecraftClientAccess28.getSPECTATOR()) {
            return false;
         } else if (minecraftClient.field_1765.method_17783() == class_240.field_1331 && !((class_3966)minecraftClient.field_1765).method_17782().method_5805()
            )
          {
            return false;
         } else if (!CombatTickBudget.checkCondition3()) {
            return false;
         } else if ((
               minecraftClient.field_1765.method_17783() == class_240.field_1331
                  ? ((class_3966)MinecraftClientAccess28.getCrosshairTarget(minecraftClient)).method_17782()
                  : null
            ) instanceof class_1657 var6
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

   public static boolean testMinecraftClient2(class_310 minecraftClient, class_1297 entity, String string, double doubleValue) {
      if (minecraftClient.field_1724 != null
         && MinecraftClientAccess28.getWorld(minecraftClient) != null
         && minecraftClient.field_1761 != null
         && entity != null) {
         if (minecraftClient.field_1771 <= 0) {
            if (entity.method_5805()) {
               if (entity.method_5732()) {
                  double doubleValue2 = Math.max(3.0, doubleValue);
                  double doubleValue3 = doubleValue2 + 0.001;
                  if (entity.method_5829().method_49271(MinecraftClientAccess28.getPlayer(minecraftClient).method_33571()) > doubleValue3 * doubleValue3) {
                     return false;
                  }

                  class_1799 stackInHand = minecraftClient.field_1724.method_5998(class_1268.field_5808);
                  if (!stackInHand.method_7960() && !stackInHand.method_45435(MinecraftClientAccess28.getWorld(minecraftClient).method_45162())) {
                     return false;
                  }

                  if (minecraftClient.field_1761.method_2920() == class_1934.field_9219) {
                     return false;
                  }

                  if (entity instanceof class_1657 var8 && FriendManager.testPlayerEntity(var8)) {
                     return false;
                  }

                  setBooleanState(true);

                  label77: {
                     Throwable throwable;
                     label56: {
                        try {
                           minecraftClient.field_1761.method_2918(MinecraftClientAccess28.getPlayer(minecraftClient), entity);
                           if (minecraftClient.field_1724.method_7325()) {
                              break label77;
                           }
                        } catch (Throwable failure) {
                           throwable = failure;
                           break label56;
                        }

                        try {
                           minecraftClient.field_1724.method_6104(MinecraftClientAccess28.getMAIN_HAND());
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

   public static int getAttackCooldown(class_310 minecraftClient) {
      return minecraftClient.field_1771;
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

   public static boolean testMinecraftClient3(class_310 minecraftClient) {
      if (minecraftClient.field_1724 != null) {
         if (minecraftClient.field_1687 != null && minecraftClient.field_1761 != null) {
            if (getAttackCooldown(minecraftClient) > 0) {
               return false;
            }

            if (minecraftClient.field_1765 == null) {
               return false;
            }

            if (MinecraftClientAccess28.getPlayer(minecraftClient).method_6115()) {
               return false;
            }

            class_1799 stackInHand = minecraftClient.field_1724.method_5998(class_1268.field_5808);
            if (!stackInHand.method_7960() && !stackInHand.method_45435(MinecraftClientAccess28.getWorld(minecraftClient).method_45162())) {
               return false;
            }

            if (minecraftClient.field_1761.method_2920() == class_1934.field_9219) {
               return false;
            }

            if (minecraftClient.field_1765.method_17783() != MinecraftClientAccess28.getENTITY()) {
               return true;
            }

            class_1297 entity = ((class_3966)minecraftClient.field_1765).method_17782();
            return entity.method_5805() && !(entity instanceof class_1657 var4 && FriendManager.testPlayerEntity(var4));
         }
      } else {
         ThreadLocalRandom.current().nextInt(6);
      }

      return false;
   }

   public static boolean testMinecraftClient4(class_310 minecraftClient, class_1297 entity, String string) {
      return testMinecraftClient2(minecraftClient, entity, string, 3.0);
   }

   public static boolean testMinecraftClient5(class_310 minecraftClient) {
      return testMinecraftClient(minecraftClient, "combat.attack.generic");
   }
}
