package cc.mochi262;

import net.minecraft.client.Minecraft;

public final class UiViewport {
   public static double toViewportY(double doubleValue) {
      Minecraft minecraftClient = Minecraft.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         int scaledHeight = minecraftClient.getWindow().getGuiScaledHeight();
         return scaledHeight <= 0 ? doubleValue : doubleValue * getHeight() / scaledHeight;
      } else {
         return doubleValue;
      }
   }

   public static int getHeight() {
      Minecraft minecraftClient = Minecraft.getInstance();
      return minecraftClient != null && minecraftClient.getWindow() != null ? Math.round(minecraftClient.getWindow().getHeight() / getScale()) : 1080;
   }

   public static float getScale() {
      Minecraft minecraftClient = Minecraft.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         int framebufferWidth = minecraftClient.getWindow().getWidth();
         int framebufferHeight = minecraftClient.getWindow().getHeight();
         return framebufferWidth > 0 && framebufferHeight > 0 ? Math.min(framebufferWidth / 1920.0F, framebufferHeight / 1080.0F) : 1.0F;
      } else {
         return 1.0F;
      }
   }

   public static int getWidth() {
      Minecraft minecraftClient = Minecraft.getInstance();
      return minecraftClient != null && minecraftClient.getWindow() != null ? Math.round(minecraftClient.getWindow().getWidth() / getScale()) : 1920;
   }

   public static int max() {
      return Math.max(1, Math.round(getScale()));
   }

   private UiViewport() {
   }

   public static double toViewportX(double doubleValue) {
      Minecraft minecraftClient = Minecraft.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         int scaledWidth = minecraftClient.getWindow().getGuiScaledWidth();
         return scaledWidth <= 0 ? doubleValue : doubleValue * getWidth() / scaledWidth;
      } else {
         return doubleValue;
      }
   }
}
