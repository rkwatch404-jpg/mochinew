package cc.mochi262.mixin;

import cc.mochi262.ItemMeshRenderer;
import cc.mochi262.MochiClient;
import cc.mochi262.Render3D;
import cc.mochi262.StreamRenderLayers;
import cc.mochi262.event.impl.render.Render3DEvent;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_761.class, remap = false)
public class WorldRendererMixin {
   @Inject(
      method = "method_62214",
      at = @At(value = "INVOKE:LAST", target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V", shift = Shift.AFTER)
   )
   private void mochi$renderWorldVisuals(CallbackInfo ci) {
      class_310 minecraftClient = class_310.method_1551();
      if (MochiClient.INSTANCE != null && minecraftClient.field_1687 != null && minecraftClient.field_1773 != null) {
         class_243 cameraPos = minecraftClient.field_1773.method_19418().method_71156();
         float tickProgress = minecraftClient.method_61966().method_60637(true);
         boolean booleanValue = StreamRenderLayers.checkCondition2();
         Render3D.updateStateForVec3d2(cameraPos, tickProgress);

         try {
            MochiClient.INSTANCE.getMochiEventBus().post(new Render3DEvent(new class_4587(), cameraPos, tickProgress));
         } finally {
            try {
               Render3D.updateState11();
            } finally {
               if (booleanValue) {
                  StreamRenderLayers.updateState11();
               }
            }
         }
      }
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void mochi$beginOutlineFrame(
      class_9922 allocator,
      class_9779 tickCounter,
      boolean renderBlockOutline,
      class_4184 camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForMatrix4fc2(positionMatrix, basicProjectionMatrix);
      Render3D.mul(positionMatrix, basicProjectionMatrix);
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void mochi$endOutlineFrame(
      class_9922 allocator,
      class_9779 tickCounter,
      boolean renderBlockOutline,
      class_4184 camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateState3();
   }
}
