package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class BlockInteractUtils implements MinecraftAccess {
   public static boolean testWorld(class_1937 world, class_746 clientPlayerEntity, class_3965 blockHitResult, class_243 vec3d) {
      if (world != null) {
         ThreadLocalRandom.current().nextInt(6);
         if (clientPlayerEntity != null) {
            return testBlockHitResult2(
               blockHitResult,
               vec3d,
               clientPlayerEntity.method_55754(),
               (objectValue, objectValue2) -> raycast(world, clientPlayerEntity, (class_243)objectValue, (class_243)objectValue2)
            );
         }
      }

      return false;
   }

   public static class_2338 computeBlockPosForBlockHitResult(class_3965 blockHitResult) {
      if (blockHitResult != null && MinecraftClientAccess4.getWorld(mc) != null) {
         class_2680 blockState = mc.field_1687.method_8320(blockHitResult.method_17777());
         byte byteValue;
         if (!blockState.method_45474() && !blockState.method_27852(MinecraftClientAccess4.getFIRE()) && !blockState.method_27852(class_2246.field_22089)) {
            byteValue = 0;
         } else {
            byteValue = 1;
         }

         byte byteValue2 = byteValue;
         return byteValue2 != 0 ? blockHitResult.method_17777() : blockHitResult.method_17777().method_10093(blockHitResult.method_17780());
      } else {
         return null;
      }
   }

   public static class_2338 computeBlockPos() {
      class_3965 blockHitResult = computeBlockHitResult2();
      return blockHitResult != null && blockHitResult.method_17783() == MinecraftClientAccess4.getBLOCK()
         ? computeBlockPosForBlockHitResult(blockHitResult)
         : null;
   }

   public static class_239 computeHitResult(float floatValue, float floatValue2, double doubleValue) {
      if (mc.field_1724 != null && mc.field_1687 != null) {
         class_243 eyePos = MinecraftClientAccess4.getPlayer(mc).method_33571();
         class_243 vec3d = computeVec3d(floatValue2, floatValue);
         double blockInteractionRange = mc.field_1724.method_55754();
         class_243 vec3d2 = eyePos.method_1019(vec3d.method_1021(blockInteractionRange));
         class_3965 blockHitResult = MinecraftClientAccess4.getWorld(mc)
            .method_17742(new class_3959(eyePos, vec3d2, MinecraftClientAccess4.getOUTLINE(), MinecraftClientAccess4.getNONE(), mc.field_1724));
         class_243 vec3d3 = eyePos.method_1019(vec3d.method_1021(doubleValue));
         class_238 box = new class_238(eyePos, vec3d3).method_1014(1.0);
         class_3966 entityCollision = class_1675.method_37226(
            MinecraftClientAccess4.getWorld(mc), mc.field_1724, eyePos, vec3d3, box, entity -> testEntity(entity), 0.3F
         );
         if (entityCollision != null) {
            double doubleValue2;
            if (blockHitResult != null) {
               doubleValue2 = eyePos.method_1025(blockHitResult.method_17784());
            } else {
               doubleValue2 = Double.MAX_VALUE;
            }

            double doubleValue22 = doubleValue2;
            double doubleValue4 = eyePos.method_1025(entityCollision.method_17784());
            if (doubleValue4 < doubleValue22) {
               return entityCollision;
            }
         }

         return blockHitResult;
      } else {
         return null;
      }
   }

   public static class_239 computeHitResult2() {
      if (mc.field_1724 != null && mc.field_1687 != null) {
         class_746 player4 = MinecraftClientAccess4.getPlayer(mc);
         return player4.method_76762(1.0F, mc.field_1724);
      } else {
         return null;
      }
   }

   public static class_3965 computeBlockHitResult(float floatValue, float floatValue2) {
      if (MinecraftClientAccess4.getPlayer(mc) != null && MinecraftClientAccess4.getWorld(mc) != null) {
         ThreadLocalRandom.current().nextInt(15);
         class_243 eyePos = mc.field_1724.method_33571();
         class_243 vec3d = computeVec3d(floatValue2, floatValue);
         double blockInteractionRange = MinecraftClientAccess4.getPlayer(mc).method_55754();
         return MinecraftClientAccess4.getWorld(mc)
            .method_17742(
               new class_3959(
                  eyePos,
                  eyePos.method_1019(vec3d.method_1021(blockInteractionRange)),
                  MinecraftClientAccess4.getOUTLINE(),
                  MinecraftClientAccess4.getNONE(),
                  MinecraftClientAccess4.getPlayer(mc)
               )
            );
      } else {
         return null;
      }
   }

   public static class_3965 computeBlockHitResult2() {
      if (MinecraftClientAccess4.getPlayer(mc) != null && mc.field_1687 != null) {
         class_243 eyePos = MinecraftClientAccess4.getPlayer(mc).method_33571();
         class_243 rotationVec = mc.field_1724.method_5828(1.0F);
         double blockInteractionRange = mc.field_1724.method_55754();
         return MinecraftClientAccess4.getWorld(mc)
            .method_17742(
               new class_3959(
                  eyePos,
                  eyePos.method_1019(rotationVec.method_1021(blockInteractionRange)),
                  class_3960.field_17559,
                  class_242.field_1348,
                  MinecraftClientAccess4.getPlayer(mc)
               )
            );
      } else {
         return null;
      }
   }

   public static class_3965 computeBlockHitResult3() {
      if (mc.field_1724 != null && MinecraftClientAccess4.getWorld(mc) != null) {
         class_243 eyePos = mc.field_1724.method_33571();
         class_243 vec3d = eyePos.method_1019(MinecraftClientAccess4.getPlayer(mc).method_5828(1.0F).method_1021(mc.field_1724.method_55754()));
         class_3965 blockHitResult = mc.field_1687
            .method_17742(new class_3959(eyePos, vec3d, MinecraftClientAccess4.getOUTLINE(), MinecraftClientAccess4.getSOURCE_ONLY(), mc.field_1724));
         return blockHitResult.method_17783() == MinecraftClientAccess4.getBLOCK() && blockHitResult instanceof class_3965 ? blockHitResult : null;
      } else {
         return null;
      }
   }

   private static boolean testEntity(class_1297 entity) {
      if (!entity.method_7325() && entity != mc.field_1724 && entity.method_5863()) {
         ThreadLocalRandom.current().nextInt(13);
         return true;
      } else {
         return false;
      }
   }

   public static boolean testBlockHitResult(class_3965 blockHitResult, class_243 vec3d) {
      return testWorld(mc.field_1687, mc.field_1724, blockHitResult, vec3d);
   }

   private static class_3965 raycast(class_1937 world, class_746 clientPlayerEntity, class_243 vec3d, class_243 vec3d2) {
      return world.method_17742(new class_3959(vec3d, vec3d2, class_3960.field_17559, MinecraftClientAccess4.getNONE(), clientPlayerEntity));
   }

   static boolean testBlockHitResult2(class_3965 blockHitResult, class_243 vec3d, double doubleValue, BiFunction biFunction) {
      if (blockHitResult != null
         && blockHitResult.method_17783() == class_240.field_1332
         && testVec3d(vec3d)
         && testVec3d(blockHitResult.method_17784())
         && Double.isFinite(doubleValue)
         && !(doubleValue <= 0.0)
         && biFunction != null) {
         class_243 vec3d2 = blockHitResult.method_17784().method_1020(vec3d);
         double doubleValue2 = vec3d2.method_1033();
         if (Double.isFinite(doubleValue2) && !(doubleValue2 < 1.0E-7) && !(doubleValue2 > doubleValue)) {
            class_243 vec3d3 = blockHitResult.method_17784().method_1019(vec3d2.method_1021(1.0E-4 / doubleValue2));
            class_3965 blockHitResult2 = (class_3965)biFunction.apply(vec3d, vec3d3);
            return blockHitResult2 != null
               && blockHitResult2.method_17783() == MinecraftClientAccess4.getBLOCK()
               && blockHitResult2.method_17777().equals(blockHitResult.method_17777())
               && blockHitResult2.method_17780() == blockHitResult.method_17780();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static class_2338 computeBlockPos2() {
      class_3965 blockHitResult = computeBlockHitResult2();
      return blockHitResult != null && blockHitResult.method_17783() == class_240.field_1332 ? blockHitResult.method_17777() : null;
   }

   public static class_3965 computeBlockHitResultForBlockPos(class_2338 blockPos) {
      class_3965 blockHitResult = computeBlockHitResult3();
      return blockHitResult != null && blockHitResult.method_17777().equals(blockPos) ? blockHitResult : null;
   }

   public static class_3965 computeBlockHitResultForBlockPos2(class_2338 blockPos) {
      class_3965 blockHitResult = computeBlockHitResult2();
      return blockHitResult != null
            && blockHitResult.method_17783() == MinecraftClientAccess4.getBLOCK()
            && blockPos.equals(computeBlockPosForBlockHitResult(blockHitResult))
         ? blockHitResult
         : null;
   }

   public static class_239 computeHitResult3(float floatValue, float floatValue2) {
      double entityInteractionRange;
      if (MinecraftClientAccess4.getPlayer(mc) != null) {
         entityInteractionRange = MinecraftClientAccess4.getPlayer(mc).method_55755();
      } else {
         entityInteractionRange = 3.0;
         ThreadLocalRandom.current().nextInt(7);
      }

      double entityInteractionRange2 = entityInteractionRange;
      return computeHitResult(floatValue, floatValue2, entityInteractionRange2);
   }

   public static class_243 computeVec3d(float floatValue, float floatValue2) {
      float floatValue3 = floatValue * (float) (Math.PI / 180.0);
      float floatValue4 = -floatValue2 * (float) (Math.PI / 180.0);
      float floatValue5 = (float)Math.cos(floatValue4);
      float floatValue6 = (float)Math.sin(floatValue4);
      float floatValue7 = (float)Math.cos(floatValue3);
      float floatValue8 = (float)Math.sin(floatValue3);
      return new class_243(floatValue6 * floatValue7, -floatValue8, floatValue5 * floatValue7);
   }

   private BlockInteractUtils() {
   }

   public static class_3965 computeBlockHitResultForBlockPos3(class_2338 blockPos) {
      class_3965 blockHitResult = computeBlockHitResult2();
      if (blockHitResult != null) {
         ThreadLocalRandom.current().nextInt(9);
         if (blockHitResult.method_17783() == MinecraftClientAccess4.getBLOCK() && blockHitResult.method_17777().equals(blockPos)) {
            return blockHitResult;
         }
      }

      return null;
   }

   private static boolean testVec3d(class_243 vec3d) {
      return vec3d != null
         && Double.isFinite(MinecraftClientAccess4.getX(vec3d))
         && Double.isFinite(MinecraftClientAccess4.getY(vec3d))
         && Double.isFinite(vec3d.field_1350);
   }
}
