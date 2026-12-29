package cc.mochi262;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.class_4587;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;

public class CachedMatrixStack extends class_4587 {
   private final ObjectArrayList<MatrixSnapshot> objectArrayList = new ObjectArrayList(8);
   private MatrixSnapshot matrixSnapshot;

   public void method_22903() {
      this.objectArrayList
         .add(this.matrixSnapshot = new MatrixSnapshot(new Matrix4f(this.matrixSnapshot.positionMatrix()), new Matrix3f(this.matrixSnapshot.normalMatrix())));
   }

   public CachedMatrixStack() {
      this.objectArrayList.add(this.matrixSnapshot = new MatrixSnapshot(new Matrix4f(), new Matrix3f()));
   }

   public void method_49278(Quaternionfc quaternion, float originX, float originY, float originZ) {
      this.matrixSnapshot.positionMatrix().rotateAround(quaternion, originX, originY, originZ);
      this.matrixSnapshot.normalMatrix().rotate(quaternion);
   }

   public void method_34426() {
      this.matrixSnapshot.positionMatrix().identity();
      this.matrixSnapshot.normalMatrix().identity();
   }

   public void method_22907(Quaternionfc quaternion) {
      this.matrixSnapshot.positionMatrix().rotate(quaternion);
      this.matrixSnapshot.normalMatrix().rotate(quaternion);
   }

   public void method_22905(float x, float y, float z) {
      this.matrixSnapshot.positionMatrix().scale(x, y, z);
      if (x != y || y != z) {
         float floatValue = 1.0F / x;
         float floatValue2 = 1.0F / y;
         float floatValue3 = 1.0F / z;
         float floatValue4 = (float)(1.0 / Math.cbrt(floatValue * floatValue2 * floatValue3));
         this.matrixSnapshot.normalMatrix().scale(floatValue4 * floatValue, floatValue4 * floatValue2, floatValue4 * floatValue3);
      } else if (x != 0.0F) {
         this.matrixSnapshot.normalMatrix().scale(Math.signum(x));
      }
   }

   public void method_46416(float x, float y, float z) {
      this.matrixSnapshot.positionMatrix().translate(x, y, z);
   }

   public class_4665 method_23760() {
      class_4665 entry = new class_4665();
      entry.method_23761().set(this.matrixSnapshot.positionMatrix());
      entry.method_23762().set(this.matrixSnapshot.normalMatrix());
      return entry;
   }

   public void method_34425(Matrix4fc matrix) {
      this.matrixSnapshot.positionMatrix().mul(matrix);
   }

   public boolean method_67795() {
      return this.objectArrayList.size() == 1;
   }

   public void method_22909() {
      if (this.objectArrayList.size() == 1) {
         throw new IllegalStateException("Trying to pop an empty stack");
      }

      this.objectArrayList.pop();
      this.matrixSnapshot = (MatrixSnapshot)this.objectArrayList.top();
   }
}
