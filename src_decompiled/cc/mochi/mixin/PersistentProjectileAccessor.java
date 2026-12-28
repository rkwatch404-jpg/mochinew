package cc.mochi.mixin;

import net.minecraft.class_1665;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_1665.class)
public interface PersistentProjectileAccessor {
   @Invoker("isInGround")
   boolean mochi$isInGround();
}
