package cc.mochi;

import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;

public record CoverPlacementPlan(
   class_2338 cell,
   class_2338 support,
   class_2350 face,
   class_243 aimPoint,
   float yaw,
   float pitch,
   class_1792 item,
   class_2680 state,
   List<class_238> collision,
   double exposureBefore,
   double exposureAfter
) {
   public CoverPlacementPlan {
      collision = List.copyOf(collision);
   }

   public class_2338 getCell() {
      return this.cell;
   }

   public class_2350 getFace() {
      return this.face;
   }

   public List getCollision2() {
      return getCollision(this);
   }

   public static float getYaw(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.yaw;
   }

   public float getPitch2() {
      return getPitch(this);
   }

   public static List<class_238> getCollision(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.collision;
   }

   public static class_1792 getItem(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.item;
   }

   public double getExposureBefore() {
      return this.exposureBefore;
   }

   public float getYaw2() {
      return getYaw(this);
   }

   public class_1792 getItem2() {
      return getItem(this);
   }

   public class_2338 getSupport2() {
      return getSupport(this);
   }

   public double getExposureAfter2() {
      return getExposureAfter(this);
   }

   public static class_243 getAimPoint(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.aimPoint;
   }

   public static double getExposureAfter(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.exposureAfter;
   }

   public static float getPitch(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.pitch;
   }

   public static class_2338 getSupport(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.support;
   }

   public class_2680 getState() {
      return this.state;
   }

   public class_243 getAimPoint2() {
      return getAimPoint(this);
   }
}
