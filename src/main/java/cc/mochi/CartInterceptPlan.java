package cc.mochi;

import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;

public record CartInterceptPlan(
   class_2338 rail, List<class_243> path, int intercept, int placeOffset, class_238 serverBox, class_238 placeBox, class_243 eye, class_238 exposedBox
) {
   public class_238 getServerBox2() {
      return getServerBox(this);
   }

   public class_2338 getRail2() {
      return getRail(this);
   }

   public class_238 getExposedBox2() {
      return getExposedBox(this);
   }

   public static int getIntercept(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.intercept;
   }

   public static class_2338 getRail(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.rail;
   }

   public class_243 getEye() {
      return this.eye;
   }

   public class_238 getPlaceBox2() {
      return getPlaceBox(this);
   }

   public int getPlaceOffset2() {
      return getPlaceOffset(this);
   }

   public static int getPlaceOffset(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.placeOffset;
   }

   public class_243 computeVec3d() {
      return ProjectileAimPlanner.computeVec3dForBlockPos(this.rail);
   }

   public int getIntercept2() {
      return getIntercept(this);
   }

   public static class_238 getServerBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.serverBox;
   }

   public static class_238 getExposedBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.exposedBox;
   }

   public static class_238 getPlaceBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.placeBox;
   }

   public List getPath() {
      return this.path;
   }
}
