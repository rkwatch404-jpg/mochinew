package cc.mochi.mixin;

import cc.mochi.GlCapabilities;
import cc.mochi.ItemMeshRenderer;
import cc.mochi.MochiClient;
import cc.mochi.ProjectionMatrices;
import cc.mochi.RotationManager;
import cc.mochi.StreamRenderLayers;
import cc.mochi.event.impl.render.RenderHandPostEvent;
import cc.mochi.event.impl.render.RenderWorldPostEvent;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
   @Shadow
   @Final
   private GuiRenderer guiRenderer;
   @Shadow
   @Final
   private FogRenderer fogRenderer;

   @Inject(method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V", at = @At("TAIL"))
   private void mochi$endStreamFrame(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
      GlCapabilities.updateState();
   }

   @Inject(
      method = "renderWorld",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )
   )
   private void onWorldRendered(DeltaTracker tickCounter, CallbackInfo ci) {
      MochiClient.INSTANCE.getMochiEventBus().post(new RenderWorldPostEvent());
   }

   @Inject(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V"))
   private void renderHand(DeltaTracker tickCounter, CallbackInfo ci) {
      Minecraft minecraftClient = Minecraft.getInstance();
      Camera camera = minecraftClient.gameRenderer.getMainCamera();
      float tickProgress = tickCounter.getGameTimeDeltaPartialTick(false);
      float floatValue = this.lambda$preloadUiShader$0(camera, tickProgress, true);
      ProjectionMatrices.matrix4f2.set(minecraftClient.gameRenderer.lambda$tryTakeScreenshotIfNeeded$5(floatValue));
      Vec3 cameraPos = camera.position();
      Quaternionf quaternionf = camera.rotation().conjugate(new Quaternionf());
      Matrix4f matrix4f = new Matrix4f().rotation(quaternionf);
      matrix4f.translate((float)(-cameraPos.x), (float)(-cameraPos.y), (float)(-cameraPos.z));
      ProjectionMatrices.matrix4f.set(matrix4f);
   }

   private void callback$mochi$renderScreenForStream$1() {
      this.guiRenderer.lambda$prepareText$2(this.fogRenderer.updateBuffer(FogMode.NONE));
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V")
   )
   private void mochi$renderScreenForStream(Screen screen, GuiGraphics context, int mouseX, int mouseY, float delta, Operation<Void> original) {
      GlCapabilities.updateStateForScreen(
         screen,
         () -> callback$mochi$renderScreenForStream$0(original, screen, context, mouseX, mouseY, delta),
         () -> this.callback$mochi$renderScreenForStream$1()
      );
   }

   @Inject(
      method = "renderHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"
      )
   )
   private void mochi$beginHandOutline(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
      Minecraft minecraftClient = Minecraft.getInstance();
      int framebufferWidth = minecraftClient.getWindow().getWidth();
      int framebufferHeight = minecraftClient.getWindow().getHeight();
      if (framebufferWidth > 0 && framebufferHeight > 0) {
         float floatValue = this.lambda$preloadUiShader$0(minecraftClient.gameRenderer.getMainCamera(), tickProgress, false);
         Matrix4f matrix4f = new Matrix4f().perspective(floatValue * (float) (Math.PI / 180.0), (float)framebufferWidth / framebufferHeight, 0.05F, 100.0F);
         ItemMeshRenderer.updateStateForMatrix4fc(positionMatrix, matrix4f);
      }
   }

   private static void callback$mochi$renderScreenForStream$0(Operation original, Screen screen, GuiGraphics context, int mouseX, int mouseY, float delta) {
      original.call(new Object[]{screen, context, mouseX, mouseY, delta});
   }

   @Inject(
      method = "renderHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
         shift = Shift.AFTER
      )
   )
   private void mochi$endHandOutline(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci) {
      ItemMeshRenderer.updateState();
      MochiClient.INSTANCE.getMochiEventBus().post(new RenderHandPostEvent());
   }

   @Shadow
   private float lambda$preloadUiShader$0(Camera camera, float tickDelta, boolean changingFov) {
      throw new AssertionError("shadowed");
   }

   @Inject(method = "renderWorld", at = @At("TAIL"))
   private void onRenderWorldTail(DeltaTracker tickCounter, CallbackInfo ci) {
      RotationManager.updateState2(tickCounter.getGameTimeDeltaPartialTick(true));
      StreamRenderLayers.updateState2();
   }
}
