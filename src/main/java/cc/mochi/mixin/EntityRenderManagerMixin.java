package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import net.minecraft.EntityRenderState;
import net.minecraft.SubmitNodeCollector;
import net.minecraft.CameraRenderState;
import net.minecraft.Entity;
import net.minecraft.PoseStack;
import net.minecraft.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderManagerMixin {
   @Inject(method = "render", at = @At("HEAD"))
   private void mochi$beginOutline(
      EntityRenderState state, CameraRenderState cameraState, double x, double y, double z, PoseStack matrices, SubmitNodeCollector queue, CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForEntityRenderState(state);
   }

   @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
   private void mochi$tagOutline(Entity entity, float tickProgress, CallbackInfoReturnable<EntityRenderState> cir) {
      ItemMeshRenderer.updateStateForEntity(entity, (EntityRenderState)cir.getReturnValue());
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void mochi$endOutline(
      EntityRenderState state, CameraRenderState cameraState, double x, double y, double z, PoseStack matrices, SubmitNodeCollector queue, CallbackInfo ci
   ) {
      ItemMeshRenderer.updateState6();
   }
}
