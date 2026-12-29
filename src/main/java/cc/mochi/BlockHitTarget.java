package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;

public record BlockHitTarget(class_3965 hit, class_2338 cell, class_2680 state) {
   public static class_3965 getHit(BlockHitTarget blockHitTarget) {
      return blockHitTarget.hit;
   }

   public class_3965 getHit2() {
      return getHit(this);
   }

   public class_2680 getState2() {
      return getState(this);
   }

   public static class_2680 getState(BlockHitTarget blockHitTarget) {
      return blockHitTarget.state;
   }

   public class_2338 getCell() {
      return this.cell;
   }
}
