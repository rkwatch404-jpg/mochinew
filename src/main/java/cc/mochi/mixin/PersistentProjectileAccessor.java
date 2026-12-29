package cc.mochi.mixin;

import net.minecraft.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractArrow.class)
public interface PersistentProjectileAccessor {
   @Invoker("isInGround")
   boolean mochi$isInGround();
}
