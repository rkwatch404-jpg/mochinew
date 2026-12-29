package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import java.util.List;
import net.minecraft.TextureAtlasSprite;
import net.minecraft.SubmitNodeCollection;
import net.minecraft.RenderType;
import net.minecraft.Model;
import net.minecraft.PoseStack;
import net.minecraft.ModelPart;
import net.minecraft.BakedQuad;
import net.minecraft.ItemDisplayContext;
import net.minecraft.ItemStackRenderState.FoilType;
import net.minecraft.ModelFeatureRenderer.CrumblingOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SubmitNodeCollection.class)
public class BatchingRenderCommandQueueMixin {
   @Inject(method = "submitItem", at = @At("HEAD"))
   private void mochi$captureItem(
      PoseStack matrices,
      ItemDisplayContext displayContext,
      int light,
      int overlay,
      int outlineColors,
      int[] tintLayers,
      List<BakedQuad> quads,
      RenderType renderLayer,
      FoilType glintType,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForMatrixStack(matrices, quads, renderLayer, light, overlay);
   }

   @Inject(method = "submitModelPart", at = @At("HEAD"))
   private void mochi$capturePart(
      ModelPart part,
      PoseStack matrices,
      RenderType renderLayer,
      int light,
      int overlay,
      TextureAtlasSprite sprite,
      boolean sheeted,
      boolean hasGlint,
      int tintedColor,
      CrumblingOverlay crumblingOverlay,
      int outlineColor,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForModelPart(part, matrices, renderLayer, light, overlay, sprite);
   }

   @Inject(method = "submitModel", at = @At("HEAD"))
   private void mochi$captureModel(
      Model<?> model,
      Object state,
      PoseStack matrices,
      RenderType renderLayer,
      int light,
      int overlay,
      int tintedColor,
      TextureAtlasSprite sprite,
      int outlineColor,
      CrumblingOverlay crumblingOverlay,
      CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForModel(model, state, matrices, renderLayer, light, overlay, sprite);
   }
}
