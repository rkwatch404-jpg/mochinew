package cc.mochi262.event.impl.render;

import cc.mochi262.event.types.Event;
import net.minecraft.class_243;
import net.minecraft.class_4587;

public class Render3DEvent implements Event {
   private final class_243 cameraPos;
   private final float tickDelta;
   private final class_4587 matrixStack;

   public Render3DEvent(class_4587 matrixStack2, class_243 cameraPos2, float tickDelta2) {
      this.matrixStack = matrixStack2;
      this.cameraPos = cameraPos2;
      this.tickDelta = tickDelta2;
   }

   public class_4587 getMatrixStack() {
      return this.matrixStack;
   }

   public float getTickDelta() {
      return this.tickDelta;
   }

   public class_243 getCameraPos() {
      return this.cameraPos;
   }
}
