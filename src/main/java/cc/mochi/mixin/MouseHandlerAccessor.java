package cc.mochi262.mixin;

import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = MouseHandler.class, remap = false)
public interface MouseHandlerAccessor {
   @Invoker("onButton")
   void press(long var1, MouseButtonInfo var3, int var4);
}
