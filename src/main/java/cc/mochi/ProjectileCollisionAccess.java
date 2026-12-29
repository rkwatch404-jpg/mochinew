package cc.mochi262;

import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_243;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;

public class ProjectileCollisionAccess {
   public static Predicate<class_1297> getCAN_HIT() {
      return class_1301.field_52443;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static boolean getNoClip(class_1297 entity) {
      return entity.field_5960;
   }

   public static class_240 getMISS() {
      return class_240.field_1333;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_242 getNONE() {
      return class_242.field_1348;
   }
}
