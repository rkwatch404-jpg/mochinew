package cc.mochi262.mixin;

import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = FireBlock.class, remap = false)
public interface FireBlockAccessor {
   @Invoker("canBurn")
   boolean mochi$isFlammable(BlockState var1);
}
