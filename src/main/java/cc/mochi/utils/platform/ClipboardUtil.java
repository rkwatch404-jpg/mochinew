package cc.mochi262.utils.platform;

import cc.mochi262.MochiClient;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

public final class ClipboardUtil {
   public static String paste() {
      long longValue = windowHandle();
      return longValue == 0L ? null : GLFW.glfwGetClipboardString(longValue);
   }

   private static long windowHandle() {
      class_310 mc = MochiClient.mc;
      return mc != null && mc.method_22683() != null ? mc.method_22683().method_4490() : 0L;
   }

   private ClipboardUtil() {
   }

   public static void copy(String string) {
      long longValue = windowHandle();
      if (longValue != 0L && string != null) {
         GLFW.glfwSetClipboardString(longValue, string);
      }
   }
}
