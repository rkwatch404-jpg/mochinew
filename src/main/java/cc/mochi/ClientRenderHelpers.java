package cc.mochi;

import com.mojang.blaze3d.opengl.GlStateManager;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.imageio.ImageIO;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.world.phys.Vec3;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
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
   private static final Minecraft minecraftClient = Minecraft.getInstance();
   private static final Random random = new Random();

   @Contract(value = "_ -> new", pure = true)
   public static Vec3 computeVec3dForVec3d(Vec3 vec3d) {
      if (vec3d == null) {
         throw new NullPointerException("pos is marked non-null but is null");
      }

      Camera camera = minecraftClient.getEntityRenderDispatcher().camera;
      int framebufferHeight = minecraftClient.getWindow().getHeight();
      intArray[2] = minecraftClient.getWindow().getWidth();
      intArray[3] = framebufferHeight;
      double doubleValue = vec3d.x - camera.position().x;
      double doubleValue2 = vec3d.y - camera.position().y;
      double doubleValue3 = vec3d.z - camera.position().z;
      vector4f.set((float)doubleValue, (float)doubleValue2, (float)doubleValue3, 1.0F).mul(matrix4f4);
      matrix4f2.mul(matrix4f3, matrix4f).project(vector4f.x(), vector4f.y(), vector4f.z(), intArray, vector3f);
      return new Vec3(vector3f.x / UiViewport.getScale(), (framebufferHeight - vector3f.y) / UiViewport.getScale(), vector3f.z);
   }

   @Contract(value = "_, _ -> new", pure = true)
   public static Vec3 computeVec3dForMatrixStack(PoseStack matrixStack, Vec3 vec3d) {
      if (matrixStack == null) {
         throw new NullPointerException("stack is marked non-null but is null");
      }

      if (vec3d == null) {
         throw new NullPointerException("in is marked non-null but is null");
      }

      Matrix4f positionMatrix = matrixStack.last().mulPose();
      Vector4f vector4f2 = new Vector4f((float)vec3d.x, (float)vec3d.y, (float)vec3d.z, 1.0F);
      vector4f2.mul(positionMatrix);
      return new Vec3(vector4f2.x(), vector4f2.y(), vector4f2.z());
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
   public static Identifier computeIdentifier() {
      return Identifier.lambda$read$0("renderer", "temp/" + collect());
   }

   public static int floor(int intValue, int intValue2, double doubleValue) {
      return (int)Math.floor(intValue + (intValue2 - intValue) * Mth.lambda$static$0(doubleValue, 0.0, 1.0));
   }

   @Contract(value = "_,_,_ -> new", pure = true)
   public static Vec3 computeVec3d(double doubleValue, double doubleValue2, double doubleValue3) {
      Camera camera = minecraftClient.getEntityRenderDispatcher().camera;
      int height = UiViewport.getHeight();
      int width = UiViewport.getWidth();
      intArray[2] = minecraftClient.getWindow().getWidth();
      intArray[3] = minecraftClient.getWindow().getHeight();
      matrix4f2.mul(matrix4f3, matrix4f)
         .mul(matrix4f4, matrix4f)
         .unproject((float)doubleValue / width * intArray[2], (float)(height - doubleValue2) / height * intArray[3], (float)doubleValue3, intArray, vector3f);
      return new Vec3(vector3f.x, vector3f.y, vector3f.z).reverse(camera.position());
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

   public static PoseStack computeMatrixStack() {
      if (!cachedMatrixStack.isEmpty()) {
         throw new IllegalStateException("Supposed \"empty\" stack is not actually empty; someone does not clean up after themselves.");
      }

      cachedMatrixStack.setIdentity();
      return cachedMatrixStack;
   }

   public static boolean testVec3d(Vec3 vec3d) {
      return vec3d != null && vec3d.z > -1.0 && vec3d.z < 1.0;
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
      return doubleValue + (doubleValue2 - doubleValue) * Mth.lambda$static$0(doubleValue3, 0.0, 1.0);
   }

   private static void registerTexture(Identifier identifier, DynamicTexture nativeImageBackedTexture) {
      Minecraft.getInstance().getTextureManager().lambda$reload$1(identifier, nativeImageBackedTexture);
   }

   public static void updateStateForIdentifier(Identifier identifier, BufferedImage bufferedImage) {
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
         DynamicTexture nativeImageBackedTexture = new DynamicTexture(() -> getStringConstant(), NativeImage.resizeSubRectTo(byteBuffer));
         Minecraft.getInstance().execute(() -> registerTexture(identifier, nativeImageBackedTexture));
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
   public static Vec3 computeVec3d2() {
      Camera camera = minecraftClient.gameRenderer.getMainCamera();
      float floatValue = (float)Math.toRadians(-camera.yRot());
      float floatValue2 = (float)Math.toRadians(-camera.xRot());
      float floatValue3 = Mth.outFromOrigin(floatValue - (float) Math.PI);
      float floatValue4 = Mth.lambda$static$0(floatValue - (float) Math.PI);
      float floatValue5 = -Mth.outFromOrigin(floatValue2);
      float floatValue6 = Mth.lambda$static$0(floatValue2);
      return new Vec3(floatValue4 * floatValue5, floatValue6, floatValue3 * floatValue5).reverse(camera.position());
   }
}
