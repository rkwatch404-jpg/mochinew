package cc.mochi.event.impl.render;

import cc.mochi.event.types.Event;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;

public class Render3DEvent implements Event {
   private final Vec3 cameraPos;
   private final float tickDelta;
   private final PoseStack matrixStack;

   public Render3DEvent(PoseStack matrixStack2, Vec3 cameraPos2, float tickDelta2) {
      this.matrixStack = matrixStack2;
      this.cameraPos = cameraPos2;
      this.tickDelta = tickDelta2;
   }

   public PoseStack getMatrixStack() {
      return this.matrixStack;
   }

   public float getTickDelta() {
      return this.tickDelta;
   }

   public Vec3 getCameraPos() {
      return this.cameraPos;
   }
}
