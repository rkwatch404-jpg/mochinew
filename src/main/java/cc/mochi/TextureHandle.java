package cc.mochi262;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_12137;

public record TextureHandle(GpuTextureView view, class_12137 sampler, int width, int height, boolean premultiplied, boolean flipY) {
   public int getHeight() {
      return this.height;
   }

   public class_12137 getSampler() {
      return this.sampler;
   }

   public boolean getFlipY() {
      return this.flipY;
   }

   public static TextureHandle computeTextureHandle(int intValue, int intValue2, int intValue3) {
      return MapAccess.computeTextureHandle(intValue, intValue2, intValue3);
   }

   public boolean getPremultiplied() {
      return this.premultiplied;
   }

   public GpuTextureView getView() {
      return this.view;
   }

   public int getWidth() {
      return this.width;
   }
}
