package cc.mochi.mixin;

import cc.mochi.GlCapabilities;
import cc.mochi.ItemMeshRenderer;
import cc.mochi.MochiClient;
import cc.mochi.NoHurtCamModule;
import cc.mochi.ProjectionMatrices;
import cc.mochi.RotationManager;
import cc.mochi.StreamRenderLayers;
import cc.mochi.event.impl.render.RenderHandPostEvent;
import cc.mochi.event.impl.render.RenderWorldPostEvent;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11228;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import net.minecraft.class_758.class_4596;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_757.class)
public class GameRendererMixin {
   @Shadow
   @Final
   private class_11228 field_59965;
   @Shadow
   @Final
   private class_758 field_60793;

   @Inject(method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V", at = @At("TAIL"))
   private void mochi$endStreamFrame(class_9779 tickCounter, boolean tick, CallbackInfo ci) {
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
   private void onWorldRendered(class_9779 tickCounter, CallbackInfo ci) {
      MochiClient.INSTANCE.getMochiEventBus().post(new RenderWorldPostEvent());
   }

   @Inject(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V"))
   private void renderHand(class_9779 tickCounter, CallbackInfo ci) {
      class_310 minecraftClient = class_310.method_1551();
      class_4184 camera = minecraftClient.field_1773.method_19418();
      float tickProgress = tickCounter.method_60637(false);
      float floatValue = this.method_3196(camera, tickProgress, true);
      ProjectionMatrices.matrix4f2.set(minecraftClient.field_1773.method_22973(floatValue));
      class_243 cameraPos = camera.method_71156();
      Quaternionf quaternionf = camera.method_23767().conjugate(new Quaternionf());
      Matrix4f matrix4f = new Matrix4f().rotation(quaternionf);
      matrix4f.translate((float)(-cameraPos.field_1352), (float)(-cameraPos.field_1351), (float)(-cameraPos.field_1350));
      ProjectionMatrices.matrix4f.set(matrix4f);
   }

   private void callback$mochi$renderScreenForStream$1() {
      this.field_59965.method_70890(this.field_60793.method_71109(class_4596.field_60101));
   }

   @Inject(method = "tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At("HEAD"), cancellable = true)
   private void onTiltViewWhenHurt(class_4587 matrices, float tickDelta, CallbackInfo ci) {
      if (NoHurtCamModule.checkCondition()) {
         ci.cancel();
      }
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V")
   )
   private void mochi$renderScreenForStream(class_437 screen, class_332 context, int mouseX, int mouseY, float delta, Operation<Void> original) {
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
      class_310 minecraftClient = class_310.method_1551();
      int framebufferWidth = minecraftClient.method_22683().method_4489();
      int framebufferHeight = minecraftClient.method_22683().method_4506();
      if (framebufferWidth > 0 && framebufferHeight > 0) {
         float floatValue = this.method_3196(minecraftClient.field_1773.method_19418(), tickProgress, false);
         Matrix4f matrix4f = new Matrix4f().perspective(floatValue * (float) (Math.PI / 180.0), (float)framebufferWidth / framebufferHeight, 0.05F, 100.0F);
         ItemMeshRenderer.updateStateForMatrix4fc(positionMatrix, matrix4f);
      }
   }

   private static void callback$mochi$renderScreenForStream$0(Operation original, class_437 screen, class_332 context, int mouseX, int mouseY, float delta) {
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
   private float method_3196(class_4184 camera, float tickDelta, boolean changingFov) {
      throw new AssertionError("shadowed");
   }

   @Inject(method = "renderWorld", at = @At("TAIL"))
   private void onRenderWorldTail(class_9779 tickCounter, CallbackInfo ci) {
      RotationManager.updateState2(tickCounter.method_60637(true));
      StreamRenderLayers.updateState2();
   }
}
