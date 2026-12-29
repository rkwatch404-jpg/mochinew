package cc.mochi262;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;

public record BlockAim(Vec3 point, float yaw, float pitch, BlockHitResult hit) {
   public static float getPitch(BlockAim blockAim) {
      return blockAim.pitch;
   }

   public static float getYaw(BlockAim blockAim) {
      return blockAim.yaw;
   }

   public Vec3 getPoint2() {
      return getPoint(this);
   }

   public BlockHitResult getHit() {
      return this.hit;
   }

   public float getPitch2() {
      return getPitch(this);
   }

   public static Vec3 getPoint(BlockAim blockAim) {
      return blockAim.point;
   }

   public float getYaw2() {
      return getYaw(this);
   }
}
