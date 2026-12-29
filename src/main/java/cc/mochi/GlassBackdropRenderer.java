package cc.mochi262;

import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

public final class GlassBackdropRenderer {
   private static boolean booleanState;
   private static int intState;
   private static final GlFramebufferTarget glFramebufferTarget = new GlFramebufferTarget();
   private static boolean booleanState2;
   private static int intState2 = -1;
   private static int intState3;
   private static int intState4 = -1;

   public static boolean isNotBooleanState2() {
      return !booleanState2;
   }

   private GlassBackdropRenderer() {
   }

   public static boolean checkCondition(float floatValue) {
      RenderSystem.assertOnRenderThread();
      if (!checkCondition3()) {
         return false;
      }

      Minecraft minecraftClient = Minecraft.getInstance();
      RenderTarget framebuffer = minecraftClient == null ? null : minecraftClient.getMainRenderTarget();
      if (framebuffer != null && framebuffer.getColorTexture() instanceof GlTexture var3) {
         int glId = var3.glId();
         int textureWidth = framebuffer.width;
         int textureHeight = framebuffer.height;
         if (glId != 0 && textureWidth > 0 && textureHeight > 0 && GL11.glIsTexture(glId)) {
            OpenGlStateSnapshot openGlStateSnapshot = OpenGlStateSnapshot.capture();

            try {
               if (checkCondition2(Math.max(1, textureWidth / 2), Math.max(1, textureHeight / 2))) {
                  GL11.glDisable(3042);
                  GL11.glDisable(2929);
                  GL11.glDepthMask(false);
                  GL11.glDisable(2884);
                  GL11.glDisable(3089);
                  GL11.glDisable(2960);
                  GL11.glColorMask(true, true, true, true);
                  GL30.glBindFramebuffer(36160, intState3);
                  GL11.glViewport(0, 0, intState2, intState4);
                  GL13.glActiveTexture(33984);
                  GL11.glBindTexture(3553, glId);
                  GL33.glBindSampler(0, 0);
                  ShaderProgramCache.bind("glass_backdrop");
                  ShaderProgramCache.uniform1i("glass_backdrop", "u_input", 0);
                  ShaderProgramCache.uniform2f("glass_backdrop", "u_texel", 1.0F / textureWidth, 1.0F / textureHeight);
                  ShaderProgramCache.uniform1f("glass_backdrop", "u_radius", Math.max(1.0F, floatValue));
                  ShaderProgramCache.uniform1i("glass_backdrop", "u_samplePairs", 32);
                  glFramebufferTarget.draw();
                  return true;
               }

               updateState2("BackdropBlur: cache framebuffer creation failed");
            } catch (RuntimeException failure) {
               updateState2("BackdropBlur: disabled after an OpenGL failure: " + failure.getMessage());
               return false;
            } finally {
               openGlStateSnapshot.restore();
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int computeInt() {
      return intState != 0 && GL11.glIsTexture(intState) ? intState : 0;
   }

   private static boolean checkCondition2(int intState22, int intState42) {
      if (intState3 != 0 && intState2 == intState22 && intState4 == intState42 && GL30.glIsFramebuffer(intState3) && GL11.glIsTexture(intState)) {
         return true;
      }

      updateState();
      intState = GL11.glGenTextures();
      intState3 = GL30.glGenFramebuffers();
      if (intState != 0 && intState3 != 0) {
         GL11.glBindTexture(3553, intState);
         GL11.glTexImage2D(3553, 0, 32856, intState22, intState42, 0, 6408, 5121, 0L);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 33084, 0);
         GL11.glTexParameteri(3553, 33085, 0);
         GL30.glBindFramebuffer(36160, intState3);
         GL30.glFramebufferTexture2D(36160, 36064, 3553, intState, 0);
         GL11.glDrawBuffer(36064);
         if (GL30.glCheckFramebufferStatus(36160) != 36053) {
            updateState();
            return false;
         } else {
            intState2 = intState22;
            intState4 = intState42;
            return true;
         }
      } else {
         updateState();
         return false;
      }
   }

   private static void updateState() {
      if (intState3 != 0 && GL30.glIsFramebuffer(intState3)) {
         GL30.glDeleteFramebuffers(intState3);
      }

      if (intState != 0 && GL11.glIsTexture(intState)) {
         GL11.glDeleteTextures(intState);
      }

      intState3 = 0;
      intState = 0;
      intState2 = -1;
      intState4 = -1;
   }

   private static void updateState2(String string) {
      booleanState2 = true;
      if (!booleanState) {
         booleanState = true;
      }
   }

   private static boolean checkCondition3() {
      RenderSystem.assertOnRenderThread();
      if (booleanState2) {
         return false;
      }

      Integer integer = ShaderProgramCache.get("glass_backdrop");
      if (integer == null || integer == 0 || !GL20.glIsProgram(integer)) {
         integer = ShaderProgramCache.loadProgram("glass_backdrop", "shaders/glass/glass.vsh", "shaders/glass/backdrop.fsh");
      }

      if (integer == 0) {
         updateState2("BackdropBlur: shader initialization failed");
         return false;
      }

      if (glFramebufferTarget.isValid()) {
         return true;
      }

      OpenGlStateSnapshot openGlStateSnapshot = OpenGlStateSnapshot.capture();

      try {
         if (!glFramebufferTarget.ensureInitialized()) {
            updateState2("BackdropBlur: full-screen geometry initialization failed");
            return false;
         }
      } finally {
         openGlStateSnapshot.restore();
      }

      return true;
   }

   public static void updateState3() {
      RenderSystem.assertOnRenderThread();
      updateState();
      glFramebufferTarget.destroy();
      ShaderProgramCache.deleteProgram("glass_backdrop");
      booleanState2 = false;
      booleanState = false;
   }
}
