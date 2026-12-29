package cc.mochi;

import net.minecraft.AttackRange;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;
import net.minecraft.HitResult.Type;
import net.minecraft.ClipContext.Block;

public class DataComponentTypesAccess {
   public static DataComponentType<AttackRange> getATTACK_RANGE() {
      return DataComponents.ATTACK_RANGE;
   }

   public static Type getMISS() {
      return Type.MISS;
   }

   public static Block getCOLLIDER() {
      return Block.COLLIDER;
   }
}
