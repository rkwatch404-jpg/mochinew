package cc.mochi262;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public record CartInterceptPlan(
   BlockPos rail, List<Vec3> path, int intercept, int placeOffset, AABB serverBox, AABB placeBox, Vec3 eye, AABB exposedBox
) {
   public AABB getServerBox2() {
      return getServerBox(this);
   }

   public BlockPos getRail2() {
      return getRail(this);
   }

   public AABB getExposedBox2() {
      return getExposedBox(this);
   }

   public static int getIntercept(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.intercept;
   }

   public static BlockPos getRail(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.rail;
   }

   public Vec3 getEye() {
      return this.eye;
   }

   public AABB getPlaceBox2() {
      return getPlaceBox(this);
   }

   public int getPlaceOffset2() {
      return getPlaceOffset(this);
   }

   public static int getPlaceOffset(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.placeOffset;
   }

   public Vec3 computeVec3d() {
      return ProjectileAimPlanner.computeVec3dForBlockPos(this.rail);
   }

   public int getIntercept2() {
      return getIntercept(this);
   }

   public static AABB getServerBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.serverBox;
   }

   public static AABB getExposedBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.exposedBox;
   }

   public static AABB getPlaceBox(CartInterceptPlan cartInterceptPlan) {
      return cartInterceptPlan.placeBox;
   }

   public List getPath() {
      return this.path;
   }
}
