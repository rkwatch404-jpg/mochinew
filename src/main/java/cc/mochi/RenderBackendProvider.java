package cc.mochi;

import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface RenderBackendProvider {
   void resetResources();

   boolean isFallback();

   void drawTexture(
      GuiGraphicsExtractor var1,
      int var2,
      int var3,
      Identifier var4,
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

   UiRenderBackend openUnscaled(GuiGraphicsExtractor var1, int var2, int var3);

   UiRenderBackend openScaled(GuiGraphicsExtractor var1, int var2, int var3);
}
