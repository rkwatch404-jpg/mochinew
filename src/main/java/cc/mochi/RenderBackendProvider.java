package cc.mochi262;

import net.minecraft.class_2960;
import net.minecraft.class_332;

public interface RenderBackendProvider {
   void resetResources();

   boolean isFallback();

   void drawTexture(
      class_332 var1,
      int var2,
      int var3,
      class_2960 var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13,
      int var14
   );

   default void reloadResources() {
   }

   void initialize();

   UiRenderBackend openUnscaled(class_332 var1, int var2, int var3);

   UiRenderBackend openScaled(class_332 var1, int var2, int var3);
}
