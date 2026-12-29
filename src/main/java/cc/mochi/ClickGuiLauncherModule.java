package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;

public final class ClickGuiLauncherModule extends ClickGuiModule {
   @Override
   public void onEnable() {
      if (MinecraftClientAccess18.getCurrentScreen(mc) == null) {
         ThreadLocalRandom.current().nextInt(5);
         mc.lambda$new$2(new ClickGuiOverlayScreen());
      }

      this.setEnabled(false);
   }
}
