package cc.mochi262.utils.combat;

import cc.mochi262.utils.keybinding.simulation.CursorMovementSimulator;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

public final class SystemInputSimulator {
   private static final CursorMovementSimulator LEGACY_CURSOR = new CursorMovementSimulator();

   public static boolean moveCursorToScaled(int scaledWidth, int scaledHeight, double doubleValue, double doubleValue2, double doubleValue3, String string) {
      return LEGACY_CURSOR.moveToScaled(scaledWidth, scaledHeight, doubleValue, doubleValue2, doubleValue3, string);
   }

   private static class_310 getClient() {
      return class_310.method_1551();
   }

   public static double getScaledCursorX(int intValue) {
      class_310 client = getClient();
      if (client != null && client.method_22683() != null && intValue > 0) {
         long handle = client.method_22683().method_4490();
         double[] doubleArray = new double[1];
         double[] doubleArray2 = new double[1];
         GLFW.glfwGetCursorPos(handle, doubleArray, doubleArray2);
         return doubleArray[0] * ((double)intValue / Math.max(1, client.method_22683().method_4480()));
      } else {
         return 0.0;
      }
   }

   public static double getScaledCursorY(int intValue) {
      class_310 client = getClient();
      if (client != null && client.method_22683() != null && intValue > 0) {
         long handle = client.method_22683().method_4490();
         double[] doubleArray = new double[1];
         double[] doubleArray2 = new double[1];
         GLFW.glfwGetCursorPos(handle, doubleArray, doubleArray2);
         return doubleArray2[0] * ((double)intValue / Math.max(1, client.method_22683().method_4507()));
      } else {
         return 0.0;
      }
   }

   private SystemInputSimulator() {
   }
}
