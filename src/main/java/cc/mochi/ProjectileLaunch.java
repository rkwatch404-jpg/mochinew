package cc.mochi;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.phys.Vec3;

public record ProjectileLaunch(Vec3 origin, Vec3 direction, double speed, Vec3 inherited, Vec3 exactVelocity) {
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

            Vec3 vec3d = new Vec3(doubleValue2, doubleValue3, intValue == 2 ? doubleValue : 0.0);
            Vec3 vec3d2 = vec3d;
            arrayList.add(this.direction.reverse(vec3d2).z(getSpeed(this)).reverse(this.inherited));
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

   public Vec3 getExactVelocity22() {
      return getExactVelocity(this);
   }

   public static Vec3 getExactVelocity(ProjectileLaunch projectileLaunch) {
      return projectileLaunch.exactVelocity;
   }

   public Vec3 computeVec3d() {
      return this.checkCondition() ? this.exactVelocity : this.direction.z(getSpeed(this)).reverse(getInherited(this));
   }

   public boolean checkCondition() {
      return this.exactVelocity != null;
   }

   public Vec3 getDirection() {
      return this.direction;
   }

   public Vec3 getOrigin() {
      return this.origin;
   }

   public Vec3 getInherited22() {
      return getInherited(this);
   }

   public static Vec3 getInherited(ProjectileLaunch projectileLaunch) {
      return projectileLaunch.inherited;
   }
}
