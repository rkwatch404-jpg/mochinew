package cc.mochi262;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.awt.Color;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import org.joml.Matrix4f;

public class GuiGeometry {
   public static void updateStateForBufferBuilder(
      class_287 bufferBuilder, Matrix4f matrix4f, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, Color color2
   ) {
      updateStateForBufferBuilder3(bufferBuilder, matrix4f, floatValue, floatValue2, floatValue3, floatValue4, color, color, color2, color2);
   }

   public static void updateStateForBufferBuilder2(
      class_287 bufferBuilder, Matrix4f matrix4f, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color
   ) {
      updateStateForBufferBuilder3(bufferBuilder, matrix4f, floatValue, floatValue2, floatValue3, floatValue4, color, color, color, color);
   }

   public static void updateStateForMatrixStack(class_4587 matrixStack, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color) {
      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      updateState();
      RenderSystemAccess.updateState();
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue4, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue4, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue2, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue2, 0.0F).method_39415(color.getRGB());
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      updateState2();
   }

   public static void updateState() {
      GlStateManager._enableBlend();
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
   }

   public static void updateStateForBufferBuilder3(
      class_287 bufferBuilder,
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      Color color,
      Color color2,
      Color color3,
      Color color4
   ) {
      bufferBuilder.method_22918(matrix4f, floatValue3, floatValue2, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(matrix4f, floatValue, floatValue2, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(matrix4f, floatValue, floatValue4, 0.0F).method_39415(color4.getRGB());
      bufferBuilder.method_22918(matrix4f, floatValue3, floatValue4, 0.0F).method_39415(color3.getRGB());
   }

   public static void updateStateForBufferBuilder4(
      class_287 bufferBuilder, Matrix4f matrix4f, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, Color color2
   ) {
      updateStateForBufferBuilder3(bufferBuilder, matrix4f, floatValue, floatValue2, floatValue3, floatValue4, color, color2, color2, color);
   }

   public static void updateStateForMatrixStack2(
      class_4587 matrixStack, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, Color color2
   ) {
      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      updateState();
      RenderSystemAccess.updateState();
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue4, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue4, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue2, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue2, 0.0F).method_39415(color.getRGB());
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      bufferBuilder = class_289.method_1348().method_60827(class_5596.field_29345, class_290.field_1576);
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue4, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue4, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue2, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue2, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue4, 0.0F).method_39415(color2.getRGB());
      builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      updateState2();
   }

   public static void updateState2() {
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
      GlStateManager._disableBlend();
   }

   public static void updateStateForMatrixStack3(
      class_4587 matrixStack, float floatValue, float floatValue2, float floatValue3, float floatValue4, Color color, Color color2
   ) {
      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      updateState();
      RenderSystemAccess.updateState();
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1576);
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue2, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue, floatValue4, 0.0F).method_39415(color.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue4, 0.0F).method_39415(color2.getRGB());
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue2, 0.0F).method_39415(color2.getRGB());
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      updateState2();
   }
}
