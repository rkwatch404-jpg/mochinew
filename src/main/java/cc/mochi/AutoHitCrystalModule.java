package cc.mochi262;

import cc.mochi262.event.impl.input.KeyInputEvent;
import cc.mochi262.event.impl.input.MouseClickEvent;
import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import cc.mochi262.mixin.KeyBindingAccessor;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1511;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_304;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;

public final class AutoHitCrystalModule extends Module implements AttackInputBlocker {
   private long longState;
   private final DoubleRangeSetting placeDelayMsSetting;
   private final KeybindSetting activationKeySetting = new KeybindSetting("Activation Key", -1, false);
   private final BooleanSetting aimAtCrystalSetting;
   private int intState;
   private class_2338 blockPos;
   private class_638 clientWorld;
   private long longState2;
   private final DoubleRangeSetting breakDelayMsSetting;
   private int intState2;
   private boolean booleanState;
   private final ChoiceSetting modeSetting;
   private final BooleanSetting silentSwapSetting;
   private boolean booleanState2;
   private final ItemListSetting itemWhitelistSetting;
   private final DoubleRangeSetting obsidianDelayMsSetting;
   private final HumanizedRandom humanizedRandom;
   private static AutoHitCrystalModule autoHitCrystalModule;
   private final BooleanSetting fastBreakSetting;
   private final DoubleRangeSetting swapDelayMsSetting;
   private int intState3;
   private CrystalPlacementState crystalPlacementState;
   private final DoubleSetting cyclesSetting;
   private int intState4;
   private boolean booleanState3;
   private boolean booleanState4;
   private boolean booleanState5;
   private boolean on;
   private final BooleanSetting switchBackSetting;
   private class_746 clientPlayerEntity;

   private class_1268 computeHand() {
      if (mc.field_1724.method_6079().method_31574(class_1802.field_8301)) {
         return MinecraftClientAccess8.getOFF_HAND();
      }

      class_1268 mainHand;
      if (computeIntForItem(class_1802.field_8301) >= 0) {
         mainHand = class_1268.field_5808;
      } else {
         ThreadLocalRandom.current().nextInt(9);
         mainHand = null;
      }

      return mainHand;
   }

   public static CrystalPlacementState getCrystalPlacementState(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.crystalPlacementState;
   }

   public static void setBooleanState2(AutoHitCrystalModule autoHitCrystalModule2, boolean booleanState22) {
      autoHitCrystalModule2.booleanState2 = booleanState22;
   }

   public static ChoiceSetting getModeSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.modeSetting;
   }

   private void setLongState25() {
      setLongState2(this, Long.MIN_VALUE);
   }

   static int computeInt(int intValue) {
      if (intValue <= -100) {
         int intValue2 = -100 - intValue;
         return intValue2 <= 7 ? intValue2 : -1;
      }

      if (intValue < -1) {
         int intValue42 = 10;
         ThreadLocalRandom.current().nextInt(3);
         int intValue4 = -(intValue + 1);
         if (intValue4 <= 7) {
            intValue42 = intValue4;
         } else {
            intValue42 = -1;
         }

         return intValue42;
      } else {
         return intValue > 0 && intValue <= 7 ? intValue : -1;
      }
   }

   private boolean checkCondition() {
      long longValue = System.currentTimeMillis() - this.longState;
      return longValue > 1000L;
   }

   private class_1511 computeEndCrystalEntity() {
      if (BlockInteractUtils.computeHitResult2() instanceof class_3966 var3) {
         if (var3.method_17782() instanceof class_1511 entity2) {
            if (entity2.method_5805() && entity2.method_24515().method_10074().equals(this.blockPos)) {
               return entity2;
            }
         } else {
            ThreadLocalRandom.current().nextInt(10);
         }
      }

      return null;
   }

   @EventHandler
   private void onKeyInput(KeyInputEvent keyInputEvent) {
      int keyCode = this.activationKeySetting.getKeyCode();
      if (keyInputEvent.action() == 1) {
         if (computeInt(keyCode) < 0) {
            if (keyInputEvent.key() == keyCode) {
               ThreadLocalRandom.current().nextInt(10);
               setBooleanState4(this, true);
            }
         } else {
            ThreadLocalRandom.current().nextInt(8);
         }
      }
   }

   public static int getIntState(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.intState;
   }

   private boolean checkCondition2() {
      class_2338 blockPos2 = this.blockPos.method_10084();
      return mc.field_1687.method_22347(blockPos2)
         && mc.field_1687
            .method_8335(
               null,
               new class_238(
                  blockPos2.method_10263(),
                  blockPos2.method_10264(),
                  blockPos2.method_10260(),
                  blockPos2.method_10263() + 1.0,
                  blockPos2.method_10264() + 2.0,
                  blockPos2.method_10260() + 1.0
               )
            )
            .isEmpty();
   }

   @EventHandler
   private void onItemUse(ItemUseEvent itemUseEvent) {
      if (getBooleanState2(this)) {
         if (this.testKeyBinding(MinecraftClientAccess8.getOptions(mc).field_1904)) {
            itemUseEvent.cancel();
         } else {
            ThreadLocalRandom.current().nextInt(3);
         }
      }
   }

   public static void setIntState3(AutoHitCrystalModule autoHitCrystalModule2, int intState32) {
      autoHitCrystalModule2.intState3 = intState32;
   }

   private void updateStateForCrystalPlacementState(CrystalPlacementState crystalPlacementState2, DoubleRangeSetting doubleRangeSetting) {
      this.crystalPlacementState = crystalPlacementState2;
      double lowerValue2 = doubleRangeSetting.getLowerValue2();
      double upperValue3 = doubleRangeSetting.getUpperValue3();
      setLongState(
         this,
         System.currentTimeMillis() + Math.round(upperValue3 > lowerValue2 ? getHumanizedRandom(this).computeDouble5(lowerValue2, upperValue3) : lowerValue2)
      );
   }

   public static void setBooleanState(AutoHitCrystalModule autoHitCrystalModule2, boolean booleanState6) {
      autoHitCrystalModule2.booleanState = booleanState6;
   }

   public static class_2338 getBlockPos(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.blockPos;
   }

   public static KeybindSetting getActivationKeySetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.activationKeySetting;
   }

   public static boolean getBooleanState5(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.booleanState5;
   }

   public static void setLongState2(AutoHitCrystalModule autoHitCrystalModule2, long longState22) {
      autoHitCrystalModule2.longState2 = longState22;
   }

   public static ItemListSetting getItemWhitelistSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.itemWhitelistSetting;
   }

   public static void setBooleanState5(AutoHitCrystalModule autoHitCrystalModule2, boolean booleanState52) {
      autoHitCrystalModule2.booleanState5 = booleanState52;
   }

   private class_1511 orElse(class_2338 blockPos2) {
      return (class_1511)MinecraftClientAccess8.getWorld(mc)
         .method_8390(class_1511.class, new class_238(blockPos2.method_10084()), endCrystalEntity -> endCrystalEntity.method_5805())
         .stream()
         .findFirst()
         .orElse(null);
   }

   public static boolean getOn(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.on;
   }

   private void updateState() {
      ActionSchedulers.updateState4(this);
      this.longState2 = Long.MIN_VALUE;
      setCrystalPlacementState(this, CrystalPlacementState.IDLE);
      setBlockPos(this, null);
      setBooleanState5(this, this.booleanState3);
      this.updateState7();
      if (getOn(this)) {
         ThreadLocalRandom.current().nextInt(13);
         HotbarSwapCoordinator.updateState4(this);
      }

      setOn(this, false);
      this.clientPlayerEntity = null;
      this.clientWorld = null;
   }

   private boolean checkCondition3() {
      if (getAimAtCrystalSetting(this).isOn()) {
         if (!getModeSetting(this).equals("Spam Till Release")) {
            ThreadLocalRandom.current().nextInt(13);
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(16);
      }

      return false;
   }

   public AutoHitCrystalModule() {
      super("Auto Hit Crystal", "Places obsidian, then places and breaks crystals on it from your own aim", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Hit Crystal", "Dtap", "Spam Till Release"};
      this.modeSetting = new ChoiceSetting("Mode", "Hit Crystal", stringArray);
      this.cyclesSetting = new DoubleSetting("Cycles", 1.0, 10.0, 1.0, 1.0);
      this.obsidianDelayMsSetting = new DoubleRangeSetting("Obsidian Delay (ms)", 0.0, 300.0, 0.0, 0.0, 5.0);
      this.swapDelayMsSetting = new DoubleRangeSetting("Swap Delay (ms)", 0.0, 300.0, 30.0, 50.0, 5.0);
      this.placeDelayMsSetting = new DoubleRangeSetting("Place Delay (ms)", 0.0, 300.0, 0.0, 20.0, 5.0);
      this.breakDelayMsSetting = new DoubleRangeSetting("Break Delay (ms)", 0.0, 300.0, 0.0, 20.0, 5.0);
      this.fastBreakSetting = new BooleanSetting("Fast Break", true);
      this.aimAtCrystalSetting = new BooleanSetting("Aim At Crystal", true);
      this.switchBackSetting = new BooleanSetting("Switch Back", true);
      this.silentSwapSetting = new BooleanSetting("Silent Swap", true);
      Predicate predicate = objectValue -> testItem((class_1792)objectValue);
      class_1792[] itemArray = new class_1792[]{
         class_1802.field_8091,
         class_1802.field_8528,
         class_1802.field_61338,
         class_1802.field_8371,
         class_1802.field_8845,
         class_1802.field_8802,
         class_1802.field_22022,
         class_1802.field_8288
      };
      this.itemWhitelistSetting = new ItemListSetting("Item Whitelist", predicate, itemArray);
      this.crystalPlacementState = CrystalPlacementState.IDLE;
      this.longState2 = Long.MIN_VALUE;
      this.intState4 = -1;
      this.intState2 = -1;
      this.humanizedRandom = new HumanizedRandom();
      Setting[] settingArray = new Setting[]{
         this.activationKeySetting,
         this.modeSetting,
         this.cyclesSetting,
         this.obsidianDelayMsSetting,
         this.swapDelayMsSetting,
         this.placeDelayMsSetting,
         this.breakDelayMsSetting,
         this.fastBreakSetting,
         this.aimAtCrystalSetting,
         this.switchBackSetting,
         this.silentSwapSetting,
         this.itemWhitelistSetting
      };
      this.addSettings(settingArray);
      this.cyclesSetting.setVisibility(() -> this.equals());
      this.aimAtCrystalSetting.setVisibility(() -> this.valueOf());
      autoHitCrystalModule = this;
   }

   private void updateState2() {
      HotbarSwapCoordinator.updateState(this);
      if (this.booleanState3) {
         ThreadLocalRandom.current().nextInt(9);
         RotationManager.updateState(this);
      }

      this.booleanState3 = false;
      setBooleanState5(this, false);
      setCrystalPlacementState(this, CrystalPlacementState.IDLE);
      this.blockPos = null;
      this.booleanState2 = false;
      this.booleanState4 = false;
      setLongState2(this, Long.MIN_VALUE);
      setIntState4(this, this.intState2 = -1);
      setOn(this, false);
      setClientPlayerEntity(this, null);
      setClientWorld(this, null);
   }

   private Boolean equals() {
      return getModeSetting(this).equals("Hit Crystal");
   }

   private static boolean testItem(class_1792 item) {
      return !(item instanceof class_1747);
   }

   public static void setLongState(AutoHitCrystalModule autoHitCrystalModule2, long longState3) {
      autoHitCrystalModule2.longState = longState3;
   }

   public static CrystalPlacementState getOBSIDIAN() {
      return CrystalPlacementState.OBSIDIAN;
   }

   public static DoubleRangeSetting getBreakDelayMsSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.breakDelayMsSetting;
   }

   public static CrystalPlacementState getBREAK() {
      return CrystalPlacementState.BREAK;
   }

   private void updateState3() {
      this.updateState6();
      class_1511 endCrystalEntity = this.computeEndCrystalEntity();
      if (endCrystalEntity != null) {
         if (CombatTickBudget.checkCondition3() && AttackActions.testMinecraftClient4(mc, endCrystalEntity, "combat.attack.autoHitCrystal")) {
            if (getFastBreakSetting(this).isOn() && this.checkCondition5()) {
               endCrystalEntity.method_31745(class_5529.field_26998);
               endCrystalEntity.method_36209();
            }

            int intState32 = getIntState3(this);
            int intValue = intState32 + 1;
            setIntState3(this, intState32 + 1);
            if (intValue >= getIntState(this)) {
               this.updateState();
            } else {
               this.updateStateForCrystalPlacementState(CrystalPlacementState.PLACE, this.placeDelayMsSetting);
            }
         }
      } else if (this.checkCondition()) {
         if (this.modeSetting.equals("Spam Till Release") && testBlockPos(getBlockPos(this))) {
            this.updateStateForCrystalPlacementState(CrystalPlacementState.PLACE, getPlaceDelayMsSetting(this));
            return;
         }

         this.updateState();
      }
   }

   public static CrystalPlacementState getPLACE() {
      return CrystalPlacementState.PLACE;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      ActionSchedulers.updateState4(this);
      this.updateState2();
   }

   private static boolean isOf(class_1792 item, class_1799 itemStack) {
      return itemStack.method_31574(item);
   }

   public static int getIntState3(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.intState3;
   }

   private static boolean testBlockPos(class_2338 blockPos2) {
      class_2680 blockState = MinecraftClientAccess8.getWorld(mc).method_8320(blockPos2);
      if (!blockState.method_27852(class_2246.field_10540) && !blockState.method_27852(class_2246.field_9987)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(15);
      return true;
   }

   public static void setClientPlayerEntity(AutoHitCrystalModule autoHitCrystalModule2, class_746 clientPlayerEntity2) {
      autoHitCrystalModule2.clientPlayerEntity = clientPlayerEntity2;
   }

   public static void setOn(AutoHitCrystalModule autoHitCrystalModule2, boolean on2) {
      autoHitCrystalModule2.on = on2;
   }

   public static void setIntState4(AutoHitCrystalModule autoHitCrystalModule2, int intState42) {
      autoHitCrystalModule2.intState4 = intState42;
   }

   private void updateState4() {
      if (!testBlockPos(getBlockPos(this))) {
         this.updateState();
      } else if (this.orElse(getBlockPos(this)) != null) {
         this.updateStateForCrystalPlacementState(CrystalPlacementState.BREAK, getBreakDelayMsSetting(this));
      } else if (this.checkCondition()) {
         this.updateState();
      } else {
         class_1268 hand = this.computeHand();
         if (hand == null) {
            this.updateState();
         } else {
            int intValue = 16;
            ThreadLocalRandom.current().nextInt(12);
            this.updateState6();
            if (this.computeBlockHitResult() != null) {
               int var4 = 7;
               ThreadLocalRandom.current().nextInt(4);
               if (this.checkCondition2()) {
                  if (this.checkCondition4()) {
                     if (hand == MinecraftClientAccess8.getMAIN_HAND()) {
                        var4 = computeIntForItem(class_1802.field_8301);
                     } else {
                        ThreadLocalRandom.current().nextInt(10);
                        var4 = -1;
                     }

                     int intValue2 = var4;
                     this.updateStateForHand(intValue2, hand, () -> this.updateStateForHand2(hand));
                     return;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(3);
               }
            }
         }
      }
   }

   public static BooleanSetting getSwitchBackSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.switchBackSetting;
   }

   public static void setBooleanState4(AutoHitCrystalModule autoHitCrystalModule2, boolean booleanState42) {
      autoHitCrystalModule2.booleanState4 = booleanState42;
   }

   public static void setCrystalPlacementState(AutoHitCrystalModule autoHitCrystalModule2, CrystalPlacementState crystalPlacementState2) {
      autoHitCrystalModule2.crystalPlacementState = crystalPlacementState2;
   }

   public static boolean getBooleanState2(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.booleanState2;
   }

   private boolean checkCondition4() {
      if (!this.modeSetting.equals("Spam Till Release")) {
         if (!this.testBlockPos2(getBlockPos(this))) {
            return false;
         }
      } else {
         ThreadLocalRandom.current().nextInt(10);
      }

      return true;
   }

   public static void setBlockPos(AutoHitCrystalModule autoHitCrystalModule2, class_2338 blockPos2) {
      autoHitCrystalModule2.blockPos = blockPos2;
   }

   public static AutoHitCrystalModule getAutoHitCrystalModule() {
      return autoHitCrystalModule;
   }

   public static BooleanSetting getSilentSwapSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.silentSwapSetting;
   }

   public static int getIntState2(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.intState2;
   }

   private boolean checkCondition5() {
      class_1293 statusEffect = MinecraftClientAccess8.getPlayer(mc).method_6112(class_1294.field_5911);
      if (statusEffect == null) {
         return true;
      }

      class_1293 statusEffect2 = mc.field_1724.method_6112(MinecraftClientAccess8.getSTRENGTH());
      class_1799 mainHandStack = mc.field_1724.method_6047();
      if (statusEffect2 != null && statusEffect2.method_5578() > statusEffect.method_5578()) {
         return true;
      }

      if (!mainHandStack.method_31573(class_3489.field_42614)) {
         if (!mainHandStack.method_31573(class_3489.field_42612)) {
            if (!mainHandStack.method_31573(MinecraftClientAccess8.getSHOVELS()) && !mainHandStack.method_31573(MinecraftClientAccess8.getHOES())) {
               ThreadLocalRandom.current().nextInt(7);
               if (!mainHandStack.method_31573(class_3489.field_42611)) {
                  return false;
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      return true;
   }

   @Override
   public boolean shouldBlockAttackInput() {
      if (getBooleanState2(this) && this.testKeyBinding(MinecraftClientAccess8.getOptions(mc).field_1886)) {
         return true;
      }

      ThreadLocalRandom.current().nextInt(9);
      return false;
   }

   private void updateStateForHand(int intState22, class_1268 hand, Runnable runnable) {
      if (hand != class_1268.field_5810 && InventoryUtils.computeInt() != intState22) {
         if (intState22 >= 0) {
            if (CombatTickBudget.checkCondition2()) {
               this.updateState8(intState22);
               long currentTick22 = ActionSchedulers.getCurrentTick22();
               class_746 player = mc.field_1724;
               setLongState2(this, currentTick22);
               ActionSchedulers.schedule2(
                  this, () -> this.updateStateForClientPlayerEntity(player, currentTick22, intState22, runnable), () -> this.setLongState25()
               );
               return;
            }

            ThreadLocalRandom.current().nextInt(5);
         }
      } else {
         runnable.run();
      }
   }

   @EventHandler
   private void onMouseClick(MouseClickEvent mouseClickEvent) {
      if (mouseClickEvent.action() == 1 && mouseClickEvent.button() == computeInt(this.activationKeySetting.getKeyCode())) {
         ThreadLocalRandom.current().nextInt(8);
         setBooleanState4(this, true);
      }
   }

   public static boolean checkCondition6() {
      AutoHitCrystalModule autoHitCrystalModule2 = getAutoHitCrystalModule();
      if (autoHitCrystalModule2 != null) {
         if (autoHitCrystalModule2.isEnabled()
            && getBooleanState2(autoHitCrystalModule2)
            && autoHitCrystalModule2.testKeyBinding(MinecraftClientAccess8.getAttackKey(mc.field_1690))) {
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      return false;
   }

   private void updateStateForActionResult(class_1269 actionResult, class_1268 hand) {
      if (actionResult instanceof class_9860 actionResult2 && actionResult2.comp_2909() == MinecraftClientAccess8.getCLIENT()) {
         mc.field_1724.method_6104(hand);
      }
   }

   public static class_746 getClientPlayerEntity(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.clientPlayerEntity;
   }

   public static DoubleRangeSetting getPlaceDelayMsSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.placeDelayMsSetting;
   }

   private BlockHitTarget computeBlockHitTargetForItemStack(class_1799 itemStack) {
      class_746 player = MinecraftClientAccess8.getPlayer(mc);
      return InteractionActions.computeBlockHitTargetForWorld(
         MinecraftClientAccess8.getWorld(mc), player, player.method_33571(), player.method_36454(), player.method_36455(), itemStack
      );
   }

   private void updateState5() {
      if (getBooleanState3(this)) {
         RotationManager.updateState9(this);
      }

      setBooleanState3(this, false);
      setBooleanState5(this, false);
   }

   private static int computeIntForItem(class_1792 item) {
      return InventoryUtils.computeIntForPredicate2(objectValue -> isOf(item, (class_1799)objectValue));
   }

   public static boolean getBooleanState4(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.booleanState4;
   }

   private class_3965 computeBlockHitResult() {
      class_239 hitResult = BlockInteractUtils.computeHitResult2();
      return hitResult instanceof class_3965 hitResult2
            && hitResult.method_17783() == MinecraftClientAccess8.getBLOCK()
            && hitResult2.method_17777().equals(getBlockPos(this))
         ? hitResult2
         : null;
   }

   public static CrystalPlacementState getIDLE() {
      return CrystalPlacementState.IDLE;
   }

   private void updateState6() {
      if (this.checkCondition3()) {
         if (this.blockPos != null) {
            if (!getBooleanState3(this)) {
               double doubleValue = this.blockPos.method_10263() + 0.5;
               double y = this.blockPos.method_10264();
               class_243 vec3d = new class_243(doubleValue, y + 1.0, getBlockPos(this).method_10260() + 0.5);
               ActionPriority high = ActionPriority.HIGH;
               Supplier supplier = () -> computeVec3dForVec3d(vec3d);
               RotationProfile rotationProfile = RotationProfile.createRotationProfile().withMaxRotationSpeed(720.0).computeRotationProfile10(0.6);
               RotationManager.updateStateForActionPriority(this, high, supplier, rotationProfile.withSilentAim(true));
               this.booleanState3 = true;
               setBooleanState5(this, false);
               return;
            }

            ThreadLocalRandom.current().nextInt(4);
         }
      } else {
         ThreadLocalRandom.current().nextInt(6);
      }
   }

   public static boolean getBooleanState3(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.booleanState3;
   }

   private static class_243 computeVec3dForVec3d(class_243 vec3d) {
      return vec3d;
   }

   private void updateState7() {
      int intState42 = this.intState4;
      int intState22 = getIntState2(this);
      setIntState2(this, -1);
      this.intState4 = -1;
      if (getSwitchBackSetting(this).isOn()) {
         ThreadLocalRandom.current().nextInt(4);
         if (intState42 >= 0) {
            if (intState22 >= 0) {
               ThreadLocalRandom.current().nextInt(3);
               if (intState42 != intState22) {
                  if (!this.isWorldUnavailable()) {
                     ThreadLocalRandom.current().nextInt(15);
                     ThreadLocalRandom.current().nextInt(11);
                     if (mc.field_1761 != null && InventoryUtils.computeInt() == intState22) {
                        if (!CombatTickBudget.checkCondition2()) {
                           CombatTickBudget.updateState6(intState42);
                           return;
                        }

                        InventoryUtils.updateState3(intState42);
                        ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess8.getInteractionManager(mc))
                           .mochi$syncSelectedSlot();
                        CombatTickBudget.setBooleanState222();
                        return;
                     }
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(4);
               }
            } else {
               ThreadLocalRandom.current().nextInt(4);
            }
         }
      }
   }

   public static void setClientWorld(AutoHitCrystalModule autoHitCrystalModule2, class_638 clientWorld2) {
      autoHitCrystalModule2.clientWorld = clientWorld2;
   }

   private void updateStateForClientPlayerEntity(class_746 clientPlayerEntity2, long longValue, int intValue, Runnable runnable) {
      setLongState2(this, Long.MIN_VALUE);
      if (this.isEnabled() && MinecraftClientAccess8.getPlayer(mc) == clientPlayerEntity2) {
         ThreadLocalRandom.current().nextInt(11);
         if (mc.field_1761 != null
            && mc.field_1755 == null
            && ActionSchedulers.getCurrentTick22() == longValue
            && InventoryUtils.computeInt() == intValue
            && !clientPlayerEntity2.method_6115()) {
            runnable.run();
         }
      }
   }

   @Override
   public void onDisable() {
      this.updateState();
      this.updateState5();
      setBooleanState2(this, false);
      this.booleanState4 = false;
   }

   public static void setBooleanState3(AutoHitCrystalModule autoHitCrystalModule2, boolean booleanState32) {
      autoHitCrystalModule2.booleanState3 = booleanState32;
   }

   public static BooleanSetting getAimAtCrystalSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.aimAtCrystalSetting;
   }

   private void updateState8(int intState22) {
      label17: {
         int intState42 = InventoryUtils.computeInt();
         if (getIntState2(this) >= 0) {
            if (intState42 == getIntState2(this)) {
               ThreadLocalRandom.current().nextInt(13);
               break label17;
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }

         this.intState4 = intState42;
      }

      InventoryUtils.updateState3(intState22);
      ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess8.getInteractionManager(mc)).mochi$syncSelectedSlot();
      CombatTickBudget.setBooleanState222();
      CombatTickBudget.updateIntState();
      this.intState2 = intState22;
      if (this.on) {
         HotbarSwapCoordinator.updateState3(this, intState22);
      }
   }

   private boolean testKeyBinding(class_304 keyBinding) {
      int keyCode = this.activationKeySetting.getKeyCode();
      if (keyCode != -1 && keyCode != 0 && keyBinding instanceof KeyBindingAccessor var3) {
         class_306 boundKey = var3.getBoundKey();
         if (boundKey == null) {
            return false;
         }

         int intValue = computeInt(keyCode);
         if (boundKey.method_1442() == class_307.field_1672) {
            if (intValue >= 0) {
               if (intValue == boundKey.method_1444()) {
                  return true;
               }
            } else {
               ThreadLocalRandom.current().nextInt(14);
            }

            return false;
         } else {
            if (intValue < 0) {
               ThreadLocalRandom.current().nextInt(7);
               if (boundKey.method_1444() == keyCode) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static DoubleRangeSetting getSwapDelayMsSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.swapDelayMsSetting;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable() && MinecraftClientAccess8.getInteractionManager(mc) != null) {
         if (getBooleanState5(this) && getCrystalPlacementState(this) == CrystalPlacementState.IDLE) {
            this.updateState5();
         }

         boolean booleanState6 = KeybindUtils.checkCondition(getActivationKeySetting(this).getKeyCode());
         int intValue = !getBooleanState4(this) && (!booleanState6 || this.booleanState) ? 0 : 1;
         setBooleanState4(this, false);
         setBooleanState(this, booleanState6);
         int intValue2 = !booleanState6 && intValue == 0 ? 0 : 1;
         if (getCrystalPlacementState(this) != CrystalPlacementState.IDLE && getModeSetting(this).equals("Spam Till Release") && intValue2 == 0) {
            this.updateState();
         }

         if (getCrystalPlacementState(this) == CrystalPlacementState.IDLE) {
            if (intValue2 == 0) {
               this.booleanState2 = false;
            }

            int intValue3 = this.modeSetting.equals("Spam Till Release") ? intValue2 : intValue;
            if (intValue3 == 0) {
               ThreadLocalRandom.current().nextInt(13);
               return;
            }

            if (!this.checkCondition8(getBooleanState2(this))) {
               return;
            }

            setBooleanState2(this, true);
            if (this.testKeyBinding(MinecraftClientAccess8.getAttackKey(MinecraftClientAccess8.getOptions(mc)))) {
               mc.field_1761.method_2925();
            }

            this.on = getSilentSwapSetting(this).isOn();
            this.clientPlayerEntity = mc.field_1724;
            this.clientWorld = MinecraftClientAccess8.getWorld(mc);
            if (getOn(this)) {
               HotbarSwapCoordinator.updateStateForClientPlayerEntity(this, getClientPlayerEntity(this), this.clientWorld, InventoryUtils.computeInt());
            }
         }

         if (this.longState2 != ActionSchedulers.getCurrentTick22() && System.currentTimeMillis() >= this.longState) {
            switch (getCrystalPlacementState(this)) {
               case OBSIDIAN:
                  this.updateState10();
                  break;
               case PLACE:
                  this.updateState4();
                  break;
               case BREAK:
                  this.updateState3();
            }
         }
      } else {
         this.updateState2();
      }
   }

   private boolean checkCondition7() {
      if (!this.checkCondition3()) {
         ThreadLocalRandom.current().nextInt(10);
         if (!getModeSetting(this).equals("Spam Till Release")) {
            ThreadLocalRandom.current().nextInt(9);
            return true;
         }
      }

      return false;
   }

   private void updateState9() {
      BlockHitTarget blockHitTarget = this.computeBlockHitTargetForItemStack(mc.field_1724.method_6047());
      if (blockHitTarget != null && blockHitTarget.getCell().equals(getBlockPos(this)) && CombatTickBudget.checkCondition4()) {
         this.updateStateForActionResult(
            MinecraftClientAccess8.getInteractionManager(mc).method_2896(mc.field_1724, MinecraftClientAccess8.getMAIN_HAND(), blockHitTarget.getHit2()),
            class_1268.field_5808
         );
         this.updateStateForCrystalPlacementState(CrystalPlacementState.PLACE, this.swapDelayMsSetting);
      }
   }

   private void updateStateForHand2(class_1268 hand) {
      class_3965 blockHitResult = this.computeBlockHitResult();
      if (blockHitResult != null && this.checkCondition2()) {
         if (this.checkCondition4()) {
            if (CombatTickBudget.checkCondition4()) {
               if (MinecraftClientAccess8.getPlayer(mc).method_5998(hand).method_31574(MinecraftClientAccess8.getEND_CRYSTAL())) {
                  this.updateStateForActionResult(mc.field_1761.method_2896(MinecraftClientAccess8.getPlayer(mc), hand, blockHitResult), hand);
                  this.updateStateForCrystalPlacementState(CrystalPlacementState.BREAK, getBreakDelayMsSetting(this));
                  return;
               }
            } else {
               ThreadLocalRandom.current().nextInt(14);
            }
         } else {
            ThreadLocalRandom.current().nextInt(14);
         }
      }
   }

   private boolean checkCondition8(boolean booleanValue) {
      class_746 player4 = MinecraftClientAccess8.getPlayer(mc);
      if (!booleanValue && !getItemWhitelistSetting(this).contains(player4.method_6047().method_7909())) {
         return false;
      }

      if (MinecraftClientAccess8.getCurrentScreen(mc) == null
         && player4.method_5805()
         && !player4.method_7325()
         && !player4.method_6115()
         && player4.method_31549().field_7476
         && this.computeHand() != null) {
         setIntState(
            this,
            this.modeSetting.equals("Spam Till Release") ? Integer.MAX_VALUE : (getModeSetting(this).equals("Dtap") ? 2 : getCyclesSetting(this).intValue())
         );
         setIntState3(this, 0);
         class_239 hitResult = BlockInteractUtils.computeHitResult2();
         if (hitResult instanceof class_3966) {
            ThreadLocalRandom.current().nextInt(3);
            class_3966 hitResult2 = (class_3966)hitResult;
            if (hitResult2.method_17782() instanceof class_1511 var5 && var5.method_5805() && testBlockPos(var5.method_24515().method_10074())) {
               setBlockPos(this, var5.method_24515().method_10074());
               this.updateStateForCrystalPlacementState(CrystalPlacementState.BREAK, this.breakDelayMsSetting);
               return true;
            }
         }

         if (!(hitResult instanceof class_3965 var11 && hitResult.method_17783() == MinecraftClientAccess8.getBLOCK())) {
            return false;
         } else if (!testBlockPos(var11.method_17777())) {
            int intValue = computeIntForItem(class_1802.field_8281);
            if (intValue < 0) {
               return false;
            }

            BlockHitTarget blockHitTarget = this.computeBlockHitTargetForItemStack(player4.method_31548().method_5438(intValue));
            if (blockHitTarget == null) {
               return false;
            }

            if (!mc.field_1687.method_22347(blockHitTarget.getCell().method_10084())) {
               return false;
            }

            if (this.checkCondition7() && !this.testBlockPos2(blockHitTarget.getCell())) {
               return false;
            }

            setBlockPos(this, blockHitTarget.getCell().method_10062());
            this.updateStateForCrystalPlacementState(CrystalPlacementState.OBSIDIAN, this.obsidianDelayMsSetting);
            return true;
         } else {
            if (this.checkCondition7() && !this.testBlockPos2(var11.method_17777())) {
               return false;
            }

            this.blockPos = var11.method_17777();
            this.updateStateForCrystalPlacementState(CrystalPlacementState.PLACE, this.placeDelayMsSetting);
            return true;
         }
      } else {
         return false;
      }
   }

   public static void setIntState2(AutoHitCrystalModule autoHitCrystalModule2, int intState22) {
      autoHitCrystalModule2.intState2 = intState22;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      ActionSchedulers.updateState4(this);
      this.updateState2();
   }

   private void updateState10() {
      if (testBlockPos(this.blockPos)) {
         this.updateStateForCrystalPlacementState(CrystalPlacementState.PLACE, getSwapDelayMsSetting(this));
      } else if (this.checkCondition()) {
         this.updateState();
      } else {
         int intState22 = computeIntForItem(class_1802.field_8281);
         if (intState22 < 0) {
            this.updateState();
         } else {
            BlockHitTarget blockHitTarget = this.computeBlockHitTargetForItemStack(mc.field_1724.method_31548().method_5438(intState22));
            if (blockHitTarget != null) {
               ThreadLocalRandom.current().nextInt(10);
               ThreadLocalRandom.current().nextInt(11);
               if (blockHitTarget.getCell().equals(this.blockPos)) {
                  this.updateStateForHand(intState22, class_1268.field_5808, () -> this.updateState9());
                  return;
               }

               ThreadLocalRandom.current().nextInt(4);
            }
         }
      }
   }

   private boolean testBlockPos2(class_2338 blockPos2) {
      class_746 player6 = MinecraftClientAccess8.getPlayer(mc);
      class_243 eyePos = player6.method_33571();
      class_243 vec3d = eyePos.method_1019(player6.method_5828(1.0F).method_1021(player6.method_55755()));
      double x = blockPos2.method_10263();
      x -= 0.5;
      double doubleValue = blockPos2.method_10264() + 1.0;
      double z = blockPos2.method_10260();
      double doubleValue2 = z - 0.5;
      double doubleValue3 = blockPos2.method_10263() + 1.5;
      double doubleValue4 = blockPos2.method_10264() + 3.0;
      double z2 = blockPos2.method_10260();
      class_238 box = new class_238(x, doubleValue, doubleValue2, doubleValue3, doubleValue4, z2 + 1.5);
      return box.method_1006(eyePos) || box.method_992(eyePos, vec3d).isPresent();
   }

   public static void setIntState(AutoHitCrystalModule autoHitCrystalModule2, int intState5) {
      autoHitCrystalModule2.intState = intState5;
   }

   public static HumanizedRandom getHumanizedRandom(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.humanizedRandom;
   }

   public static DoubleSetting getCyclesSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.cyclesSetting;
   }

   private Boolean valueOf() {
      return !this.modeSetting.equals("Spam Till Release");
   }

   @Override
   public void onEnable() {
      this.updateState2();
      this.booleanState = !this.isWorldUnavailable() && KeybindUtils.checkCondition(getActivationKeySetting(this).getKeyCode());
   }

   public static BooleanSetting getFastBreakSetting(AutoHitCrystalModule autoHitCrystalModule2) {
      return autoHitCrystalModule2.fastBreakSetting;
   }
}
