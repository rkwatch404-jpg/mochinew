package cc.mochi.mixin;

import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_276;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_276.class)
public interface FramebufferAccessor {
   @Accessor("colorAttachment")
   void mochi$setColorAttachment(GpuTexture var1);

   @Accessor("colorAttachmentView")
   void mochi$setColorAttachmentView(GpuTextureView var1);
}
