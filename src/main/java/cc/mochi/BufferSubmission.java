package cc.mochi262;

import net.minecraft.class_287;
import net.minecraft.class_9801;

public class BufferSubmission {
   public static void updateStateForBufferBuilder(class_287 bufferBuilder) {
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }
   }
}
