package cc.mochi.mixin;

import net.minecraft.Frustum;
import net.minecraft.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LevelRenderer.class)
public interface WorldRendererAccessor {
   @Accessor("capturedFrustum")
   Frustum getFrustum();
}
