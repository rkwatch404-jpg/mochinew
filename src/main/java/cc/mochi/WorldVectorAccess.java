package cc.mochi;

import net.minecraft.class_238;
import net.minecraft.class_243;

public class WorldVectorAccess {
   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static double getMaxZ(class_238 box) {
      return box.field_1324;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static double getMaxX(class_238 box) {
      return box.field_1320;
   }

   public static HazardKind getFALL() {
      return HazardKind.FALL;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static HazardKind getVOID() {
      return HazardKind.VOID;
   }

   public static HazardKind getBERRY_BUSH() {
      return HazardKind.BERRY_BUSH;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static double getMaxY(class_238 box) {
      return box.field_1325;
   }

   public static HazardKind getCOBWEB() {
      return HazardKind.COBWEB;
   }

   public static HazardKind getPOWDER_SNOW() {
      return HazardKind.POWDER_SNOW;
   }
}
