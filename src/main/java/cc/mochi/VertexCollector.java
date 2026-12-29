package cc.mochi;

import com.mojang.blaze3d.vertex.VertexConsumer;

final class VertexCollector implements VertexConsumer {
   private float x2;
   private float y2;
   private float v2;
   MeshBuffer meshBuffer = ItemMeshRenderer.itemMeshContext3.mesh;
   private float z2;
   private boolean booleanState;
   private float u2;

   public VertexConsumer addVertexWith2DPose(float u, float v) {
      this.u2 = u;
      this.v2 = v;
      return this;
   }

   public VertexConsumer addVertexWith2DPose(float x, float y, float z) {
      this.updateState();
      this.x2 = x;
      this.y2 = y;
      this.z2 = z;
      this.u2 = this.v2 = 0.0F;
      this.booleanState = true;
      return this;
   }

   public VertexConsumer setNormal(int u, int v) {
      return this;
   }

   public VertexCollector() {
   }

   public VertexConsumer setNormal(float x, float y, float z) {
      return this;
   }

   void updateState() {
      if (this.booleanState) {
         this.meshBuffer.updateState4(this.x2, this.y2, this.z2, this.u2, this.v2);
      }

      this.booleanState = false;
   }

   public VertexConsumer addVertexWith2DPose(int red, int green, int blue, int alpha) {
      return this;
   }

   public VertexConsumer addVertexWith2DPose(int u, int v) {
      return this;
   }

   public VertexConsumer addVertexWith2DPose(int argb) {
      return this;
   }

   public VertexConsumer addVertexWith2DPose(float width) {
      return this;
   }

   void updateState2() {
      this.booleanState = false;
      this.meshBuffer.resetCounter4();
   }
}
