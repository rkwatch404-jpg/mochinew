package cc.mochi;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;

public class BoxAccess2 {
   public static Axis getX6() {
      return Axis.X;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static double getMaxZ(AABB box) {
      return box.maxZ;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static AxisDirection getPOSITIVE() {
      return AxisDirection.POSITIVE;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getMaxY(AABB box) {
      return box.maxY;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static Axis getY5() {
      return Axis.Y;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }
}
