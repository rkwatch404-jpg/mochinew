package cc.mochi;

import net.minecraft.GlTexture;
import net.minecraft.GlTextureView;

final class BorrowedGlTextureView extends GlTextureView {
   public BorrowedGlTextureView(GlTexture glTexture) {
      super(glTexture, 0, 1);
   }

   public GlTexture texture() {
      return super.texture();
   }
}
