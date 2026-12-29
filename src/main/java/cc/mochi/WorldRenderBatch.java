package cc.mochi;

import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.renderer.rendertype.RenderType;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;

final class WorldRenderBatch {
   private BufferBuilder bufferBuilder;
   private ByteBufferBuilder bufferAllocator;
   private final RenderType renderLayer;
   private final Mode drawMode;
   private final boolean booleanState;

   public void updateState() {
      if (this.bufferBuilder != null) {
         try {
            MeshData builtBuffer = this.bufferBuilder.addVertex();
            if (builtBuffer != null) {
               builtBuffer.close();
            }
         } catch (RuntimeException var5) {
         } finally {
            this.bufferBuilder = null;
         }
      }
   }

   public void updateState2() {
      if (this.bufferBuilder != null) {
         MeshData builtBuffer = this.bufferBuilder.addVertex();
         this.bufferBuilder = null;
         if (builtBuffer != null) {
            this.renderLayer.lambda$new$0(builtBuffer);
         }
      }
   }

   public BufferBuilder computeBufferBuilder() {
      if (this.bufferBuilder == null) {
         if (this.bufferAllocator == null) {
            this.bufferAllocator = new ByteBufferBuilder(65536);
         }

         this.bufferBuilder = new BufferBuilder(this.bufferAllocator, this.drawMode, this.booleanState ? DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH : DefaultVertexFormat.POSITION_COLOR);
      }

      return this.bufferBuilder;
   }

   public WorldRenderBatch(RenderType renderLayer2, Mode drawMode2, boolean booleanState2) {
      this.renderLayer = renderLayer2;
      this.drawMode = drawMode2;
      this.booleanState = booleanState2;
   }
}
