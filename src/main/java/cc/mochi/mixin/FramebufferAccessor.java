package cc.mochi262.mixin;

import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = RenderTarget.class, remap = false)
public interface FramebufferAccessor {
   @Accessor("colorTexture:Lcom/mojang/blaze3d/textures/GpuTexture;")
   void mochi$setColorAttachment(GpuTexture var1);

   @Accessor("colorTextureView:Lcom/mojang/blaze3d/textures/GpuTextureView;")
   void mochi$setColorAttachmentView(GpuTextureView var1);
}
