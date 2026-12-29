package cc.mochi262;

import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_1921;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_9799;
import net.minecraft.class_9801;

final class WorldRenderBatch {
   private class_287 bufferBuilder;
   private class_9799 bufferAllocator;
   private final class_1921 renderLayer;
   private final class_5596 drawMode;
   private final boolean booleanState;

   public void updateState() {
      if (this.bufferBuilder != null) {
         try {
            class_9801 builtBuffer = this.bufferBuilder.method_60794();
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
         class_9801 builtBuffer = this.bufferBuilder.method_60794();
         this.bufferBuilder = null;
         if (builtBuffer != null) {
            this.renderLayer.method_60895(builtBuffer);
         }
      }
   }

   public class_287 computeBufferBuilder() {
      if (this.bufferBuilder == null) {
         if (this.bufferAllocator == null) {
            this.bufferAllocator = new class_9799(65536);
         }

         this.bufferBuilder = new class_287(this.bufferAllocator, this.drawMode, this.booleanState ? class_290.field_63455 : class_290.field_1576);
      }

      return this.bufferBuilder;
   }

   public WorldRenderBatch(class_1921 renderLayer2, class_5596 drawMode2, boolean booleanState2) {
      this.renderLayer = renderLayer2;
      this.drawMode = drawMode2;
      this.booleanState = booleanState2;
   }
}
