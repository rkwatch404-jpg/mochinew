package cc.mochi.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LevelRenderer.class)
public interface WorldRendererAccessor {
   @Accessor("capturedFrustum:Lnet/minecraft/client/renderer/culling/Frustum;")
   Frustum getFrustum();
}
