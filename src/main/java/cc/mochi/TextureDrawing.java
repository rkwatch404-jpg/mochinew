package cc.mochi262;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_9801;
import org.joml.Matrix4f;

public final class TextureDrawing {
   public static void updateStateForDrawContext(
      class_332 drawContext,
      class_2960 identifier,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      boolean booleanValue
   ) {
      drawContext.method_51448();
      class_4587 matrixStack = new class_4587();
      matrixStack.method_22903();
      matrixStack.method_46416(floatValue, floatValue2, 0.0F);
      if (floatValue5 != 0.0F) {
         matrixStack.method_22907(class_7833.field_40718.rotationDegrees(floatValue5));
      }

      RenderSystemAccess.updateState2();
      if (booleanValue) {
         updateState3();
      }

      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      float floatValue6 = floatValue3 * 0.5F;
      float floatValue7 = floatValue4 * 0.5F;
      int intValue2 = intValue >> 24 & 0xFF;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      int intValue5 = intValue & 0xFF;
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
      bufferBuilder.method_22918(positionMatrix, -floatValue6, floatValue7, 0.0F)
         .method_22913(0.0F, 1.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, floatValue6, floatValue7, 0.0F)
         .method_22913(1.0F, 1.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, floatValue6, -floatValue7, 0.0F)
         .method_22913(1.0F, 0.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, -floatValue6, -floatValue7, 0.0F)
         .method_22913(0.0F, 0.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      if (booleanValue) {
         updateState4();
      }

      matrixStack.method_22909();
   }

   public static void updateStateForDrawContext2(
      class_332 drawContext, class_2960 identifier, float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue
   ) {
      updateStateForDrawContext4(drawContext, identifier, floatValue, floatValue2, floatValue3, floatValue4, floatValue5, intValue, false);
   }

   public static void updateState() {
      GlStateManager._depthFunc(514);
      GlStateManager._depthMask(false);
      GlStateManager._colorMask(true, true, true, true);
   }

   private TextureDrawing() {
   }

   public static void updateState2() {
      GlStateManager._enableDepthTest();
      GlStateManager._depthFunc(519);
      GlStateManager._depthMask(false);
      GlStateManager._colorMask(false, false, false, false);
   }

   public static void updateState3() {
   }

   public static void updateStateForMatrixStack(
      class_4587 matrixStack, class_2960 identifier, float floatValue, float floatValue2, int intValue, boolean booleanValue
   ) {
      RenderSystemAccess.updateState2();
      if (booleanValue) {
         updateState3();
      }

      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      float floatValue3 = floatValue * 0.5F;
      float floatValue4 = floatValue2 * 0.5F;
      int intValue2 = intValue >> 24 & 0xFF;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      int intValue5 = intValue & 0xFF;
      class_287 bufferBuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
      bufferBuilder.method_22918(positionMatrix, -floatValue3, floatValue4, 0.0F)
         .method_22913(0.0F, 1.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, floatValue3, floatValue4, 0.0F)
         .method_22913(1.0F, 1.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, floatValue3, -floatValue4, 0.0F)
         .method_22913(1.0F, 0.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      bufferBuilder.method_22918(positionMatrix, -floatValue3, -floatValue4, 0.0F)
         .method_22913(0.0F, 0.0F)
         .method_1336(intValue3, intValue4, intValue5, intValue2);
      class_9801 builtBuffer = bufferBuilder.method_60800();
      if (builtBuffer != null) {
         builtBuffer.close();
      }

      if (booleanValue) {
         updateState4();
      }
   }

   public static void updateState4() {
   }

   public static void updateStateForDrawContext3(
      class_332 drawContext, class_2960 identifier, float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue
   ) {
      updateStateForDrawContext(drawContext, identifier, floatValue, floatValue2, floatValue3, floatValue4, 0.0F, intValue, false);
   }

   public static void updateStateForDrawContext4(
      class_332 drawContext,
      class_2960 identifier,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      boolean booleanValue
   ) {
      drawContext.method_51448();
      class_4587 matrixStack = new class_4587();
      matrixStack.method_22903();
      matrixStack.method_46416(floatValue, floatValue2, 0.0F);
      if (floatValue5 != 0.0F) {
         matrixStack.method_22907(class_7833.field_40718.rotationDegrees(floatValue5));
      }

      updateStateForMatrixStack(matrixStack, identifier, floatValue3, floatValue4, intValue, booleanValue);
      matrixStack.method_22909();
   }

   public static void updateStateForMatrixStack2(class_4587 matrixStack, class_2960 identifier, float floatValue, float floatValue2, int intValue) {
      updateStateForMatrixStack(matrixStack, identifier, floatValue, floatValue2, intValue, false);
   }

   public static void updateState5() {
      GlStateManager._depthFunc(515);
      GlStateManager._depthMask(true);
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._disableDepthTest();
   }
}
