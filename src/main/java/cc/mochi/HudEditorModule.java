package cc.mochi262;

public final class HudEditorModule extends Module {
   public void setScreen() {
      mc.method_1507(new HudEditorScreen());
   }

   public HudEditorModule() {
      super("Hud Editor", "Opens the HUD editor to reposition HUD elements", -1, ModuleCategory.CLIENT);
   }

   @Override
   public void onEnable() {
      this.setScreen();
      this.setEnabled(false);
   }
}
