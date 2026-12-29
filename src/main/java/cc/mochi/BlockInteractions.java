package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1799;
import net.minecraft.class_3965;

public final class BlockInteractions implements MinecraftAccess {
   public static boolean isIn(class_1799 itemStack) {
      return itemStack.method_31573(SwordCombatAccess.getSWORDS());
   }

   public static void updateStateForBlockHitResult(class_3965 blockHitResult, boolean booleanValue) {
      class_1269 actionResult = SwordCombatAccess.getInteractionManager(mc).method_2896(mc.field_1724, class_1268.field_5808, blockHitResult);
      if (actionResult.method_23665() && booleanValue) {
         mc.field_1724.method_6104(SwordCombatAccess.getMAIN_HAND());
      }
   }
}
