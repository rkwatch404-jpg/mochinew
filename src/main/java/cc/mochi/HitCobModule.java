package cc.mochi262;

import cc.mochi262.event.impl.player.AttackEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_746;

public class HitCobModule extends Module {
   @EventHandler
   private void onAttack(AttackEvent attackEvent) {
      if (!this.isWorldUnavailable() && attackEvent.getTarget() instanceof class_1657 var2) {
         int intValue = this.computeInt();
         if (intValue != -1) {
            class_2338 blockPos = var2.method_24515();
            if (mc.field_1687.method_8320(blockPos).method_26204() != PlayerInteractionAccess.getCOBWEB()
               && mc.field_1687.method_8320(blockPos).method_26204() != class_2246.field_10382) {
               double doubleValue = mc.field_1724.method_73189().method_1022(class_243.method_24953(blockPos));
               if (!(doubleValue > 4.5)) {
                  double doubleValue2 = Math.hypot(var2.method_18798().field_1352, PlayerInteractionAccess.getZ(var2.method_18798()));
                  class_243 vec3d = var2.method_73189().method_1020(mc.field_1724.method_73189()).method_1029();
                  double doubleValue3;
                  if (doubleValue2 < 0.05) {
                     ThreadLocalRandom.current().nextInt(16);
                     doubleValue3 = PlayerInteractionAccess.getPlayer(mc).method_5624() ? 1.8 : 1.2;
                  } else if (doubleValue2 < 0.13) {
                     ThreadLocalRandom.current().nextInt(12);
                     double doubleValue4;
                     if (mc.field_1724.method_5624()) {
                        doubleValue4 = 1.5;
                     } else {
                        doubleValue4 = 1.0;
                     }

                     doubleValue3 = doubleValue4;
                  } else {
                     double doubleValue5;
                     if (PlayerInteractionAccess.getPlayer(mc).method_5624()) {
                        doubleValue5 = 1.2;
                     } else {
                        doubleValue5 = 0.8;
                     }

                     doubleValue3 = doubleValue5;
                  }

                  class_243 vec3d2 = var2.method_73189().method_1019(vec3d.method_1021(doubleValue3));
                  class_2338 blockPos2 = class_2338.method_49638(vec3d2);
                  if (mc.field_1687.method_8320(blockPos2).method_26204() != class_2246.field_10343
                     && mc.field_1687.method_8320(blockPos2).method_26204() != PlayerInteractionAccess.getWATER()) {
                     if (!mc.field_1687.method_8320(blockPos2).method_26215()) {
                        blockPos2 = blockPos;
                     }

                     class_2338 blockPos3 = blockPos2.method_10074();
                     if (!mc.field_1687.method_8320(blockPos3).method_26215()) {
                        double doubleValue6 = PlayerInteractionAccess.getPlayer(mc).method_73189().method_1022(class_243.method_24953(blockPos2));
                        if (!(doubleValue6 > 4.5)) {
                           int selectedSlot = mc.field_1724.method_31548().method_67532();
                           float yaw = mc.field_1724.method_36454();
                           float pitch = mc.field_1724.method_36455();
                           class_243 vec3d3 = class_243.method_24953(blockPos3);
                           class_243 vec3d4 = vec3d3.method_1031(0.0, 0.5, 0.0);
                           float[] floatArray = this.computeFloatArrayForVec3d(vec3d4);
                           class_746 player3 = PlayerInteractionAccess.getPlayer(mc);
                           player3.method_36456(floatArray[0]);
                           mc.field_1724.method_36457(floatArray[1]);
                           mc.field_1724.method_31548().method_61496(intValue);
                           class_2350 up = PlayerInteractionAccess.getUP();
                           class_3965 blockHitResult = new class_3965(vec3d4, up, blockPos3, false);
                           if (PlayerInteractionAccess.getInteractionManager(mc) != null) {
                              mc.field_1761.method_2896(PlayerInteractionAccess.getPlayer(mc), class_1268.field_5808, blockHitResult);
                           }

                           mc.field_1724.method_31548().method_61496(selectedSlot);
                           mc.field_1724.method_36456(yaw);
                           PlayerInteractionAccess.getPlayer(mc).method_36457(pitch);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public HitCobModule() {
      super("Hit Cob", "Places cobweb at player feet when you hit them (DO NOT USE ITS BEING TESTED)", ModuleCategory.COMBAT);
   }

   private float[] computeFloatArrayForVec3d(class_243 vec3d) {
      class_243 vec3d2 = vec3d.method_1020(PlayerInteractionAccess.getPlayer(mc).method_33571());
      double doubleValue = Math.sqrt(
         PlayerInteractionAccess.getX(vec3d2) * PlayerInteractionAccess.getX(vec3d2) + vec3d2.field_1350 * PlayerInteractionAccess.getZ(vec3d2)
      );
      float floatValue = (float)Math.toDegrees(Math.atan2(PlayerInteractionAccess.getZ(vec3d2), PlayerInteractionAccess.getX(vec3d2))) - 90.0F;
      float floatValue2 = (float)(-Math.toDegrees(Math.atan2(vec3d2.field_1351, doubleValue)));
      return new float[]{class_3532.method_15393(floatValue), class_3532.method_15363(floatValue2, -89.0F, 89.0F)};
   }

   private int computeInt() {
      for (int intValue = 0; intValue < 9; intValue++) {
         class_1799 stack = PlayerInteractionAccess.getPlayer(mc).method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_7909() == PlayerInteractionAccess.getCOBWEB2()) {
            return intValue;
         }
      }

      return -1;
   }
}
