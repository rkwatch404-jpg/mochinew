package cc.mochi262;

import net.minecraft.class_243;

public record WindIntercept(int age, class_243 point, class_243 windPos) {
   public static class_243 getWindPos(WindIntercept windIntercept) {
      return windIntercept.windPos;
   }

   public static int getAge(WindIntercept windIntercept) {
      return windIntercept.age;
   }

   public class_243 getWindPos2() {
      return getWindPos(this);
   }

   public class_243 getPoint() {
      return this.point;
   }

   public int getAge2() {
      return getAge(this);
   }
}
