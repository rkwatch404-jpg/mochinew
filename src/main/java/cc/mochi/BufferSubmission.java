package cc.mochi;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;

public class BufferSubmission {
   public static void updateStateForBufferBuilder(BufferBuilder bufferBuilder) {
      MeshData builtBuffer = bufferBuilder.buildOrThrow();
      if (builtBuffer != null) {
         builtBuffer.close();
      }
   }
}
