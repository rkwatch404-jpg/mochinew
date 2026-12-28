package cc.mochi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_243;

public record ProjectileLaunch(class_243 origin, class_243 direction, double speed, class_243 inherited, class_243 exactVelocity) {
   public List computeList() {
      if (this.checkCondition()) {
         return List.of(getExactVelocity(this));
      }

      ArrayList arrayList = new ArrayList(7);
      arrayList.add(this.computeVec3d());

      for (int intValue = 0; intValue < 3; intValue++) {
         byte byteValue = -1;

         do {
            ThreadLocalRandom.current().nextInt(13);
            double doubleValue = byteValue * 0.0103365;
            double doubleValue2;
            if (intValue == 0) {
               ThreadLocalRandom.current().nextInt(8);
               doubleValue2 = doubleValue;
            } else {
               ThreadLocalRandom.current().nextInt(8);
               doubleValue2 = 0.0;
            }

            double doubleValue3;
            if (intValue == 1) {
               doubleValue3 = doubleValue;
            } else {
               doubleValue3 = 0.0;
            }

            class_243 vec3d = new class_243(doubleValue2, doubleValue3, intValue == 2 ? doubleValue : 0.0);
            class_243 vec3d2 = vec3d;
            arrayList.add(this.direction.method_1019(vec3d2).method_1021(getSpeed(this)).method_1019(this.inherited));
            byteValue = (byte)(byteValue + 2);
         } while (byteValue <= 1);
      }

      return arrayList;
   }

   public static double getSpeed(ProjectileLaunch projectileLaunch) {
      return projectileLaunch.speed;
   }

   public double getSpeed2() {
      return this.speed;
   }

   public class_243 getExactVelocity22() {
      return getExactVelocity(this);
   }

   public static class_243 getExactVelocity(ProjectileLaunch projectileLaunch) {
      return projectileLaunch.exactVelocity;
   }

   public class_243 computeVec3d() {
      return this.checkCondition() ? this.exactVelocity : this.direction.method_1021(getSpeed(this)).method_1019(getInherited(this));
   }

   public boolean checkCondition() {
      return this.exactVelocity != null;
   }

   public class_243 getDirection() {
      return this.direction;
   }

   public class_243 getOrigin() {
      return this.origin;
   }

   public class_243 getInherited22() {
      return getInherited(this);
   }

   public static class_243 getInherited(ProjectileLaunch projectileLaunch) {
      return projectileLaunch.inherited;
   }
}
