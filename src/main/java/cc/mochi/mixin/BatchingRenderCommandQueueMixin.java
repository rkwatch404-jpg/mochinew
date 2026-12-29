package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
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
