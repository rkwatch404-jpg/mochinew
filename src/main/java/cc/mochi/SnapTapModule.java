package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.mixin.KeyBindingAccessor;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_304;
import org.lwjgl.glfw.GLFW;

public class SnapTapModule extends Module {
   private boolean booleanState = false;
   private boolean booleanState2 = false;
   private boolean booleanState3;
   private boolean booleanState4 = false;
   private boolean booleanState5 = false;
   private boolean booleanState6 = false;

   public static void setBooleanState5(SnapTapModule snapTapModule, boolean booleanState52) {
      snapTapModule.booleanState5 = booleanState52;
   }

   public static void setBooleanState(SnapTapModule snapTapModule, boolean booleanState7) {
      snapTapModule.booleanState = booleanState7;
   }

   public static boolean getBooleanState3(SnapTapModule snapTapModule) {
      return snapTapModule.booleanState3;
   }

   public static void setBooleanState4(SnapTapModule snapTapModule, boolean booleanState42) {
      snapTapModule.booleanState4 = booleanState42;
   }

   private boolean testKeyBinding(class_304 keyBinding) {
      int code = ((KeyBindingAccessor)keyBinding).getBoundKey().method_1444();
      int intValue = GLFW.glfwGetKey(mc.method_22683().method_4490(), code);
      return intValue == 1;
   }

   public static void setBooleanState3(SnapTapModule snapTapModule, boolean booleanState32) {
      snapTapModule.booleanState3 = booleanState32;
   }

   @Override
   public void onDisable() {
      if (GameOptionsAccess.getOptions(mc) != null) {
         ThreadLocalRandom.current().nextInt(9);
         GameOptionsAccess.getOptions(mc).field_1913.method_23481(this.testKeyBinding(GameOptionsAccess.getLeftKey(mc.field_1690)));
         GameOptionsAccess.getRightKey(mc.field_1690).method_23481(this.testKeyBinding(GameOptionsAccess.getRightKey(GameOptionsAccess.getOptions(mc))));
         mc.field_1690.field_1894.method_23481(this.testKeyBinding(mc.field_1690.field_1894));
         GameOptionsAccess.getBackKey(mc.field_1690).method_23481(this.testKeyBinding(GameOptionsAccess.getBackKey(GameOptionsAccess.getOptions(mc))));
         setBooleanState5(this, false);
         setBooleanState(this, this.booleanState2 = this.booleanState4 = false);
      }

      super.onDisable();
   }

   public SnapTapModule() {
      super("Snap Tap", "Cancels opposing movement inputs instantly, like a Snap Tap keyboard", ModuleCategory.MOVEMENT);
      this.booleanState3 = false;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable() && mc.field_1755 == null) {
         boolean booleanState7 = this.testKeyBinding(GameOptionsAccess.getLeftKey(mc.field_1690));
         boolean booleanState22 = this.testKeyBinding(GameOptionsAccess.getRightKey(GameOptionsAccess.getOptions(mc)));
         boolean booleanState42 = this.testKeyBinding(GameOptionsAccess.getForwardKey(GameOptionsAccess.getOptions(mc)));
         int intValue = this.testKeyBinding(GameOptionsAccess.getOptions(mc).field_1881) ? 1 : 0;
         if (booleanState7 && !this.booleanState) {
            this.booleanState6 = true;
         }

         if (booleanState22 && !this.booleanState2) {
            setBooleanState6(this, false);
         }

         if (booleanState42 && !this.booleanState4) {
            this.booleanState3 = true;
         }

         if (intValue != 0 && !getBooleanState5(this)) {
            setBooleanState3(this, false);
         }

         boolean booleanValue = booleanState7 && booleanState22 ? this.booleanState6 : booleanState7;
         GameOptionsAccess.getOptions(mc).field_1913.method_23481(booleanValue);
         GameOptionsAccess.getRightKey(GameOptionsAccess.getOptions(mc)).method_23481(booleanState7 && booleanState22 ? !this.booleanState6 : booleanState22);
         AutoComboModule autoComboModule = (AutoComboModule)ModuleLookup.computeModuleForClass(AutoComboModule.class);
         byte byteValue;
         if (autoComboModule != null && autoComboModule.checkCondition()) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         booleanValue = (boolean)byteValue;
         if (autoComboModule != null && autoComboModule.checkCondition3()) {
            class_304 forwardKey2 = GameOptionsAccess.getForwardKey(GameOptionsAccess.getOptions(mc));
            forwardKey2.method_23481(false);
            GameOptionsAccess.getBackKey(mc.field_1690).method_23481(autoComboModule.getBooleanState322());
            this.booleanState4 = booleanState42;
            this.booleanState5 = intValue != 0;
            return;
         }

         GameOptionsAccess.getForwardKey(GameOptionsAccess.getOptions(mc))
            .method_23481(booleanValue == 0 && (booleanState42 && intValue != 0 ? getBooleanState3(this) : booleanState42));
         GameOptionsAccess.getBackKey(mc.field_1690).method_23481((booleanState42 && intValue != 0 ? (!this.booleanState3 ? 1 : 0) : intValue) != 0);
         this.booleanState = booleanState7;
         this.booleanState2 = booleanState22;
         setBooleanState4(this, booleanState42);
         setBooleanState5(this, intValue != 0);
      }
   }

   public static boolean getBooleanState5(SnapTapModule snapTapModule) {
      return snapTapModule.booleanState5;
   }

   public static void setBooleanState6(SnapTapModule snapTapModule, boolean booleanState62) {
      snapTapModule.booleanState6 = booleanState62;
   }
}
