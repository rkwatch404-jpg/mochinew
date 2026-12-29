package cc.mochi.mixin;

import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MouseHandler.class)
public interface MouseHandlerAccessor {
   @Invoker("onMouseButton")
   void press(long var1, MouseButtonInfo var3, int var4);
}
