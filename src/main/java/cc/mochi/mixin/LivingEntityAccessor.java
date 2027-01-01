package cc.mochi262.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = LivingEntity.class, remap = false)
public interface LivingEntityAccessor {
   @Accessor("attackStrengthTicker:I")
   void setTicksSinceLastAttack(int var1);

   @Accessor("noJumpDelay:I")
   void setJumpingCooldown(int var1);
}
