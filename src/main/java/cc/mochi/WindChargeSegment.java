package cc.mochi262;

import net.minecraft.class_239;
import net.minecraft.class_243;

public record WindChargeSegment(int age, class_243 from, class_243 sweepEnd, class_239 hit, boolean burst) {
   public boolean getBurst2() {
      return getBurst(this);
   }

   public static class_239 getHit(WindChargeSegment windChargeSegment) {
      return windChargeSegment.hit;
   }

   public class_239 getHit2() {
      return this.hit;
   }

   public class_243 getSweepEnd() {
      return this.sweepEnd;
   }

   public class_243 getFrom() {
      return this.from;
   }

   public static int getAge(WindChargeSegment windChargeSegment) {
      return windChargeSegment.age;
   }

   public static boolean getBurst(WindChargeSegment windChargeSegment) {
      return windChargeSegment.burst;
   }

   public int getAge2() {
      return getAge(this);
   }

   public boolean checkCondition() {
      return this.burst || getHit(this) != null;
   }
}
