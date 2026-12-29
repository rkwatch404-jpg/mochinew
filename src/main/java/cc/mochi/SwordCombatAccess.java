package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_636;
import net.minecraft.class_6862;

public class SwordCombatAccess {
   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }
}
