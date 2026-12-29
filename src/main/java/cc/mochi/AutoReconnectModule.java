package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_639;
import net.minecraft.class_642;

public class AutoReconnectModule extends Module {
   private final BooleanSetting notifySetting;
   private final DoubleSetting delaySSetting = new DoubleSetting("Delay (s)", 1.0, 60.0, 5.0, 1.0);
   private volatile boolean booleanState;

   public static BooleanSetting getNotifySetting(AutoReconnectModule autoReconnectModule) {
      return autoReconnectModule.notifySetting;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      if (!this.booleanState) {
         class_642 currentServerEntry = mc.method_1558();
         if (currentServerEntry != null) {
            if (!currentServerEntry.method_2994()) {
               this.booleanState = true;
               double value = this.delaySSetting.getValue();
               long longValue = (long)(value * 1000.0);
               Thread thread = new Thread(() -> this.updateStateForServerInfo2(longValue, currentServerEntry), ClientText.RECONNECT_THREAD.toString());
               thread.setDaemon(true);
               thread.start();
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }
   }

   public static void setBooleanState(AutoReconnectModule autoReconnectModule, boolean booleanState2) {
      autoReconnectModule.booleanState = booleanState2;
   }

   private void updateStateForServerInfo(class_642 serverInfo) {
      setBooleanState(this, false);
      if (this.isEnabled() && mc.field_1687 == null) {
         if (getNotifySetting(this).getValue()) {
            String address = serverInfo.field_3761;
            ChatMessages.updateState6("Reconnecting to " + address + "...");
         }

         class_437 currentScreen = MinecraftClientAccess16.getCurrentScreen(mc);
         class_310 mc2 = mc;
         class_639 serverAddress = class_639.method_2950(MinecraftClientAccess16.getAddress(serverInfo));
         class_412.method_36877(currentScreen, mc2, serverAddress, serverInfo, false, null);
      }
   }

   private void updateStateForServerInfo2(long longValue, class_642 serverInfo) {
      try {
         Thread.sleep(longValue);
      } catch (InterruptedException failure) {
         Thread.currentThread().interrupt();
         setBooleanState(this, false);
         return;
      }

      mc.execute(() -> this.updateStateForServerInfo(serverInfo));
   }

   @Override
   public void onDisable() {
      this.booleanState = false;
   }

   public AutoReconnectModule() {
      super("Auto Reconnect", "Reconnects to the last server after being disconnected.", ModuleCategory.PLAYER);
      this.notifySetting = new BooleanSetting("Notify", true);
      Setting[] settingArray = new Setting[]{this.delaySSetting, this.notifySetting};
      this.addSettings(settingArray);
   }
}
