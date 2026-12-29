package cc.mochi262;

import net.minecraft.world.item.component.AttackRange;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Block;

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
