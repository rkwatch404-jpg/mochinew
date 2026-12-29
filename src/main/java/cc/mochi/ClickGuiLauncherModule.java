package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;

public final class ClickGuiLauncherModule extends ClickGuiModule {
   @Override
   public void onEnable() {
      if (MinecraftClientAccess18.getCurrentScreen(mc) == null) {
         ThreadLocalRandom.current().nextInt(5);
         mc.method_1507(new ClickGuiOverlayScreen());
      }

      this.setEnabled(false);
   }
}
