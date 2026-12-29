package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public class AutoWindChargeModule extends Module {
   private final KeybindSetting activationKeySetting;
   private final ChoiceSetting modeSetting;
   private final BooleanSetting swapBackSetting;
   private long deadlineMillis;
   private long longState;
   private float yaw;
   private class_746 clientPlayerEntity;
   private long deadlineMillis2;
   private final DoubleSetting speedSetting;
   private float pitch;
   private int intState;
   private long timestampMillis;
   private boolean booleanState;
   private boolean booleanState2;
   private WindChargeState windChargeState;
   private int intState2;
   private boolean booleanState3;
   private final ChoiceSetting aimSetting;
   private boolean booleanState4;

   public static WindChargeState getWindChargeState(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.windChargeState;
   }

   private void updateState() {
      if (mc.field_1724 != null && MinecraftClientAccess43.getPlayer(mc) == this.clientPlayerEntity) {
         ThreadLocalRandom.current().nextInt(14);
         if (this.swapBackSetting.isOn()
            && this.booleanState
            && getIntState2(this) != -1
            && MinecraftClientAccess43.getPlayer(mc).method_31548().method_67532() == getIntState(this)) {
            mc.field_1724.method_31548().method_61496(this.intState2);
            this.booleanState = false;
            return;
         }
      }
   }

   public static void setBooleanState3(AutoWindChargeModule autoWindChargeModule, boolean booleanState32) {
      autoWindChargeModule.booleanState3 = booleanState32;
   }

   public static void setIntState2(AutoWindChargeModule autoWindChargeModule, int intState22) {
      autoWindChargeModule.intState2 = intState22;
   }

   public static KeybindSetting getActivationKeySetting(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.activationKeySetting;
   }

   public static void setBooleanState(AutoWindChargeModule autoWindChargeModule, boolean booleanState5) {
      autoWindChargeModule.booleanState = booleanState5;
   }

   public static void setBooleanState4(AutoWindChargeModule autoWindChargeModule, boolean booleanState42) {
      autoWindChargeModule.booleanState4 = booleanState42;
   }

   public AutoWindChargeModule() {
      super("Auto Wind Charge", "Flicks down, throws a wind charge and jumps with it", -1, ModuleCategory.MOVEMENT);
      String[] stringArray = new String[]{"Legit", "Silent", "None"};
      this.aimSetting = new ChoiceSetting("Aim", "Legit", stringArray);
      this.modeSetting = new ChoiceSetting("Mode", "On Key", "On Key", "On Throw");
      this.activationKeySetting = new KeybindSetting("Activation Key", 71, false);
      this.speedSetting = new DoubleSetting("Speed", 1.0, 10.0, 5.0, 0.5);
      this.swapBackSetting = new BooleanSetting("Swap Back", true);
      this.windChargeState = WindChargeState.IDLE;
      this.timestampMillis = 0L;
      this.longState = 120L;
      this.deadlineMillis2 = 0L;
      this.deadlineMillis = 0L;
      this.booleanState2 = true;
      this.intState = -1;
      this.intState2 = -1;
      this.booleanState4 = false;
      this.booleanState3 = false;
      Setting[] settingArray = new Setting[]{this.aimSetting, this.modeSetting, this.activationKeySetting, this.speedSetting, this.swapBackSetting};
      this.addSettings(settingArray);
      this.getSettings().removeIf(objectValue -> this.testSetting((Setting)objectValue));
      this.activationKeySetting.setVisibility(() -> this.equals());
   }

   private void updateState2() {
      if (mc.field_1690 != null) {
         KeybindUtils.updateStateForKeyBinding(MinecraftClientAccess43.getJumpKey(mc.field_1690));
      } else {
         ThreadLocalRandom.current().nextInt(3);
      }
   }

   public static boolean getBooleanState2(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.booleanState2;
   }

   public static void setIntState(AutoWindChargeModule autoWindChargeModule, int intState3) {
      autoWindChargeModule.intState = intState3;
   }

   @Override
   public int getKeyCode() {
      return -1;
   }

   public static void setWindChargeState(AutoWindChargeModule autoWindChargeModule, WindChargeState windChargeState2) {
      autoWindChargeModule.windChargeState = windChargeState2;
   }

   public static ChoiceSetting getModeSetting(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.modeSetting;
   }

   public static void setLongState(AutoWindChargeModule autoWindChargeModule, long longState2) {
      autoWindChargeModule.longState = longState2;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      KeybindUtils.updateState2();
      if (!this.isWorldUnavailable() && (getClientPlayerEntity(this) == null || getClientPlayerEntity(this) == mc.field_1724)) {
         if (getModeSetting(this).equals("On Key")) {
            boolean booleanState42 = KeybindUtils.checkCondition(getActivationKeySetting(this).getKeyCode());
            if (booleanState42 && !getBooleanState4(this)) {
               ThreadLocalRandom.current().nextInt(17);
               setBooleanState3(this, true);
            }

            setBooleanState4(this, booleanState42);
         }

         if (this.booleanState3 && getWindChargeState(this) == WindChargeState.IDLE) {
            this.booleanState3 = false;
            this.updateState3();
         }

         if (getWindChargeState(this) != WindChargeState.IDLE) {
            this.updateState8();
         }
      } else {
         this.updateState10();
      }
   }

   public static int getIntState2(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.intState2;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      if (worldChangeEvent.getWorld() != MinecraftClientAccess43.getWorld(mc)) {
         this.updateState10();
      }
   }

   public static void setClientPlayerEntity(AutoWindChargeModule autoWindChargeModule, class_746 clientPlayerEntity2) {
      autoWindChargeModule.clientPlayerEntity = clientPlayerEntity2;
   }

   public static int getIntState(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.intState;
   }

   public static boolean getBooleanState4(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.booleanState4;
   }

   private void updateState3() {
      setIntState(this, this.computeInt());
      if (getIntState(this) != -1) {
         setClientPlayerEntity(this, MinecraftClientAccess43.getPlayer(mc));
         setIntState2(this, MinecraftClientAccess43.getPlayer(mc).method_31548().method_67532());
         this.yaw = mc.field_1724.method_36454();
         this.pitch = MinecraftClientAccess43.getPlayer(mc).method_36455();
         this.windChargeState = WindChargeState.FLICK;
         this.timestampMillis = System.currentTimeMillis();
         float pitch2 = getPitch(this);
         this.longState = this.computeLong(pitch2, 89.0F);
         this.updateState7(89.0F);
      }
   }

   public static WindChargeState getIDLE() {
      return WindChargeState.IDLE;
   }

   public static void setTimestampMillis(AutoWindChargeModule autoWindChargeModule, long timestampMillis2) {
      autoWindChargeModule.timestampMillis = timestampMillis2;
   }

   public static class_746 getClientPlayerEntity(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.clientPlayerEntity;
   }

   private class_243 computeVec3d(float floatValue, float floatValue2) {
      return this.computeVec3d2(floatValue, floatValue2);
   }

   private void updateState4() {
      RotationManager.updateState(this);
      if (this.aimSetting.equals("Legit")) {
         if (MinecraftClientAccess43.getPlayer(mc) == this.clientPlayerEntity) {
            mc.field_1724.method_36456(this.yaw);
            mc.field_1724.method_36457(this.pitch);
         }
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      this.updateState5();
   }

   private void updateState5() {
      setWindChargeState(this, WindChargeState.IDLE);
      setTimestampMillis(this, 0L);
      setLongState(this, 120L);
      setDeadlineMillis2(this, 0L);
      this.deadlineMillis = 0L;
      setBooleanState22(this, true);
      this.intState = -1;
      this.intState2 = -1;
      setClientPlayerEntity(this, null);
      setBooleanState(this, false);
   }

   private double computeDouble() {
      return 90.0 * Math.pow(this.speedSetting.getValue(), 1.8);
   }

   private int computeInt() {
      ThreadLocalRandom.current().nextInt(8);
      int intValue = 0;

      while (!this.testItemStack(mc.field_1724.method_31548().method_5438(intValue))) {
         if (++intValue >= 9) {
            ThreadLocalRandom.current().nextInt(17);
            return -1;
         }
      }

      ThreadLocalRandom.current().nextInt(5);
      return intValue;
   }

   private boolean checkCondition(long longValue) {
      return this.aimSetting.equals("None") ? true : RotationManager.checkCondition3(2.0F) || longValue - this.timestampMillis >= getLongState(this);
   }

   public static void setDeadlineMillis2(AutoWindChargeModule autoWindChargeModule, long deadlineMillis22) {
      autoWindChargeModule.deadlineMillis2 = deadlineMillis22;
   }

   private Boolean equals() {
      return this.modeSetting.equals("On Key");
   }

   @Override
   public void onDisable() {
      this.updateState10();
   }

   private void updateState6() {
      if (getIntState(this) >= 0) {
         setBooleanState(this, MinecraftClientAccess43.getPlayer(mc).method_31548().method_67532() != getIntState(this));
         mc.field_1724.method_31548().method_61496(getIntState(this));
      }
   }

   private void updateState7(float floatValue) {
      if (!this.aimSetting.equals("None")) {
         floatValue = class_3532.method_15363(floatValue, -89.9F, 89.9F);
         float yaw2 = getYaw(this);
         float capturedPitch = floatValue;
         RotationManager.updateStateForActionPriority(
            this,
            ActionPriority.HIGH,
            () -> this.computeVec3d(yaw2, capturedPitch),
            RotationProfile.createRotationProfile()
               .withMaxRotationSpeed(this.computeDouble())
               .computeRotationProfile10(0.85)
               .withSilentAim(this.aimSetting.equals("Silent"))
         );
      }
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState10();
   }

   @EventHandler
   private void onItemUse(ItemUseEvent itemUseEvent) {
      if (this.isEnabled() && !this.isWorldUnavailable() && this.modeSetting.equals("On Throw")) {
         if (this.windChargeState == WindChargeState.IDLE) {
            if (this.testItemStack(MinecraftClientAccess43.getPlayer(mc).method_6047())) {
               setBooleanState3(this, true);
            }
         }
      }
   }

   private class_243 computeVec3d2(float floatValue, float floatValue2) {
      ThreadLocalRandom.current().nextInt(6);
      if (MinecraftClientAccess43.getPlayer(mc) == null) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(6);
      class_243 eyePos = MinecraftClientAccess43.getPlayer(mc).method_33571();
      class_243 vec3d = RotationMath.computeVec3d(floatValue, floatValue2);
      return eyePos.method_1019(vec3d.method_1021(10.0));
   }

   public static void setBooleanState22(AutoWindChargeModule autoWindChargeModule, boolean booleanState22) {
      autoWindChargeModule.booleanState2 = booleanState22;
   }

   public static long getLongState(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.longState;
   }

   private void updateState8() {
      long timestampMillis2 = System.currentTimeMillis();
      switch (getWindChargeState(this)) {
         case FLICK:
            if (!this.checkCondition(timestampMillis2)) {
               return;
            }

            this.updateState6();
            ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
            long longValue = 5187255321411507505L;
            longValue = 5187255321411507505L;
            long longValue2 = 10L;
            longValue = -4716431465026475094L;
            long longValue3 = -470894813539729758L;
            longValue3 = -470894813539729758L;
            long longValue4 = 1067395993L;
            this.deadlineMillis2 = timestampMillis2 + threadLocalRandom.nextLong(10L, 51L);
            setWindChargeState(this, WindChargeState.THROW);
            break;
         case THROW:
            if (timestampMillis2 < this.deadlineMillis2) {
               return;
            }

            this.updateState9();
            this.updateState2();
            if (this.aimSetting.equals("Legit")) {
               setLongState(this, this.computeLong(89.0F, this.pitch));
               this.updateState7(this.pitch);
            }

            this.timestampMillis = timestampMillis2;
            long longValue5 = -7969398455962076471L;
            long longValue6 = 3384523436948342492L;
            longValue6 = 3384523436948342492L;
            long longValue7 = 4141185709L;
            this.deadlineMillis = timestampMillis2 + 100L;
            setBooleanState22(this, false);
            setWindChargeState(this, WindChargeState.RECOVER);
            break;
         case RECOVER:
            if (!getBooleanState2(this) && timestampMillis2 >= this.deadlineMillis) {
               this.updateState();
               this.booleanState2 = true;
            }

            if (getBooleanState2(this) && this.checkCondition(timestampMillis2)) {
               this.updateState4();
               ThreadLocalRandom.current().nextInt(14);
            }
      }
   }

   @Override
   public void onEnable() {
      this.updateState5();
      this.booleanState4 = false;
      this.booleanState3 = false;
   }

   private boolean testItemStack(class_1799 itemStack) {
      return itemStack != null && !itemStack.method_7960() && itemStack.method_7909() == MinecraftClientAccess43.getWIND_CHARGE();
   }

   private void updateState9() {
      class_1269 actionResult = MinecraftClientAccess43.getInteractionManager(mc)
         .method_2919(MinecraftClientAccess43.getPlayer(mc), MinecraftClientAccess43.getMAIN_HAND());
      if (actionResult == class_1269.field_5812 || actionResult == class_1269.field_52422) {
         MinecraftClientAccess43.getPlayer(mc).method_6104(class_1268.field_5808);
      }
   }

   public static WindChargeState getTHROW() {
      return WindChargeState.THROW;
   }

   public static WindChargeState getRECOVER() {
      return WindChargeState.RECOVER;
   }

   private void updateState10() {
      RotationManager.updateState(this);
      if (getWindChargeState(this) == WindChargeState.RECOVER) {
         ThreadLocalRandom.current().nextInt(8);
         KeybindUtils.updateState();
      } else {
         ThreadLocalRandom.current().nextInt(16);
      }

      this.updateState();
      if (this.windChargeState != WindChargeState.IDLE && this.aimSetting.equals("Legit") && mc.field_1724 == this.clientPlayerEntity) {
         mc.field_1724.method_36456(this.yaw);
         mc.field_1724.method_36457(this.pitch);
      }

      this.updateState5();
      this.booleanState3 = false;
      this.booleanState4 = false;
   }

   public static float getYaw(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.yaw;
   }

   private boolean testSetting(Setting setting) {
      return setting instanceof KeybindSetting && !setting.equals(this.activationKeySetting);
   }

   public static float getPitch(AutoWindChargeModule autoWindChargeModule) {
      return autoWindChargeModule.pitch;
   }

   private long computeLong(float floatValue, float floatValue2) {
      double doubleValue = Math.abs(class_3532.method_15393(floatValue2 - floatValue));
      double doubleValue2 = doubleValue / this.computeDouble();
      long longValue = Math.round(doubleValue2 * 1000.0 + 160.0);
      return class_3532.method_53062(longValue, 120L, 2200L);
   }
}
