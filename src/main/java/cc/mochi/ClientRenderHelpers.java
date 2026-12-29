package cc.mochi262;

import com.mojang.blaze3d.opengl.GlStateManager;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;

public class ClientRenderHelpers {
   @Internal
   public static final Matrix4f matrix4f2 = new Matrix4f();
   @Internal
   public static final Matrix4f matrix4f3 = new Matrix4f();
   @Internal
   public static final Matrix4f matrix4f4 = new Matrix4f();
   private static final Vector4f vector4f = new Vector4f();
   private static final Vector3f vector3f = new Vector3f();
   private static final Matrix4f matrix4f = new Matrix4f();
   private static final int[] intArray = new int[4];
   private static final CachedMatrixStack cachedMatrixStack = new CachedMatrixStack();
   private static final class_310 minecraftClient = class_310.method_1551();
   private static final Random random = new Random();

   @Contract(value = "_ -> new", pure = true)
   public static class_243 computeVec3dForVec3d(class_243 vec3d) {
      if (vec3d == null) {
         throw new NullPointerException("pos is marked non-null but is null");
      }

      class_4184 camera = minecraftClient.method_1561().field_4686;
      int framebufferHeight = minecraftClient.method_22683().method_4506();
      intArray[2] = minecraftClient.method_22683().method_4489();
      intArray[3] = framebufferHeight;
      double doubleValue = vec3d.field_1352 - camera.method_71156().field_1352;
      double doubleValue2 = vec3d.field_1351 - camera.method_71156().field_1351;
      double doubleValue3 = vec3d.field_1350 - camera.method_71156().field_1350;
      vector4f.set((float)doubleValue, (float)doubleValue2, (float)doubleValue3, 1.0F).mul(matrix4f4);
      matrix4f2.mul(matrix4f3, matrix4f).project(vector4f.x(), vector4f.y(), vector4f.z(), intArray, vector3f);
      return new class_243(vector3f.x / UiViewport.getScale(), (framebufferHeight - vector3f.y) / UiViewport.getScale(), vector3f.z);
   }

   @Contract(value = "_, _ -> new", pure = true)
   public static class_243 computeVec3dForMatrixStack(class_4587 matrixStack, class_243 vec3d) {
      if (matrixStack == null) {
         throw new NullPointerException("stack is marked non-null but is null");
      }

      if (vec3d == null) {
         throw new NullPointerException("in is marked non-null but is null");
      }

      Matrix4f positionMatrix = matrixStack.method_23760().method_23761();
      Vector4f vector4f2 = new Vector4f((float)vec3d.field_1352, (float)vec3d.field_1351, (float)vec3d.field_1350, 1.0F);
      vector4f2.mul(positionMatrix);
      return new class_243(vector4f2.x(), vector4f2.y(), vector4f2.z());
   }

   private static String valueOf(int intValue) {
      return String.valueOf((char)random.nextInt(97, 123));
   }

   @Contract(value = "_, _, _ -> new", pure = true)
   public static Color computeColorForColor(Color color, Color color2, double doubleValue) {
      if (color == null) {
         throw new NullPointerException("a is marked non-null but is null");
      } else if (color2 == null) {
         throw new NullPointerException("b is marked non-null but is null");
      } else {
         return new Color(
            floor(color.getRed(), color2.getRed(), doubleValue),
            floor(color.getGreen(), color2.getGreen(), doubleValue),
            floor(color.getBlue(), color2.getBlue(), doubleValue),
            floor(color.getAlpha(), color2.getAlpha(), doubleValue)
         );
      }
   }

   @Contract(value = "-> new", pure = true)
   public static class_2960 computeIdentifier() {
      return class_2960.method_60655("renderer", "temp/" + collect());
   }

   public static int floor(int intValue, int intValue2, double doubleValue) {
      return (int)Math.floor(intValue + (intValue2 - intValue) * class_3532.method_15350(doubleValue, 0.0, 1.0));
   }

   @Contract(value = "_,_,_ -> new", pure = true)
   public static class_243 computeVec3d(double doubleValue, double doubleValue2, double doubleValue3) {
      class_4184 camera = minecraftClient.method_1561().field_4686;
      int height = UiViewport.getHeight();
      int width = UiViewport.getWidth();
      intArray[2] = minecraftClient.method_22683().method_4489();
      intArray[3] = minecraftClient.method_22683().method_4506();
      matrix4f2.mul(matrix4f3, matrix4f)
         .mul(matrix4f4, matrix4f)
         .unproject((float)doubleValue / width * intArray[2], (float)(height - doubleValue2) / height * intArray[3], (float)doubleValue3, intArray, vector3f);
      return new class_243(vector3f.x, vector3f.y, vector3f.z).method_1019(camera.method_71156());
   }

   public static void updateState() {
      GlStateManager._disableCull();
      GlStateManager._enableBlend();
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
   }

   private static String collect() {
      return IntStream.range(0, 32).mapToObj(intValue -> valueOf(intValue)).collect(Collectors.joining());
   }

   public static int max() {
      return UiViewport.max();
   }

   public static class_4587 computeMatrixStack() {
      if (!cachedMatrixStack.method_67795()) {
         throw new IllegalStateException("Supposed \"empty\" stack is not actually empty; someone does not clean up after themselves.");
      }

      cachedMatrixStack.method_34426();
      return cachedMatrixStack;
   }

   public static boolean testVec3d(class_243 vec3d) {
      return vec3d != null && vec3d.field_1350 > -1.0 && vec3d.field_1350 < 1.0;
   }

   @Contract(value = "_, _, _, _, _ -> new", pure = true)
   public static Color computeColorForColor2(Color color, int intValue, int intValue2, int intValue3, int intValue4) {
      if (color == null) {
         throw new NullPointerException("original is marked non-null but is null");
      } else {
         return new Color(
            intValue == -1 ? color.getRed() : intValue,
            intValue2 == -1 ? color.getGreen() : intValue2,
            intValue3 == -1 ? color.getBlue() : intValue3,
            intValue4 == -1 ? color.getAlpha() : intValue4
         );
      }
   }

   public static double computeDouble(double doubleValue, double doubleValue2, double doubleValue3) {
      return doubleValue + (doubleValue2 - doubleValue) * class_3532.method_15350(doubleValue3, 0.0, 1.0);
   }

   private static void registerTexture(class_2960 identifier, class_1043 nativeImageBackedTexture) {
      class_310.method_1551().method_1531().method_4616(identifier, nativeImageBackedTexture);
   }

   public static void updateStateForIdentifier(class_2960 identifier, BufferedImage bufferedImage) {
      if (identifier == null) {
         throw new NullPointerException("i is marked non-null but is null");
      }

      if (bufferedImage == null) {
         throw new NullPointerException("bi is marked non-null but is null");
      }

      try {
         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
         ImageIO.write(bufferedImage, "png", byteArrayOutputStream);
         byte[] byteArray = byteArrayOutputStream.toByteArray();
         ByteBuffer byteBuffer = BufferUtils.createByteBuffer(byteArray.length).put(byteArray);
         byteBuffer.flip();
         class_1043 nativeImageBackedTexture = new class_1043(() -> getStringConstant(), class_1011.method_4324(byteBuffer));
         class_310.method_1551().execute(() -> registerTexture(identifier, nativeImageBackedTexture));
      } catch (Exception var6) {
      }
   }

   private static String getStringConstant() {
      return "mochi-dynamic";
   }

   public static void updateState2() {
      GlStateManager._disableBlend();
      GlStateManager._enableCull();
      GlStateManager._depthFunc(515);
   }

   @Contract("-> new")
   public static class_243 computeVec3d2() {
      class_4184 camera = minecraftClient.field_1773.method_19418();
      float floatValue = (float)Math.toRadians(-camera.method_19330());
      float floatValue2 = (float)Math.toRadians(-camera.method_19329());
      float floatValue3 = class_3532.method_15362(floatValue - (float) Math.PI);
      float floatValue4 = class_3532.method_15374(floatValue - (float) Math.PI);
      float floatValue5 = -class_3532.method_15362(floatValue2);
      float floatValue6 = class_3532.method_15374(floatValue2);
      return new class_243(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5).method_1019(camera.method_71156());
   }
}
