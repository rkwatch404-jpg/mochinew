package cc.mochi262.mixin;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = AbstractArrow.class, remap = false)
public interface PersistentProjectileAccessor {
   @Invoker("isInGround")
   boolean mochi$isInGround();
}
