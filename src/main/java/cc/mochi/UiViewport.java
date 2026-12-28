package cc.mochi;

import net.minecraft.class_310;

public final class UiViewport {
   public static double toViewportY(double doubleValue) {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient != null && minecraftClient.method_22683() != null) {
         int scaledHeight = minecraftClient.method_22683().method_4502();
         return scaledHeight <= 0 ? doubleValue : doubleValue * getHeight() / scaledHeight;
      } else {
         return doubleValue;
      }
   }

   public static int getHeight() {
      class_310 minecraftClient = class_310.method_1551();
      return minecraftClient != null && minecraftClient.method_22683() != null ? Math.round(minecraftClient.method_22683().method_4506() / getScale()) : 1080;
   }

   public static float getScale() {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient != null && minecraftClient.method_22683() != null) {
         int framebufferWidth = minecraftClient.method_22683().method_4489();
         int framebufferHeight = minecraftClient.method_22683().method_4506();
         return framebufferWidth > 0 && framebufferHeight > 0 ? Math.min(framebufferWidth / 1920.0F, framebufferHeight / 1080.0F) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   public static int getWidth() {
      class_310 minecraftClient = class_310.method_1551();
      return minecraftClient != null && minecraftClient.method_22683() != null ? Math.round(minecraftClient.method_22683().method_4489() / getScale()) : 1920;
   }

   public static int max() {
      return Math.max(1, Math.round(getScale()));
   }

   private UiViewport() {
   }

   public static double toViewportX(double doubleValue) {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient != null && minecraftClient.method_22683() != null) {
         int scaledWidth = minecraftClient.method_22683().method_4486();
         return scaledWidth <= 0 ? doubleValue : doubleValue * getWidth() / scaledWidth;
      } else {
         return doubleValue;
      }
   }
}
