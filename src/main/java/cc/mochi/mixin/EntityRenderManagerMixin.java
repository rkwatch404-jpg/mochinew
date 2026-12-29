package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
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
