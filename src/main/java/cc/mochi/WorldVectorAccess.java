package cc.mochi262;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class WorldVectorAccess {
   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static double getMaxZ(AABB box) {
      return box.maxZ;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static HazardKind getFALL() {
      return HazardKind.FALL;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static HazardKind getVOID() {
      return HazardKind.VOID;
   }

   public static HazardKind getBERRY_BUSH() {
      return HazardKind.BERRY_BUSH;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static double getMaxY(AABB box) {
      return box.maxY;
   }

   public static HazardKind getCOBWEB() {
      return HazardKind.COBWEB;
   }

   public static HazardKind getPOWDER_SNOW() {
      return HazardKind.POWDER_SNOW;
   }
}
