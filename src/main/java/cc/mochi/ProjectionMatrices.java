package cc.mochi262;

import net.minecraft.class_243;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class ProjectionMatrices {
   public static Matrix4f matrix4f2 = new Matrix4f();
   public static Matrix4f matrix4f = new Matrix4f();
   private static final Vector4f vector4f = new Vector4f();

   public static String computeString() {
      return "proj=" + matrix4f2.toString() + " model=" + matrix4f.toString();
   }

   public static class_243 computeVec3dForVec3d(class_243 vec3d) {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient != null && minecraftClient.method_1561() != null && minecraftClient.method_1561().field_4686 != null) {
         int framebufferHeight = minecraftClient.method_22683().method_4506();
         int framebufferWidth = minecraftClient.method_22683().method_4489();
         vector4f.set((float)vec3d.field_1352, (float)vec3d.field_1351, (float)vec3d.field_1350, 1.0F);
         matrix4f.transform(vector4f);
         matrix4f2.transform(vector4f);
         float floatValue = vector4f.w();
         if (Math.abs(floatValue) > 1.0E-5) {
            vector4f.x /= floatValue;
            vector4f.y /= floatValue;
            vector4f.z /= floatValue;
         }

         float floatValue2 = framebufferWidth * (vector4f.x() * 0.5F + 0.5F);
         float floatValue3 = framebufferHeight * (vector4f.y() * 0.5F + 0.5F);
         float floatValue4 = vector4f.z() * 0.5F + 0.5F;
         return new class_243(floatValue2 / UiViewport.getScale(), (framebufferHeight - floatValue3) / UiViewport.getScale(), floatValue4);
      } else {
         return null;
      }
   }
}
