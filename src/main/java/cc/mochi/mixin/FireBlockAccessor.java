package cc.mochi.mixin;

import net.minecraft.FireBlock;
import net.minecraft.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(FireBlock.class)
public interface FireBlockAccessor {
   @Invoker("isFlammable")
   boolean mochi$isFlammable(BlockState var1);
}
