package cc.mochi262;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

final class OpenGlStateSnapshot {
   private final int[] viewport = new int[4];
   private final boolean stencilTestEnabled;
   private final boolean[] colorWriteMask = new boolean[4];
   private final int activeUnitTextureBinding;
   private final int readFramebuffer;
   private final int renderbuffer;
   private final int elementArrayBuffer;
   private final boolean depthWriteEnabled;
   private final int blendDestinationAlpha;
   private final int vertexArray;
   private final boolean depthTestEnabled;
   private final int textureUnitZeroSampler;
   private final boolean cullFaceEnabled;
   private final int arrayBuffer;
   private final boolean blendEnabled;
   private final int[] scissorBox = new int[4];
   private final int textureUnitZeroBinding;
   private final int activeTextureUnit;
   private final int blendEquationRgb;
   private final boolean scissorTestEnabled;
   private final int program;
   private final int blendDestinationRgb;
   private final int blendSourceRgb;
   private final int blendSourceAlpha;
   private final int blendEquationAlpha;
   private final int drawFramebuffer = GL11.glGetInteger(36006);

   static OpenGlStateSnapshot capture() {
      return new OpenGlStateSnapshot();
   }

   private OpenGlStateSnapshot() {
      this.readFramebuffer = GL11.glGetInteger(36010);
      this.renderbuffer = GL11.glGetInteger(36007);
      GL11.glGetIntegerv(2978, this.viewport);
      this.program = GL11.glGetInteger(35725);
      this.vertexArray = GL11.glGetInteger(34229);
      this.arrayBuffer = GL11.glGetInteger(34964);
      this.elementArrayBuffer = GL11.glGetInteger(34965);
      this.activeTextureUnit = GL11.glGetInteger(34016);
      this.activeUnitTextureBinding = GL11.glGetInteger(32873);
      if (this.activeTextureUnit != 33984) {
         GL13.glActiveTexture(33984);
      }

      this.textureUnitZeroBinding = GL11.glGetInteger(32873);
      this.textureUnitZeroSampler = GL30.glGetIntegeri(35097, 0);
      if (this.activeTextureUnit != 33984) {
         GL13.glActiveTexture(this.activeTextureUnit);
      }

      this.blendEnabled = GL11.glIsEnabled(3042);
      this.depthTestEnabled = GL11.glIsEnabled(2929);
      this.cullFaceEnabled = GL11.glIsEnabled(2884);
      this.scissorTestEnabled = GL11.glIsEnabled(3089);
      this.stencilTestEnabled = GL11.glIsEnabled(2960);
      this.depthWriteEnabled = GL11.glGetBoolean(2930);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(4);
      GL11.glGetBooleanv(3107, byteBuffer);

      for (int intValue = 0; intValue < this.colorWriteMask.length; intValue++) {
         this.colorWriteMask[intValue] = byteBuffer.get(intValue) != 0;
      }

      GL11.glGetIntegerv(3088, this.scissorBox);
      this.blendSourceRgb = GL11.glGetInteger(32969);
      this.blendDestinationRgb = GL11.glGetInteger(32968);
      this.blendSourceAlpha = GL11.glGetInteger(32971);
      this.blendDestinationAlpha = GL11.glGetInteger(32970);
      this.blendEquationRgb = GL11.glGetInteger(32777);
      this.blendEquationAlpha = GL11.glGetInteger(34877);
   }

   private static void setCapabilityEnabled(int intValue, boolean booleanValue) {
      if (booleanValue) {
         GL11.glEnable(intValue);
      } else {
         GL11.glDisable(intValue);
      }
   }

   int getDrawFramebuffer() {
      return this.drawFramebuffer;
   }

   void restore() {
      GL30.glBindFramebuffer(36009, this.drawFramebuffer);
      GL30.glBindFramebuffer(36008, this.readFramebuffer);
      GL30.glBindRenderbuffer(36161, this.renderbuffer);
      GL11.glViewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
      GL20.glUseProgram(this.program);
      GL30.glBindVertexArray(this.vertexArray);
      GL15.glBindBuffer(34962, this.arrayBuffer);
      GL15.glBindBuffer(34963, this.elementArrayBuffer);
      GL13.glActiveTexture(33984);
      GL11.glBindTexture(3553, this.textureUnitZeroBinding);
      GL33.glBindSampler(0, this.textureUnitZeroSampler);
      GL13.glActiveTexture(this.activeTextureUnit);
      GL11.glBindTexture(3553, this.activeUnitTextureBinding);
      GL14.glBlendFuncSeparate(this.blendSourceRgb, this.blendDestinationRgb, this.blendSourceAlpha, this.blendDestinationAlpha);
      GL20.glBlendEquationSeparate(this.blendEquationRgb, this.blendEquationAlpha);
      GL11.glDepthMask(this.depthWriteEnabled);
      GL11.glColorMask(this.colorWriteMask[0], this.colorWriteMask[1], this.colorWriteMask[2], this.colorWriteMask[3]);
      GL11.glScissor(this.scissorBox[0], this.scissorBox[1], this.scissorBox[2], this.scissorBox[3]);
      setCapabilityEnabled(3042, this.blendEnabled);
      setCapabilityEnabled(2929, this.depthTestEnabled);
      setCapabilityEnabled(2884, this.cullFaceEnabled);
      setCapabilityEnabled(3089, this.scissorTestEnabled);
      setCapabilityEnabled(2960, this.stencilTestEnabled);
   }
}
