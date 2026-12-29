package cc.mochi262;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_10799;
import net.minecraft.class_12245;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;

final class WorldRenderLayers {
   static final RenderPipeline renderPipeline2 = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
      .withLocation(class_2960.method_60655("mochi", "pipeline/world_fill"))
      .withCull(false)
      .withVertexFormat(class_290.field_1576, class_5596.field_27379)
      .build();
   static final RenderPipeline renderPipeline = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
      .withLocation(class_2960.method_60655("mochi", "pipeline/world_fill_through_walls"))
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withVertexFormat(class_290.field_1576, class_5596.field_27379)
      .build();
   static final RenderPipeline renderPipeline3 = RenderPipeline.builder(new Snippet[]{class_10799.field_56859})
      .withLocation(class_2960.method_60655("mochi", "pipeline/world_lines"))
      .withDepthWrite(false)
      .build();
   static final RenderPipeline renderPipeline4 = RenderPipeline.builder(new Snippet[]{class_10799.field_56859})
      .withLocation(class_2960.method_60655("mochi", "pipeline/world_lines_through_walls"))
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   static final class_1921 renderLayer3 = class_1921.method_75940(
      "mochi_world_fill", class_12247.method_75927(renderPipeline2).method_75937().method_75929(65536).method_75938()
   );
   static final class_1921 renderLayer = class_1921.method_75940(
      "mochi_world_fill_through_walls", class_12247.method_75927(renderPipeline).method_75937().method_75929(65536).method_75938()
   );
   static final class_1921 renderLayer4 = class_1921.method_75940(
      "mochi_world_lines", class_12247.method_75927(renderPipeline3).method_75930(class_12245.field_63976).method_75937().method_75929(65536).method_75938()
   );
   static final class_1921 renderLayer2 = class_1921.method_75940(
      "mochi_world_lines_through_walls", class_12247.method_75927(renderPipeline4).method_75937().method_75929(65536).method_75938()
   );

   private WorldRenderLayers() {
   }
}
