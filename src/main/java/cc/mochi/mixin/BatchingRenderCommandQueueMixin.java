package cc.mochi262.mixin;

import cc.mochi262.ItemMeshRenderer;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_11788;
import net.minecraft.class_1921;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_11788.class, remap = false)
public class BatchingRenderCommandQueueMixin {
   @Inject(method = "submitItem", at = @At("HEAD"))
   private void mochi$captureItem(
      class_4587 matrices,
      class_811 displayContext,
      int light,
      int overlay,
      int outlineColors,
      int[] tintLayers,
      List<class_777> quads,
      class_1921 renderLayer,
      class_10445 glintType,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForMatrixStack(matrices, quads, renderLayer, light, overlay);
   }

   @Inject(method = "submitModelPart", at = @At("HEAD"))
   private void mochi$capturePart(
      class_630 part,
      class_4587 matrices,
      class_1921 renderLayer,
      int light,
      int overlay,
      class_1058 sprite,
      boolean sheeted,
      boolean hasGlint,
      int tintedColor,
      class_11792 crumblingOverlay,
      int outlineColor,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForModelPart(part, matrices, renderLayer, light, overlay, sprite);
   }

   @Inject(method = "submitModel", at = @At("HEAD"))
   private void mochi$captureModel(
      class_3879<?> model,
      Object state,
      class_4587 matrices,
      class_1921 renderLayer,
      int light,
      int overlay,
      int tintedColor,
      class_1058 sprite,
      int outlineColor,
      class_11792 crumblingOverlay,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForModel(model, state, matrices, renderLayer, light, overlay, sprite);
   }
}
