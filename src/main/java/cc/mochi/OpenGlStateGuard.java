package cc.mochi262;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public final class OpenGlStateGuard implements AutoCloseable {
   private final int depthFunction;
   private final boolean depthWriteEnabled;
   private final int blendEquationAlpha;
   private final boolean depthTestEnabled;
   private final int[] viewport = new int[4];
   private final boolean blendEnabled;
   private final int activeTextureUnit;
   private final int arrayBuffer;
   private final int program;
   private final boolean scissorTestEnabled;
   private final float[] clearColor;
   private final int blendSourceAlpha;
   private final boolean cullFaceEnabled;
   private final int vertexArray;
   private final int readFramebuffer;
   private final boolean[] colorWriteMask;
   private final boolean stencilTestEnabled;
   private final int[] textureBindings;
   private final int blendEquationRgb;
   private final int drawFramebuffer;
   private final float clearDepth;
   private final int[] scissorBox = new int[4];
   private final int blendSourceRgb;
   private final int blendDestinationAlpha;
   private final int renderbuffer;
   private final int blendDestinationRgb;
   private final int[] textureUnits;

   private static void setCapabilityEnabled(int intValue, boolean booleanValue) {
      if (booleanValue) {
         GL11.glEnable(intValue);
      } else {
         GL11.glDisable(intValue);
      }
   }

   private OpenGlStateGuard(int[] intArray) {
      this.colorWriteMask = new boolean[4];
      this.clearColor = new float[4];
      this.drawFramebuffer = GL11.glGetInteger(36006);
      this.readFramebuffer = GL11.glGetInteger(36010);
      this.renderbuffer = GL11.glGetInteger(36007);
      GL11.glGetIntegerv(2978, this.viewport);
      GL11.glGetIntegerv(3088, this.scissorBox);
      this.program = GL11.glGetInteger(35725);
      this.vertexArray = GL11.glGetInteger(34229);
      this.arrayBuffer = GL11.glGetInteger(34964);
      this.activeTextureUnit = GL11.glGetInteger(34016);
      this.textureUnits = (int[])intArray.clone();
      this.textureBindings = new int[intArray.length];

      for (int intValue = 0; intValue < intArray.length; intValue++) {
         GL13.glActiveTexture(33984 + intArray[intValue]);
         this.textureBindings[intValue] = GL11.glGetInteger(32873);
      }

      GL13.glActiveTexture(this.activeTextureUnit);
      this.blendEnabled = GL11.glIsEnabled(3042);
      this.depthTestEnabled = GL11.glIsEnabled(2929);
      this.cullFaceEnabled = GL11.glIsEnabled(2884);
      this.scissorTestEnabled = GL11.glIsEnabled(3089);
      this.stencilTestEnabled = GL11.glIsEnabled(2960);
      this.depthWriteEnabled = GL11.glGetBoolean(2930);
      this.depthFunction = GL11.glGetInteger(2932);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(16);
      GL11.glGetBooleanv(3107, byteBuffer);

      for (int intValue2 = 0; intValue2 < this.colorWriteMask.length; intValue2++) {
         this.colorWriteMask[intValue2] = byteBuffer.get(intValue2) != 0;
      }

      this.blendSourceRgb = GL11.glGetInteger(32969);
      this.blendDestinationRgb = GL11.glGetInteger(32968);
      this.blendSourceAlpha = GL11.glGetInteger(32971);
      this.blendDestinationAlpha = GL11.glGetInteger(32970);
      this.blendEquationRgb = GL11.glGetInteger(32777);
      this.blendEquationAlpha = GL11.glGetInteger(34877);
      FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(16);
      GL11.glGetFloatv(3106, floatBuffer);

      for (int intValue3 = 0; intValue3 < this.clearColor.length; intValue3++) {
         this.clearColor[intValue3] = floatBuffer.get(intValue3);
      }

      this.clearDepth = GL11.glGetFloat(2931);
   }

   public static OpenGlStateGuard capture(int... intArray) {
      return new OpenGlStateGuard(intArray);
   }

   @Override
   public void close() {
      GL30.glBindFramebuffer(36009, this.drawFramebuffer);
      GL30.glBindFramebuffer(36008, this.readFramebuffer);
      GL30.glBindRenderbuffer(36161, this.renderbuffer);
      GL11.glViewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
      GL11.glScissor(this.scissorBox[0], this.scissorBox[1], this.scissorBox[2], this.scissorBox[3]);
      GL20.glUseProgram(this.program);
      GL30.glBindVertexArray(this.vertexArray);
      GL15.glBindBuffer(34962, this.arrayBuffer);

      for (int intValue = 0; intValue < this.textureUnits.length; intValue++) {
         GL13.glActiveTexture(33984 + this.textureUnits[intValue]);
         GL11.glBindTexture(3553, this.textureBindings[intValue]);
      }

      GL13.glActiveTexture(this.activeTextureUnit);
      GL14.glBlendFuncSeparate(this.blendSourceRgb, this.blendDestinationRgb, this.blendSourceAlpha, this.blendDestinationAlpha);
      GL20.glBlendEquationSeparate(this.blendEquationRgb, this.blendEquationAlpha);
      GL11.glDepthMask(this.depthWriteEnabled);
      GL11.glDepthFunc(this.depthFunction);
      GL11.glColorMask(this.colorWriteMask[0], this.colorWriteMask[1], this.colorWriteMask[2], this.colorWriteMask[3]);
      GL11.glClearColor(this.clearColor[0], this.clearColor[1], this.clearColor[2], this.clearColor[3]);
      GL11.glClearDepth(this.clearDepth);
      setCapabilityEnabled(3042, this.blendEnabled);
      setCapabilityEnabled(2929, this.depthTestEnabled);
      setCapabilityEnabled(2884, this.cullFaceEnabled);
      setCapabilityEnabled(3089, this.scissorTestEnabled);
      setCapabilityEnabled(2960, this.stencilTestEnabled);
   }
}
