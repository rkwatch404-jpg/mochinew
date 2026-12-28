package cc.mochi;

import net.minecraft.class_243;
import net.minecraft.class_3965;

public record BlockAim(class_243 point, float yaw, float pitch, class_3965 hit) {
   public static float getPitch(BlockAim blockAim) {
      return blockAim.pitch;
   }

   public static float getYaw(BlockAim blockAim) {
      return blockAim.yaw;
   }

   public class_243 getPoint2() {
      return getPoint(this);
   }

   public class_3965 getHit() {
      return this.hit;
   }

   public float getPitch2() {
      return getPitch(this);
   }

   public static class_243 getPoint(BlockAim blockAim) {
      return blockAim.point;
   }

   public float getYaw2() {
      return getYaw(this);
   }
}
