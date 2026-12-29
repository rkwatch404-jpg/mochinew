package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1309;
import net.minecraft.class_243;

public final class CombatEntityPredicates implements MinecraftAccess {
   public static boolean testLivingEntity(class_1309 livingEntity) {
      byte byteValue = 19;
      ThreadLocalRandom.current().nextInt(13);
      if (livingEntity == null) {
         return true;
      }

      if (!livingEntity.method_31747()) {
         return true;
      }

      if (mc.field_1724 == null) {
         return false;
      }

      class_243 vec3d = mc.field_1724.method_73189().method_1020(livingEntity.method_73189());
      if (vec3d.method_1027() == 0.0) {
         return true;
      }

      vec3d = vec3d.method_1029();
      double doubleValue = Math.toRadians(livingEntity.method_36454());
      double doubleValue2 = Math.toRadians(livingEntity.method_36455());
      class_243 vec3d2 = new class_243(-Math.sin(doubleValue) * Math.cos(doubleValue2), -Math.sin(doubleValue2), Math.cos(doubleValue) * Math.cos(doubleValue2))
         .method_1029();
      double doubleValue3 = vec3d2.method_1026(vec3d);
      boolean var10;
      if (doubleValue3 < -0.06) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }
}
