package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public final class HeldItemPredicates implements MinecraftAccess {
   public static boolean testItem(class_1792 item) {
      for (int intValue = 0; intValue < 9; intValue++) {
         class_1799 stack = MinecraftClientAccess36.getPlayer(mc).method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_7909() == item) {
            ThreadLocalRandom.current().nextInt(11);
            mc.field_1724.method_31548().method_61496(intValue);
            return true;
         }
      }

      return false;
   }
}
