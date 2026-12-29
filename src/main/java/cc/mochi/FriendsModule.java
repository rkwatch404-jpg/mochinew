package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1657;
import net.minecraft.class_3966;

public final class FriendsModule extends Module {
   private final KeybindSetting friendKeySetting = new KeybindSetting("Friend Key", -1, false);
   private boolean booleanState;

   public static KeybindSetting getFriendKeySetting(FriendsModule friendsModule) {
      return friendsModule.friendKeySetting;
   }

   private void updateState() {
      if (mc.field_1765 instanceof class_3966 crosshairTarget2
         && crosshairTarget2.method_17782() instanceof class_1657 var2
         && var2 != MinecraftClientAccess24.getPlayer(mc)) {
         String string = var2.method_5477().getString();
         if (!FriendManager.testPlayerEntity(var2)) {
            FriendManager.updateStateForUUID4(var2.method_5667(), string);
            NotificationManager.getINSTANCE().updateState(true, string);
         }
      }
   }

   public void updateState2() {
      boolean booleanState2 = KeybindUtils.checkCondition(getFriendKeySetting(this).getKeyCode());
      if (booleanState2 && !this.booleanState) {
         this.updateState();
      }

      this.booleanState = booleanState2;
   }

   @Override
   public void onEnable() {
      ClickGuiScreen.updateStateForClickGuiTab(ClickGuiTab.FRIENDS);
      this.setEnabled(false);
   }

   public KeybindSetting getFriendKeySetting3() {
      return getFriendKeySetting(this);
   }

   public FriendsModule() {
      super("Friends", "Manage players that combat modules should ignore", -1, ModuleCategory.CLIENT);
      this.addSetting(this.friendKeySetting);
      this.getSettings().removeIf(objectValue -> this.testSetting((Setting)objectValue));
   }

   private boolean testSetting(Setting setting) {
      if (setting instanceof KeybindSetting) {
         if (!setting.equals(this.friendKeySetting)) {
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(16);
      }

      return false;
   }
}
