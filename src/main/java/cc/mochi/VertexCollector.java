package cc.mochi262;

import net.minecraft.class_4588;

final class VertexCollector implements class_4588 {
   private float x2;
   private float y2;
   private float v2;
   MeshBuffer meshBuffer = ItemMeshRenderer.itemMeshContext3.mesh;
   private float z2;
   private boolean booleanState;
   private float u2;

   public class_4588 method_22913(float u, float v) {
      this.u2 = u;
      this.v2 = v;
      return this;
   }

   public class_4588 method_22912(float x, float y, float z) {
      this.updateState();
      this.x2 = x;
      this.y2 = y;
      this.z2 = z;
      this.u2 = this.v2 = 0.0F;
      this.booleanState = true;
      return this;
   }

   public class_4588 method_22921(int u, int v) {
      return this;
   }

   public VertexCollector() {
   }

   public class_4588 method_22914(float x, float y, float z) {
      return this;
   }

   void updateState() {
      if (this.booleanState) {
         this.meshBuffer.updateState4(this.x2, this.y2, this.z2, this.u2, this.v2);
      }

      this.booleanState = false;
   }

   public class_4588 method_1336(int red, int green, int blue, int alpha) {
      return this;
   }

   public class_4588 method_60796(int u, int v) {
      return this;
   }

   public class_4588 method_39415(int argb) {
      return this;
   }

   public class_4588 method_75298(float width) {
      return this;
   }

   void updateState2() {
      this.booleanState = false;
      this.meshBuffer.resetCounter4();
   }
}
