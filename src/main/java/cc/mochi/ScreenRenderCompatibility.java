package cc.mochi262;

import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_898;

public final class ScreenRenderCompatibility {
   private ScreenRenderCompatibility() {
   }

   public static void updateStateForEntityRenderManager(
      class_898 entityRenderManager,
      class_1297 entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      class_4587 matrixStack,
      class_4597 vertexConsumerProvider,
      int intValue
   ) {
      try {
         entityRenderManager.getClass()
            .getMethod("render", class_1297.class, double.class, double.class, double.class, float.class, class_4587.class, class_4597.class, int.class)
            .invoke(entityRenderManager, entity, doubleValue, doubleValue2, doubleValue3, floatValue, matrixStack, vertexConsumerProvider, intValue);
         return;
      } catch (NoSuchMethodException var15) {
      } catch (Throwable var16) {
      }

      try {
         entityRenderManager.getClass()
            .getMethod(
               "render", class_1297.class, double.class, double.class, double.class, float.class, float.class, class_4587.class, class_4597.class, int.class
            )
            .invoke(
               entityRenderManager, entity, doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, matrixStack, vertexConsumerProvider, intValue
            );
      } catch (Throwable var14) {
      }
   }
}
