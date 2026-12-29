package cc.mochi262;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class DrawContextBackendProvider implements RenderBackendProvider {
   @Override
   public UiRenderBackend openUnscaled(class_332 drawContext, int intValue, int intValue2) {
      return new DrawContextRenderBackend(drawContext, 1.0F, 1.0F);
   }

   @Override
   public void drawTexture(
      class_332 drawContext,
      int intValue,
      int intValue2,
      class_2960 identifier,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6
   ) {
      int intValue7 = Math.max(1, class_310.method_1551().method_22683().method_4486());
      int intValue8 = Math.max(1, class_310.method_1551().method_22683().method_4502());
      Matrix3x2fStack matrices = drawContext.method_51448();
      matrices.pushMatrix();
      matrices.scale((float)intValue7 / Math.max(1, intValue), (float)intValue8 / Math.max(1, intValue2));
      drawContext.method_25302(
         class_10799.field_56883,
         identifier,
         Math.round(floatValue),
         Math.round(floatValue2),
         floatValue5,
         floatValue6,
         Math.round(floatValue3),
         Math.round(floatValue4),
         intValue3,
         intValue4,
         intValue5,
         intValue6
      );
      matrices.popMatrix();
   }

   @Override
   public boolean isFallback() {
      return true;
   }

   @Override
   public void initialize() {
   }

   @Override
   public void resetResources() {
   }

   @Override
   public UiRenderBackend openScaled(class_332 drawContext, int intValue, int intValue2) {
      int intValue3 = Math.max(1, class_310.method_1551().method_22683().method_4486());
      int intValue4 = Math.max(1, class_310.method_1551().method_22683().method_4502());
      return new DrawContextRenderBackend(drawContext, (float)intValue3 / Math.max(1, intValue), (float)intValue4 / Math.max(1, intValue2));
   }
}
