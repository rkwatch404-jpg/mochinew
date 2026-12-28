package cc.mochi.mixin;

import net.minecraft.class_2358;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_2358.class)
public interface FireBlockAccessor {
   @Invoker("isFlammable")
   boolean mochi$isFlammable(class_2680 var1);
}
