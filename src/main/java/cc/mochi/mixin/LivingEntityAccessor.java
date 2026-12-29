package cc.mochi.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
   @Accessor("ticksSinceLastAttack")
   void setTicksSinceLastAttack(int var1);

   @Accessor("jumpingCooldown")
   void setJumpingCooldown(int var1);
}
