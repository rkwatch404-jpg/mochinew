package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_9362;

public class AutoCrystalModule extends Module implements AttackInputBlocker {
   private final DoubleSetting breakDelayTicksSetting;
   private int age3;
   private final DoubleSetting placeDelayTicksSetting = new DoubleSetting("Place Delay (Ticks)", 0.0, 20.0, 1.0, 1.0);
   private int age4;

   public static DoubleSetting getBreakDelayTicksSetting(AutoCrystalModule autoCrystalModule) {
      return autoCrystalModule.breakDelayTicksSetting;
   }

   private static boolean testItemStack(class_1799 itemStack) {
      return itemStack.method_7909() == class_1802.field_8301;
   }

   private boolean testBlockPos(class_2338 blockPos) {
      class_2338 blockPos2 = blockPos.method_10084();
      if (!BlockHitAccess.getWorld(mc).method_8320(blockPos2).method_26215()) {
         return false;
      }

      double x = blockPos2.method_10263();
      double y = blockPos2.method_10264();
      double z = blockPos2.method_10260();
      double doubleValue = x + 1.0;
      class_238 box = new class_238(x, y, z, doubleValue, y + 2.0, z + 1.0);
      return !mc.field_1687.method_8335(null, box).isEmpty();
   }

   public static void setAge4(AutoCrystalModule autoCrystalModule, int age42) {
      autoCrystalModule.age4 = age42;
   }

   private boolean checkCondition() {
      int age = mc.field_1724.field_6012;
      if (age < this.age3) {
         setAge3(this, age);
         return false;
      } else {
         return getBreakDelayTicksSetting(this).intValue() <= 0 || age - this.age3 >= this.breakDelayTicksSetting.intValue();
      }
   }

   @Override
   public boolean shouldBlockAttackInput() {
      if (this.isWorldUnavailable()) {
         return false;
      } else if (!this.checkCondition2()) {
         return false;
      } else if (!(mc.field_1765 instanceof class_3965 crosshairTarget2)) {
         return false;
      } else {
         class_2680 blockState = BlockHitAccess.getWorld(mc).method_8320(crosshairTarget2.method_17777());
         return blockState.method_27852(BlockHitAccess.getOBSIDIAN()) || blockState.method_27852(BlockHitAccess.getBEDROCK());
      }
   }

   public AutoCrystalModule() {
      super("Auto Crystal", "Automatically places and detonates crystals", ModuleCategory.COMBAT);
      this.breakDelayTicksSetting = new DoubleSetting("Break Delay (Ticks)", 0.0, 20.0, 1.0, 1.0);
      Setting[] settingArray = new Setting[]{this.placeDelayTicksSetting, this.breakDelayTicksSetting};
      this.addSettings(settingArray);
   }

   private void updateState() {
      if (BlockHitAccess.getCrosshairTarget(mc) instanceof class_3966 var1) {
         class_1297 entity = var1.method_17782();
         if (entity instanceof class_1511) {
            ThreadLocalRandom.current().nextInt(12);
            class_1511 entity2 = (class_1511)entity;
            if (!entity2.method_31481() && entity2.method_5805() && this.checkCondition() && AttackActions.testMinecraftClient(mc, "combat.attack.autocrystal")
               )
             {
               this.age3 = mc.field_1724.field_6012;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int age;
      if (mc.field_1724 != null) {
         age = mc.field_1724.field_6012;
      } else {
         ThreadLocalRandom.current().nextInt(7);
         age = 0;
      }

      int age2 = age;
      setAge4(this, age2);
      this.age3 = age2;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         if (mc.field_1755 != null) {
            ThreadLocalRandom.current().nextInt(6);
         } else if (!mc.field_1724.method_6115() && this.checkCondition2()) {
            if (this.testItemStack2(BlockHitAccess.getPlayer(mc).method_6047())) {
               this.updateState2();
               this.updateState();
               return;
            }

            ThreadLocalRandom.current().nextInt(16);
         }
      }
   }

   private boolean checkCondition2() {
      if (!KeybindUtils.checkCondition2(1)) {
         ThreadLocalRandom.current().nextInt(10);
         if (!BlockHitAccess.getUseKey(BlockHitAccess.getOptions(mc)).method_1434()) {
            return false;
         }
      }

      return true;
   }

   private int computeIntForPredicate(Predicate predicate) {
      int intValue = 0;

      while (!predicate.test(mc.field_1724.method_31548().method_5438(intValue))) {
         if (++intValue > 8) {
            return -1;
         }
      }

      ThreadLocalRandom.current().nextInt(3);
      return intValue;
   }

   public static int getAge4(AutoCrystalModule autoCrystalModule) {
      return autoCrystalModule.age4;
   }

   public static void setAge3(AutoCrystalModule autoCrystalModule, int age32) {
      autoCrystalModule.age3 = age32;
   }

   private boolean checkCondition3() {
      int age = BlockHitAccess.getPlayer(mc).field_6012;
      if (age < this.age4) {
         setAge4(this, age);
         return false;
      } else if (this.placeDelayTicksSetting.intValue() > 0 && age - getAge4(this) < this.placeDelayTicksSetting.intValue()) {
         ThreadLocalRandom.current().nextInt(6);
         return false;
      } else {
         return true;
      }
   }

   private void updateState2() {
      class_239 crosshairTarget2 = BlockHitAccess.getCrosshairTarget(mc);
      if (crosshairTarget2 instanceof class_3965) {
         byte byteValue = 9;
         ThreadLocalRandom.current().nextInt(8);
         class_3965 crosshairTarget22 = (class_3965)crosshairTarget2;
         class_2338 blockPos = crosshairTarget22.method_17777();
         class_2680 blockState = mc.field_1687.method_8320(blockPos);
         if (!blockState.method_27852(BlockHitAccess.getOBSIDIAN()) && !blockState.method_27852(BlockHitAccess.getBEDROCK())) {
            byteValue = 0;
         } else {
            byteValue = 1;
         }

         byte byteValue2 = byteValue;
         if (byteValue2 != 0) {
            byteValue = 20;
            ThreadLocalRandom.current().nextInt(13);
            if (!this.testBlockPos(blockPos)) {
               if (mc.field_1724.method_6047().method_7909() != class_1802.field_8301) {
                  int intValue = this.computeIntForPredicate(objectValue -> testItemStack((class_1799)objectValue));
                  if (intValue != -1) {
                     mc.field_1724.method_31548().method_61496(intValue);
                  }
               } else if (this.checkCondition3()) {
                  InventorySynchronization.updateStateForMinecraftClient4(mc);
                  this.age4 = BlockHitAccess.getPlayer(mc).field_6012;
               }
            }
         }
      }
   }

   private boolean testItemStack2(class_1799 itemStack) {
      class_1792 item = itemStack.method_7909();
      if (item == BlockHitAccess.getEND_CRYSTAL()) {
         return true;
      }

      if (item != BlockHitAccess.getSHIELD() && item != BlockHitAccess.getGLOWSTONE()) {
         if (item != class_1802.field_23141) {
            if (itemStack.method_31573(class_3489.field_63257)) {
               return false;
            }

            return itemStack.method_31573(class_3489.field_42611) || itemStack.method_31573(BlockHitAccess.getAXES()) || item instanceof class_9362;
         }

         ThreadLocalRandom.current().nextInt(9);
      }

      return false;
   }
}
