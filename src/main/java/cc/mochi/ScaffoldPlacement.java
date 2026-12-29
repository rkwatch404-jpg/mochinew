package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;

public record ScaffoldPlacement(class_2338 cell, class_2338 support, class_2350 face, class_243 point, float yaw, float pitch, boolean ready) {
   public float getPitch2() {
      return getPitch(this);
   }

   public class_243 getPoint2() {
      return getPoint(this);
   }

   public class_2338 getSupport2() {
      return getSupport(this);
   }

   public static class_243 getPoint(ScaffoldPlacement scaffoldPlacement) {
      return scaffoldPlacement.point;
   }

   public float getYaw() {
      return this.yaw;
   }

   public static boolean getReady(ScaffoldPlacement scaffoldPlacement) {
      return scaffoldPlacement.ready;
   }

   public class_2350 getFace() {
      return this.face;
   }

   public class_2338 getCell2() {
      return getCell(this);
   }

   public static class_2338 getSupport(ScaffoldPlacement scaffoldPlacement) {
      return scaffoldPlacement.support;
   }

   public boolean getReady2() {
      return getReady(this);
   }

   public static class_2338 getCell(ScaffoldPlacement scaffoldPlacement) {
      return scaffoldPlacement.cell;
   }

   public static float getPitch(ScaffoldPlacement scaffoldPlacement) {
      return scaffoldPlacement.pitch;
   }
}
