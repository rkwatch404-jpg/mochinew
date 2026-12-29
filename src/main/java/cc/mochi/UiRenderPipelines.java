package cc.mochi262;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_2960;

final class UiRenderPipelines {
   static final VertexFormatElement SHAPE_ELEMENT = registerVertexElement();
   static final VertexFormatElement RADII_ELEMENT = registerVertexElement();
   static final VertexFormatElement STYLE_ELEMENT = registerVertexElement();
   static final VertexFormatElement TEXTURE_COORDINATE_ELEMENT = registerVertexElement();
   static final VertexFormat UI_VERTEX_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("Color", VertexFormatElement.COLOR)
      .add("Shape", SHAPE_ELEMENT)
      .add("Radii", RADII_ELEMENT)
      .add("Style", STYLE_ELEMENT)
      .add("TexCoord", TEXTURE_COORDINATE_ELEMENT)
      .build();
   static final RenderPipeline UI = createUiPipeline("pipeline/ui", false);
   static final RenderPipeline UI_EMISSIVE = createUiPipeline("pipeline/ui_emissive", true);
   static final RenderPipeline BLOOM_PREFILTER = fullscreenPipelineBuilder("pipeline/bloom_prefilter", "bloom/downsample")
      .withShaderDefine("MOCHI_PREFILTER")
      .withUniform("MochiBloom", class_10789.field_60031)
      .withSampler("Source")
      .withoutBlend()
      .build();
   static final RenderPipeline BLOOM_DOWNSAMPLE = fullscreenPipelineBuilder("pipeline/bloom_downsample", "bloom/downsample")
      .withUniform("MochiBloom", class_10789.field_60031)
      .withSampler("Source")
      .withoutBlend()
      .build();
   static final RenderPipeline BLOOM_UPSAMPLE = fullscreenPipelineBuilder("pipeline/bloom_upsample", "bloom/upsample")
      .withUniform("MochiBloom", class_10789.field_60031)
      .withSampler("Source")
      .withBlend(BlendFunction.ADDITIVE)
      .build();
   static final RenderPipeline BLOOM_COMPOSITE = fullscreenPipelineBuilder("pipeline/bloom_composite", "bloom/composite")
      .withUniform("MochiBloom", class_10789.field_60031)
      .withSampler("Source")
      .withSampler("Core")
      .withBlend(BlendFunction.ADDITIVE)
      .withColorWrite(true, false)
      .build();
   static final RenderPipeline AURORA_BACKDROP = fullscreenPipelineBuilder("pipeline/aurora_backdrop", "backdrop/aurora")
      .withUniform("MochiBackdrop", class_10789.field_60031)
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withColorWrite(true, false)
      .build();
   private static final List<RenderPipeline> ALL_PIPELINES = List.of(
      UI, UI_EMISSIVE, BLOOM_PREFILTER, BLOOM_DOWNSAMPLE, BLOOM_UPSAMPLE, BLOOM_COMPOSITE, AURORA_BACKDROP
   );
   private static final Map<String, String> SHADER_SOURCE_CACHE = new ConcurrentHashMap<>();

   private static Builder fullscreenPipelineBuilder(String pipelinePath, String fragmentShaderPath) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("mochi", pipelinePath))
         .withVertexShader(class_2960.method_60655("mochi", "bloom/fullscreen"))
         .withFragmentShader(class_2960.method_60655("mochi", fragmentShaderPath))
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
   }

   private static String loadShaderSource(class_2960 shaderId, ShaderType shaderType) {
      if (!"mochi".equals(shaderId.method_12836())) {
         return null;
      }

      String string = "assets/mochi/shaders/" + shaderId.method_12832() + (shaderType == ShaderType.VERTEX ? ".vsh" : ".fsh");
      return SHADER_SOURCE_CACHE.computeIfAbsent(string, resourcePath -> readResourceUtf8(resourcePath));
   }

   private static VertexFormatElement registerVertexElement() {
      for (int intValue = 31; intValue > 6; intValue--) {
         if (VertexFormatElement.byId(intValue) == null) {
            return VertexFormatElement.register(intValue, 0, Type.FLOAT, Usage.GENERIC, 4);
         }
      }

      throw new IllegalStateException("No free vertex element id left for the 2D renderer");
   }

   private static String readResourceUtf8(String resourcePath) {
      InputStream resourceAsStream = UiRenderPipelines.class.getClassLoader().getResourceAsStream(resourcePath);
      if (resourceAsStream == null) {
         resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
      }

      if (resourceAsStream == null) {
         return null;
      }

      try {
         InputStream resourceAsStream2 = resourceAsStream;

         String string;
         try {
            string = new String(resourceAsStream2.readAllBytes(), StandardCharsets.UTF_8);
         } catch (Throwable failure) {
            if (resourceAsStream != null) {
               try {
                  resourceAsStream2.close();
               } catch (Throwable failure2) {
                  failure.addSuppressed(failure2);
               }
            }

            throw failure;
         }

         if (resourceAsStream != null) {
            resourceAsStream.close();
         }

         return string;
      } catch (IOException failure3) {
         return null;
      }
   }

   static void precompileAll() {
      GpuDevice device = RenderSystem.getDevice();

      for (RenderPipeline renderPipeline : ALL_PIPELINES) {
         CompiledRenderPipeline compiledRenderPipeline = device.precompilePipeline(
            renderPipeline, (shaderId, shaderType) -> loadShaderSource(shaderId, shaderType)
         );
         if (!compiledRenderPipeline.isValid()) {
            throw new IllegalStateException("2D pipeline " + renderPipeline.getLocation() + " failed to compile");
         }
      }
   }

   private UiRenderPipelines() {
   }

   private static RenderPipeline createUiPipeline(String pipelinePath, boolean emissive) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("mochi", pipelinePath))
         .withVertexShader(class_2960.method_60655("mochi", "ui/ui"))
         .withFragmentShader(class_2960.method_60655("mochi", "ui/ui"))
         .withUniform("MochiUi", class_10789.field_60031)
         .withSampler("Sampler0")
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(UI_VERTEX_FORMAT, class_5596.field_27382);
      if (emissive) {
         builder.withShaderDefine("MOCHI_EMISSIVE");
      }

      return builder.build();
   }
}
