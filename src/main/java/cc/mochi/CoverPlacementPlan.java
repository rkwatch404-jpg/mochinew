package cc.mochi262;

import java.util.List;
import net.minecraft.world.item.Item;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;

public record CoverPlacementPlan(
   BlockPos cell,
   BlockPos support,
   Direction face,
   Vec3 aimPoint,
   float yaw,
   float pitch,
   Item item,
   BlockState state,
   List<AABB> collision,
   double exposureBefore,
   double exposureAfter
) {
   public CoverPlacementPlan {
      collision = List.copyOf(collision);
   }

   public BlockPos getCell() {
      return this.cell;
   }

   public Direction getFace() {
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

   public static List<AABB> getCollision(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.collision;
   }

   public static Item getItem(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.item;
   }

   public double getExposureBefore() {
      return this.exposureBefore;
   }

   public float getYaw2() {
      return getYaw(this);
   }

   public Item getItem2() {
      return getItem(this);
   }

   public BlockPos getSupport2() {
      return getSupport(this);
   }

   public double getExposureAfter2() {
      return getExposureAfter(this);
   }

   public static Vec3 getAimPoint(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.aimPoint;
   }

   public static double getExposureAfter(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.exposureAfter;
   }

   public static float getPitch(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.pitch;
   }

   public static BlockPos getSupport(CoverPlacementPlan coverPlacementPlan) {
      return coverPlacementPlan.support;
   }

   public BlockState getState() {
      return this.state;
   }

   public Vec3 getAimPoint2() {
      return getAimPoint(this);
   }
}
