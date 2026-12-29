package cc.mochi;

import net.minecraft.BufferBuilder;
import net.minecraft.MeshData;

public class BufferSubmission {
   public static void updateStateForBufferBuilder(BufferBuilder bufferBuilder) {
      MeshData builtBuffer = bufferBuilder.buildOrThrow();
      if (builtBuffer != null) {
         builtBuffer.close();
      }
   }
}
