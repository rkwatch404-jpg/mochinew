package cc.mochi262;

import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.types.TransferOrder;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_2743;
import net.minecraft.class_3966;

public class HitSelectModule extends Module implements AttackInputBlocker {
   private final ChoiceSetting modeSetting;
   private int intState;
   private final DoubleSetting chanceSetting;
   private boolean booleanState;
   private final ChoiceSetting preferenceSetting;
   private boolean booleanState2;
   private int intState2;

   private class_1309 computeLivingEntity() {
      if (MinecraftClientAccess49.getPlayer(mc) == null) {
         return null;
      }

      class_3966 entityHitResult = EntityRaycastUtils.computeEntityHitResultForMinecraftClient(mc, MinecraftClientAccess49.getPlayer(mc).method_55755());
      return entityHitResult != null && entityHitResult.method_17782() instanceof class_1309 entity2 && entity2 != mc.field_1724 ? entity2 : null;
   }

   public HitSelectModule() {
      super("HitSelect", "Holds the click back until the hit counts, and the right-click with it", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Right-click use cancel", "Normal"};
      this.modeSetting = new ChoiceSetting("Mode", "Right-click use cancel", stringArray);
      this.chanceSetting = new DoubleSetting("Chance %", 0.0, 100.0, 90.0, 1.0);
      this.preferenceSetting = new ChoiceSetting("Preference", "KB reduction", "KB reduction", "Critical hits");
      Setting[] settingArray = new Setting[]{this.modeSetting, this.chanceSetting, this.preferenceSetting};
      this.addSettings(settingArray);
      this.preferenceSetting.setVisibility(() -> this.equals());
   }

   private boolean equals() {
      return getModeSetting(this).equals("Normal");
   }

   public static int getIntState2(HitSelectModule hitSelectModule) {
      return hitSelectModule.intState2;
   }

   private boolean equals2() {
      return this.modeSetting.equals("Right-click use cancel");
   }

   public static boolean getBooleanState2(HitSelectModule hitSelectModule) {
      return hitSelectModule.booleanState2;
   }

   public static void setIntState(HitSelectModule hitSelectModule, int intState3) {
      hitSelectModule.intState = intState3;
   }

   public static void setBooleanState(HitSelectModule hitSelectModule, boolean booleanState3) {
      hitSelectModule.booleanState = booleanState3;
   }

   private boolean checkCondition() {
      double value = this.chanceSetting.getValue();
      if (value >= 100.0) {
         return true;
      }

      if (value <= 0.0) {
         return false;
      }

      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      return threadLocalRandom.nextDouble(100.0) < value;
   }

   public static ChoiceSetting getModeSetting(HitSelectModule hitSelectModule) {
      return hitSelectModule.modeSetting;
   }

   @EventHandler
   private void onItemUseEvent(ItemUseEvent itemUseEvent) {
      if (!this.booleanState2 && !this.booleanState) {
         ThreadLocalRandom.current().nextInt(12);
      } else {
         itemUseEvent.cancel();
      }
   }

   @Override
   public boolean shouldBlockAttackInput() {
      if (this.isEnabled()) {
         if (mc.field_1724 != null && MinecraftClientAccess49.getWorld(mc) != null) {
            if (InventorySynchronization.checkCondition3()) {
               return false;
            }

            if (this.equals2()) {
               return getBooleanState2(this);
            }

            return this.checkCondition2();
         }
      } else {
         ThreadLocalRandom.current().nextInt(8);
      }

      return false;
   }

   private boolean checkCondition2() {
      if (!this.checkCondition()) {
         return false;
      }

      byte byteValue = 0;
      if (this.intState > 0) {
         this.intState--;
         if (mc.field_1724.method_24828()) {
            this.intState = 0;
         }

         if (this.equals3()) {
            return false;
         }

         double y = MinecraftClientAccess49.getPlayer(mc).method_18798().field_1351;
         if (y > 0.0) {
            byteValue = 1;
         } else if (!MinecraftClientAccess49.getPlayer(mc).method_24828()) {
            return false;
         }
      }

      class_1309 livingEntity = this.computeLivingEntity();
      if (livingEntity != null) {
         if (this.testLivingEntity(livingEntity)) {
            ThreadLocalRandom.current().nextInt(16);
            if (byteValue == 0) {
               if (MinecraftClientAccess49.getHurtTime(livingEntity) <= 0) {
                  return false;
               }

               if (MinecraftClientAccess49.getHurtTime(livingEntity) <= 1) {
                  ThreadLocalRandom.current().nextInt(14);
                  return false;
               }
            }

            setBooleanState(this, true);
            return true;
         }

         ThreadLocalRandom.current().nextInt(7);
      }

      return false;
   }

   private boolean equals3() {
      return getPreferenceSetting(this).equals("KB reduction");
   }

   public static void setIntState2(HitSelectModule hitSelectModule, int intState22) {
      hitSelectModule.intState2 = intState22;
   }

   public static void setBooleanState22(HitSelectModule hitSelectModule, boolean booleanState22) {
      hitSelectModule.booleanState2 = booleanState22;
   }

   private boolean testLivingEntity(class_1309 livingEntity) {
      if (mc.field_1724 == null) {
         return false;
      }

      double doubleValue = livingEntity.method_23317() - mc.field_1724.method_23317();
      double doubleValue2 = livingEntity.method_23321() - mc.field_1724.method_23321();
      class_243 velocity = mc.field_1724.method_18798();
      if (doubleValue < 0.0 == velocity.field_1352 < 0.0) {
         byte byteValue;
         if (doubleValue2 < 0.0) {
            byteValue = 1;
         } else {
            byteValue = 24;
            ThreadLocalRandom.current().nextInt(16);
            byteValue = 0;
         }

         double z = MinecraftClientAccess49.getZ(velocity);
         byte byteValue2;
         if (z < 0.0) {
            byteValue2 = 1;
         } else {
            ThreadLocalRandom.current().nextInt(4);
            byteValue2 = 0;
         }

         if (byteValue == byteValue2) {
            return true;
         }
      }

      return false;
   }

   @EventHandler
   private void onPacketEvent(PacketEvent packetEvent) {
      if (packetEvent.getOrder() == TransferOrder.RECEIVE && !this.equals2()) {
         if (MinecraftClientAccess49.getPlayer(mc) != null) {
            int intValue;
            if (packetEvent.getPacket() instanceof class_2743 packet2) {
               intValue = packet2.method_11818() == MinecraftClientAccess49.getPlayer(mc).method_5628() ? 1 : 0;
            } else {
               if (!(packetEvent.getPacket() instanceof class_2664 packet3)) {
                  return;
               }

               intValue = packet3.comp_2884().isPresent() ? 1 : 0;
            }

            if (intValue != 0) {
               ThreadLocalRandom.current().nextInt(12);
               this.intState = 7;
            }
         }
      }
   }

   public static ChoiceSetting getPreferenceSetting(HitSelectModule hitSelectModule) {
      return hitSelectModule.preferenceSetting;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!getModeSetting(this).getSelected().equals(this.getDisplaySuffix())) {
         this.setDisplaySuffix(this.modeSetting.getSelected());
      }

      this.booleanState = false;
      if (!this.equals2()) {
         this.booleanState2 = false;
         this.intState2 = 0;
      } else if (MinecraftClientAccess49.getPlayer(mc) == null || mc.field_1687 == null) {
         setBooleanState22(this, false);
      } else if (getIntState2(this) > 0) {
         this.intState2--;
         this.booleanState2 = false;
      } else {
         class_1309 livingEntity = this.computeLivingEntity();
         if (livingEntity != null && mc.field_1724.method_24828()) {
            if (livingEntity.field_6008 > 12) {
               if (!this.checkCondition()) {
                  setIntState2(this, 8);
               }

               this.booleanState2 = true;
               return;
            }

            ThreadLocalRandom.current().nextInt(14);
         }

         this.booleanState2 = false;
      }
   }

   @Override
   public void onDisable() {
      this.booleanState2 = false;
      setIntState2(this, 0);
      setIntState(this, 0);
      setBooleanState(this, false);
   }
}
