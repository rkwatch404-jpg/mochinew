package cc.mochi262.mixin;

import net.minecraft.class_4604;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = class_761.class, remap = false)
public interface WorldRendererAccessor {
   @Accessor("capturedFrustum")
   class_4604 getFrustum();
}
