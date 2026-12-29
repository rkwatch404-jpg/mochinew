package cc.mochi262;

import cc.mochi262.event.impl.render.Render2DEvent;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class HudItemRenderer {
   private HudItemRenderer() {
   }

   public static void updateStateForRender2DEvent(Render2DEvent render2DEvent, class_1799 itemStack, float floatValue, float floatValue2, float floatValue3) {
      if (render2DEvent != null && itemStack != null && !itemStack.method_7960()) {
         ThreadLocalRandom.current().nextInt(15);
         if (!(floatValue3 <= 0.0F)) {
            class_332 context = render2DEvent.getContext();
            if (context == null) {
               return;
            }

            float floatValue4 = floatValue3 / 16.0F;
            Matrix3x2fStack matrices = context.method_51448();
            matrices.pushMatrix();
            matrices.scale(floatValue4, floatValue4);
            context.method_51427(itemStack, Math.round(floatValue / floatValue4), Math.round(floatValue2 / floatValue4));
            matrices.popMatrix();
            return;
         }
      }
   }
}
