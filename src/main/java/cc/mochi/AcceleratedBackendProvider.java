package cc.mochi;

import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class AcceleratedBackendProvider implements RenderBackendProvider {
   static float fontWeight(FontFace fontFace) {
      return switch (fontFace) {
         case SEMIBOLD -> 0.025F;
         case BOLD -> 0.05F;
         default -> 0.0F;
      };
   }

   @Override
   public void reloadResources() {
      Render2D.resetResources();
      Render2D.initialize();
   }

   @Override
   public void resetResources() {
      Render2D.resetResources();
   }

   @Override
   public boolean isFallback() {
      return false;
   }

   @Override
   public UiRenderBackend openUnscaled(GuiGraphicsExtractor drawContext, int intValue, int intValue2) {
      return openFrame(intValue, intValue2);
   }

   @Override
   public void drawTexture(
      GuiGraphicsExtractor drawContext,
      int intValue,
      int intValue2,
      Identifier identifier,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6
   ) {
      boolean booleanValue = !Render2D.isFrameOpen();
      if (!booleanValue || Render2D.beginFrame(intValue, intValue2)) {
         try {
            Render2D.updateStateForIdentifier(
               identifier, floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, intValue3, intValue4, intValue5, intValue6, 0.0F, -1
            );
         } finally {
            if (booleanValue) {
               Render2D.endFrame();
            }
         }
      }
   }

   static FontResourceFamily fontFamily(FontFace fontFace) {
      return fontFace == FontFace.REGULAR ? FontResourceFamily.INTER : FontResourceFamily.POPPINS;
   }

   @Override
   public UiRenderBackend openScaled(GuiGraphicsExtractor drawContext, int intValue, int intValue2) {
      return openFrame(intValue, intValue2);
   }

   private static UiRenderBackend openFrame(int intValue, int intValue2) {
      return Render2D.beginFrame(intValue, intValue2) ? new OpenGlRenderBackend() : NoOpRenderBackend.INSTANCE;
   }

   @Override
   public void initialize() {
      Render2D.initialize();
   }
}
