package cc.mochi;

import net.minecraft.class_10868;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

final class MainFramebufferBridge {
   private static int framebufferId;
   private static int colorTextureId;
   private static int width;
   private static int height;

   static void delete() {
      if (framebufferId != 0 && GL30.glIsFramebuffer(framebufferId)) {
         GL30.glDeleteFramebuffers(framebufferId);
      }

      framebufferId = 0;
      colorTextureId = 0;
      width = 0;
      height = 0;
   }

   private MainFramebufferBridge() {
   }

   static int getOrCreate() {
      class_310 minecraftClient = class_310.method_1551();
      class_276 framebuffer = minecraftClient == null ? null : minecraftClient.method_1522();
      if (framebuffer != null && framebuffer.method_30277() instanceof class_10868 var2) {
         int colorTextureId2 = var2.method_68427();
         int width2 = var2.getWidth(0);
         int height2 = var2.getHeight(0);
         if (colorTextureId2 == 0 || width2 <= 0 || height2 <= 0 || !GL11.glIsTexture(colorTextureId2)) {
            return 0;
         } else if (framebufferId != 0 && colorTextureId == colorTextureId2 && width == width2 && height == height2 && GL30.glIsFramebuffer(framebufferId)) {
            return framebufferId;
         } else {
            delete();
            int framebufferId2 = GL30.glGenFramebuffers();
            if (framebufferId2 == 0) {
               return 0;
            } else {
               GL30.glBindFramebuffer(36160, framebufferId2);
               GL30.glFramebufferTexture2D(36160, 36064, 3553, colorTextureId2, 0);
               GL11.glDrawBuffer(36064);
               if (GL30.glCheckFramebufferStatus(36160) != 36053) {
                  GL30.glDeleteFramebuffers(framebufferId2);
                  return 0;
               } else {
                  framebufferId = framebufferId2;
                  colorTextureId = colorTextureId2;
                  width = width2;
                  height = height2;
                  return framebufferId;
               }
            }
         }
      } else {
         return 0;
      }
   }
}
