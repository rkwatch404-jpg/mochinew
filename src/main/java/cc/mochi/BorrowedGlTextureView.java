package cc.mochi;

import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.opengl.GlTextureView;

final class BorrowedGlTextureView extends GlTextureView {
   public BorrowedGlTextureView(GlTexture glTexture) {
      super(glTexture, 0, 1);
   }

   public GlTexture texture() {
      return super.texture();
   }
}
