package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import cc.mochi.MochiClient;
import cc.mochi.Render3D;
import cc.mochi.StreamRenderLayers;
import cc.mochi.event.impl.render.Render3DEvent;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.DeltaTracker;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class WorldRendererMixin {
   @Inject(
      method = "lambda$addMainPass$1",
      at = @At(value = "INVOKE:LAST", target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V", shift = Shift.AFTER)
   )
   private void mochi$renderWorldVisuals(CallbackInfo ci) {
      Minecraft minecraftClient = Minecraft.getInstance();
      if (MochiClient.INSTANCE != null && minecraftClient.level != null && minecraftClient.gameRenderer != null) {
         Vec3 cameraPos = minecraftClient.gameRenderer.getMainCamera().position();
         float tickProgress = minecraftClient.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         boolean booleanValue = StreamRenderLayers.checkCondition2();
         Render3D.updateStateForVec3d2(cameraPos, tickProgress);

         try {
            MochiClient.INSTANCE.getMochiEventBus().post(new Render3DEvent(new PoseStack(), cameraPos, tickProgress));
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

   @Inject(method = "renderLevel", at = @At("HEAD"))
   private void mochi$beginOutlineFrame(
      GraphicsResourceAllocator allocator,
      DeltaTracker tickCounter,
      boolean renderBlockOutline,
      Camera camera,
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

   @Inject(method = "renderLevel", at = @At("RETURN"))
   private void mochi$endOutlineFrame(
      GraphicsResourceAllocator allocator,
      DeltaTracker tickCounter,
      boolean renderBlockOutline,
      Camera camera,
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
