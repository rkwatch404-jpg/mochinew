package cc.mochi262.mixin;

import cc.mochi262.StreamRenderLayers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11228;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = class_11228.class, remap = false)
public class GuiRendererMixin {
   private static void callback$mochi$replayIntoStreamFrame$0(Operation original, class_11228 renderer, GpuBufferSlice fogBuffer) {
      original.call(new Object[]{renderer, fogBuffer});
   }

   @WrapOperation(
      method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V")
   )
   private void mochi$replayIntoStreamFrame(class_11228 renderer, GpuBufferSlice fogBuffer, Operation<Void> original) {
      StreamRenderLayers.updateStateForRunnable2(() -> callback$mochi$replayIntoStreamFrame$0(original, renderer, fogBuffer));
   }
}
