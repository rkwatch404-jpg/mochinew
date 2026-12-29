package cc.mochi262;

import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.types.TransferOrder;
import cc.mochi262.mixin.HandledScreenAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2663;
import net.minecraft.class_490;
import net.minecraft.class_636;

public final class HoverTotemModule extends Module {
   private boolean booleanState;
   public static final DoubleRangeSetting delayMSSetting;
   private final DoubleSetting sDThresholdSetting;
   private final DoubleSetting baseDelaySetting = new DoubleSetting("Base Delay", 50.0, 1000.0, 200.0, 1.0);
   public static final BooleanSetting autoOpenGUISetting;
   private final Random random;
   private final List<Long> longList;
   private final Stopwatch stopwatch;
   private boolean booleanState2;
   private int intState;
   static final boolean booleanState3;
   private final List<Double> doubleList;
   private final DoubleSetting variationSetting = new DoubleSetting("Variation", 10.0, 1000.0, 150.0, 1.0);
   public static final BooleanSetting ignoreOffhandSetting;

   public static boolean getBooleanState2(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.booleanState2;
   }

   @Override
   public void onEnable() {
      getStopwatch(this).updateTimestampMillis();
      super.onEnable();
   }

   public static DoubleSetting getVariationSetting(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.variationSetting;
   }

   public static void setBooleanState(HoverTotemModule hoverTotemModule, boolean booleanState4) {
      hoverTotemModule.booleanState = booleanState4;
   }

   public static Random getRandom(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.random;
   }

   public static Stopwatch getStopwatch(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.stopwatch;
   }

   private static class_1799 getStack(int intValue) {
      return mc.field_1724.method_31548().method_5438(intValue);
   }

   private double computeDoubleForList(List list) {
      OptionalDouble optionalDouble = list.stream().mapToDouble(objectValue -> ((Long)objectValue).doubleValue()).average();
      return optionalDouble.orElse(0.0);
   }

   private void updateState() {
      if (!this.isWorldUnavailable() && MinecraftClientAccess48.getCurrentScreen(mc) instanceof class_490 var1) {
         class_1735 focusedSlot = ((HandledScreenAccessor)var1).getFocusedSlot();
         if (focusedSlot != null) {
            class_1799 stack = focusedSlot.method_7677();
            if (stack.method_7909() == MinecraftClientAccess48.getTOTEM_OF_UNDYING() && focusedSlot.method_34266() >= 9) {
               class_1799 offHandStack = mc.field_1724.method_6079();
               byte byteValue;
               if (offHandStack.method_7960()
                  || offHandStack.method_7909() != class_1802.field_8288 && !MinecraftClientAccess48.getIgnoreOffhandSetting().getValue()) {
                  byteValue = 1;
               } else {
                  byteValue = 0;
               }

               byte byteValue2 = byteValue;
               int intValue = !this.checkCondition2() ? 1 : 0;
               if (byteValue2 == 0) {
                  if (intValue == 0) {
                     return;
                  }

                  byteValue = 8;
                  ThreadLocalRandom.current().nextInt(4);
               }

               long longValue = this.computeLong();
               Stopwatch stopwatch2 = getStopwatch(this);
               if (stopwatch2.checkCondition2(longValue, true)) {
                  if (!getBooleanState3() && mc.field_1724 == null) {
                     byteValue = 18;
                     ThreadLocalRandom.current().nextInt(10);
                     throw new AssertionError();
                  }

                  if (!booleanState3) {
                     byteValue = 9;
                     ThreadLocalRandom.current().nextInt(3);
                     if (MinecraftClientAccess48.getInteractionManager(mc) == null) {
                        throw new AssertionError();
                     }
                  }

                  if (byteValue2 != 0) {
                     class_636 interactionManager = MinecraftClientAccess48.getInteractionManager(mc);
                     int syncId2 = MinecraftClientAccess48.getSyncId(mc.field_1724.field_7512);
                     int index = focusedSlot.method_34266();
                     interactionManager.method_2906(syncId2, index, 40, MinecraftClientAccess48.getSWAP(), MinecraftClientAccess48.getPlayer(mc));
                  } else {
                     MinecraftClientAccess48.getInteractionManager(mc)
                        .method_2906(
                           MinecraftClientAccess48.getSyncId(MinecraftClientAccess48.getPlayer(mc).field_7512),
                           focusedSlot.method_34266(),
                           0,
                           MinecraftClientAccess48.getQUICK_MOVE(),
                           MinecraftClientAccess48.getPlayer(mc)
                        );
                  }
               }
            }
         }
      }
   }

   public static List<Long> getLongList(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.longList;
   }

   private double computeDoubleForList2(List list) {
      OptionalDouble optionalDouble = list.stream().mapToDouble(objectValue -> (Double)objectValue).average();
      return optionalDouble.orElse(0.0);
   }

   private static void updateState2() {
      if (!(mc.field_1755 instanceof class_490)) {
         mc.method_1507(new class_490(MinecraftClientAccess48.getPlayer(mc)));
      }
   }

   private void updateState3() {
      if (getLongList(this).size() >= 2) {
         double doubleValue = this.computeDoubleForList(this.longList);
         double doubleValue2 = 0.0;

         for (long longValue : getLongList(this)) {
            doubleValue2 += Math.pow(longValue - doubleValue, 2.0);
         }

         doubleValue2 /= this.longList.size();
         double doubleValue3 = Math.sqrt(doubleValue2);
         this.doubleList.add(doubleValue3);
         if (this.doubleList.size() > 10) {
            this.doubleList.removeFirst();
         }
      }
   }

   public static void setBooleanState22(HoverTotemModule hoverTotemModule, boolean booleanState22) {
      hoverTotemModule.booleanState2 = booleanState22;
   }

   private long computeLong() {
      int intState2 = getIntState(this);
      this.intState = intState2 + 1;
      long longValue = this.baseDelaySetting.intValue();
      int intValue = getVariationSetting(this).intValue();
      double value = this.sDThresholdSetting.getValue();
      double last = (getRandom(this).nextDouble() - 0.5) * intValue;
      long longValue2 = (long)(last * 2.0);
      long longValue3 = System.currentTimeMillis();
      long longValue4 = longValue3 % 97L;
      longValue2 += longValue4 - 48L;
      if (this.intState % (3 + this.random.nextInt(3)) == 0) {
         longValue2 += this.random.nextBoolean() ? this.random.nextInt(intValue) : -this.random.nextInt(intValue / 2);
      }

      if (this.doubleList.isEmpty()) {
         last = 0.0;
      } else {
         last = this.doubleList.getLast();
      }

      double last2 = last;
      if (last2 < value * 0.75) {
         longValue2 += (long)((getRandom(this).nextDouble() - 0.5) * intValue * 1.5);
      }

      long longValue5 = Math.max(80L, Math.min(2000L, longValue + longValue2));
      this.longList.add(longValue5);
      int intValue2 = this.longList.size();
      if (intValue2 > 10) {
         getLongList(this).removeFirst();
      }

      ThreadLocalRandom.current().nextInt(17);
      this.updateState3();
      return longValue5;
   }

   private static boolean testItemStack(class_1799 itemStack) {
      return itemStack.method_7909() == class_1802.field_8288;
   }

   public HoverTotemModule() {
      super("Hover Totem", "Puts a totem in your offhand and hotbar once hovered", -1, ModuleCategory.PLAYER);
      this.sDThresholdSetting = new DoubleSetting("SD Threshold", 1.0, 500.0, 80.0, 1.0);
      this.stopwatch = new Stopwatch();
      this.random = new Random();
      this.longList = new ArrayList<>();
      this.doubleList = new ArrayList<>();
      this.intState = 0;
      this.booleanState2 = false;
      this.booleanState = false;
      Setting[] settingArray = new Setting[]{
         delayMSSetting, ignoreOffhandSetting, autoOpenGUISetting, this.baseDelaySetting, this.variationSetting, this.sDThresholdSetting
      };
      this.addSettings(settingArray);
   }

   private static void updateState4() {
      if (mc.field_1755 == null) {
         mc.method_1507(new class_490(MinecraftClientAccess48.getPlayer(mc)));
      }
   }

   private boolean checkCondition() {
      if (this.isWorldUnavailable()) {
         return true;
      }

      class_1799 offHandStack = MinecraftClientAccess48.getPlayer(mc).method_6079();
      byte byteValue;
      if (offHandStack.method_7909() != MinecraftClientAccess48.getTOTEM_OF_UNDYING() && !ignoreOffhandSetting.getValue()) {
         byteValue = 0;
      } else {
         byteValue = 1;
      }

      byte byteValue2 = byteValue;
      boolean booleanValue = this.checkCondition2();
      return byteValue2 != 0 && booleanValue;
   }

   public static int getIntState(HoverTotemModule hoverTotemModule) {
      return hoverTotemModule.intState;
   }

   private boolean checkCondition2() {
      ThreadLocalRandom.current().nextInt(13);
      if (this.isWorldUnavailable()) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(17);
      return IntStream.range(0, 9).mapToObj(intValue -> getStack(intValue)).anyMatch(itemStack -> testItemStack(itemStack));
   }

   @Override
   public void onDisable() {
      getStopwatch(this).updateTimestampMillis();
      this.booleanState2 = false;
      this.booleanState = false;
      super.onDisable();
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         this.updateState();
         if (getBooleanState2(this) && this.booleanState && this.checkCondition() && MinecraftClientAccess48.getCurrentScreen(mc) instanceof class_490) {
            setBooleanState22(this, false);
            setBooleanState(this, false);
            mc.field_1724.method_7346();
         }
      }
   }

   public static boolean getBooleanState3() {
      return booleanState3;
   }

   @EventHandler
   private void onPacketEvent(PacketEvent packetEvent) {
      if (!this.isWorldUnavailable()) {
         if (packetEvent.getOrder() == TransferOrder.RECEIVE && packetEvent.getPacket() instanceof class_2663 var2) {
            if (var2.method_11470() == 35) {
               ThreadLocalRandom.current().nextInt(14);
               class_1297 entity = var2.method_11469(MinecraftClientAccess48.getWorld(mc));
               if (entity != null && entity.equals(mc.field_1724)) {
                  if (!this.checkCondition()) {
                     setBooleanState22(this, true);
                     this.booleanState = true;
                     if (autoOpenGUISetting.getValue()) {
                        mc.execute(() -> updateState4());
                     }
                  } else {
                     setBooleanState22(this, false);
                     setBooleanState(this, false);
                  }
               }
            } else {
               ThreadLocalRandom.current().nextInt(3);
            }
         }

         if (packetEvent.getOrder() == TransferOrder.SEND
            && packetEvent.getPacket().getClass().getSimpleName().contains("CloseHandledScreen")
            && getBooleanState2(this)) {
            if (!this.checkCondition()) {
               packetEvent.setCancelled(true);
               if (MinecraftClientAccess48.getAutoOpenGUISetting().getValue()) {
                  ThreadLocalRandom.current().nextInt(11);
                  mc.execute(() -> updateState2());
               }
            } else {
               ThreadLocalRandom.current().nextInt(10);
               this.booleanState2 = false;
            }
         }
      }
   }

   static {
      byte byteValue;
      if (!HoverTotemModule.class.desiredAssertionStatus()) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      booleanState3 = byteValue != 0;
      delayMSSetting = new DoubleRangeSetting("Delay (MS)", 1.0, 1000.0, 200.0, 400.0, 0.5);
      ignoreOffhandSetting = new BooleanSetting("Ignore Offhand", false);
      autoOpenGUISetting = new BooleanSetting("Auto Open GUI", true);
   }
}
