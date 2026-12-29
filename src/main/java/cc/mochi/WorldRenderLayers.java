package cc.mochi;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.Identifier;

final class WorldRenderLayers {
   static final RenderPipeline renderPipeline2 = RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
      .withLocation(Identifier.lambda$read$0("mochi", "pipeline/world_fill"))
      .withCull(false)
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, Mode.TRIANGLES)
      .build();
   static final RenderPipeline renderPipeline = RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
      .withLocation(Identifier.lambda$read$0("mochi", "pipeline/world_fill_through_walls"))
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, Mode.TRIANGLES)
      .build();
   static final RenderPipeline renderPipeline3 = RenderPipeline.builder(new Snippet[]{RenderPipelines.LINES_SNIPPET})
      .withLocation(Identifier.lambda$read$0("mochi", "pipeline/world_lines"))
      .withDepthWrite(false)
      .build();
   static final RenderPipeline renderPipeline4 = RenderPipeline.builder(new Snippet[]{RenderPipelines.LINES_SNIPPET})
      .withLocation(Identifier.lambda$read$0("mochi", "pipeline/world_lines_through_walls"))
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   static final RenderType renderLayer3 = RenderType.lambda$new$0(
      "mochi_world_fill", RenderSetup.getTextures(renderPipeline2).sortOnUpload().lambda$withTexture$1(65536).createRenderSetup()
   );
   static final RenderType renderLayer = RenderType.lambda$new$0(
      "mochi_world_fill_through_walls", RenderSetup.getTextures(renderPipeline).sortOnUpload().lambda$withTexture$1(65536).createRenderSetup()
   );
   static final RenderType renderLayer4 = RenderType.lambda$new$0(
      "mochi_world_lines", RenderSetup.getTextures(renderPipeline3).lambda$withTexture$1(LayeringTransform.VIEW_OFFSET_Z_LAYERING).sortOnUpload().lambda$withTexture$1(65536).createRenderSetup()
   );
   static final RenderType renderLayer2 = RenderType.lambda$new$0(
      "mochi_world_lines_through_walls", RenderSetup.getTextures(renderPipeline4).sortOnUpload().lambda$withTexture$1(65536).createRenderSetup()
   );

   private WorldRenderLayers() {
   }
}
