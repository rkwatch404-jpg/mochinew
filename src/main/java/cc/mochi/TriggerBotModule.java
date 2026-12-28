package cc.mochi;

import cc.mochi.event.impl.combat.TriggerBotReadyEvent;
import cc.mochi.event.impl.player.AttackEvent;
import cc.mochi.event.impl.player.TickEvent;
import cc.mochi.mixin.KeyBindingAccessor;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1819;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9362;
import org.lwjgl.glfw.GLFW;

public class TriggerBotModule extends Module {
   private final CombatTargetTracker combatTargetTracker;
   private final BooleanSetting playersOnlySetting;
   private final TriggerCooldown triggerCooldown;
   private final BooleanSetting onlyWhenNotDamagedSetting;
   private final BooleanSetting ignoreShieldsSetting;
   private final ChoiceSetting critTimingSetting;
   private int intState;
   private boolean booleanState;
   private final AttackRangeTimer attackRangeTimer;
   private final DecimalSetting initialHitDelaySetting;
   private final BooleanSetting onlyOnClickSetting;
   private final BooleanSetting weaponOnlySetting;
   private int intState2;
   private final BooleanSetting hitInvisiblePlayersSetting;
   private boolean booleanState2;
   private final ChoiceSetting targetModeSetting;
   private ShieldAttackState shieldAttackState;
   private boolean booleanState3;
   private final BooleanSetting distanceCheckSetting;
   private final DoubleRangeSetting cooldownSetting;
   private boolean booleanState4;
   private class_638 clientWorld;
   private final BooleanSetting onlyCritsSetting;
   private final BooleanSetting unshieldSetting;
   private final DecimalSetting critDistanceSetting;
   private int id;
   private final BooleanSetting spearReachSetting = new BooleanSetting("Spear Reach", false);
   private final BooleanSetting critAssistSetting;
   private long deadlineMillis;
   private final DoubleRangeSetting distanceRangeSetting;
   private final BooleanSetting antiSweepSetting;

   public static BooleanSetting getPlayersOnlySetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.playersOnlySetting;
   }

   public static boolean getBooleanState(TriggerBotModule triggerBotModule) {
      return triggerBotModule.booleanState;
   }

   private boolean testLivingEntity(class_1309 livingEntity) {
      if (livingEntity != mc.field_1724 && livingEntity.method_5805()) {
         if (livingEntity instanceof class_1657 var2 && FriendManager.testPlayerEntity(var2)) {
            return false;
         } else {
            if (livingEntity.method_5767()) {
               if (!getHitInvisiblePlayersSetting(this).isOn()) {
                  return false;
               }

               if (!(livingEntity instanceof class_1657)) {
                  return false;
               }
            }

            return getPlayersOnlySetting(this).isOn() && !(livingEntity instanceof class_1657)
               ? false
               : !this.weaponOnlySetting.isOn() || this.testItemStack(mc.field_1724.method_6047());
         }
      } else {
         return false;
      }
   }

   private boolean checkCondition() {
      if (mc.field_1724 == null) {
         return false;
      }

      for (class_1268 hand : class_1268.values()) {
         if (MinecraftClientAccess17.getPlayer(mc).method_5998(hand).method_7909() instanceof class_1819) {
            return true;
         }
      }

      return false;
   }

   public static void setClientWorld(TriggerBotModule triggerBotModule, class_638 clientWorld2) {
      triggerBotModule.clientWorld = clientWorld2;
   }

   public static int getIntState2(TriggerBotModule triggerBotModule) {
      return triggerBotModule.intState2;
   }

   public static void setBooleanState3(TriggerBotModule triggerBotModule, boolean booleanState32) {
      triggerBotModule.booleanState3 = booleanState32;
   }

   public static BooleanSetting getDistanceCheckSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.distanceCheckSetting;
   }

   private boolean checkCondition2() {
      return mc.field_1724.field_6017 > 0.0
         && !mc.field_1724.method_24828()
         && !mc.field_1724.method_6101()
         && !mc.field_1724.method_5799()
         && !mc.field_1724.method_6059(class_1294.field_5919)
         && MinecraftClientAccess17.getPlayer(mc).method_5854() == null;
   }

   public static DoubleRangeSetting getCooldownSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.cooldownSetting;
   }

   private class_3966 computeEntityHitResult() {
      class_3966 entityHitResult2;
      if (mc.field_1765 instanceof class_3966 crosshairTarget2) {
         entityHitResult2 = crosshairTarget2;
      } else {
         entityHitResult2 = null;
      }

      class_3966 entityHitResult = entityHitResult2;
      if (entityHitResult == null && getSpearReachSetting(this).isOn() && mc.field_1724 != null) {
         class_746 player = mc.field_1724;
         boolean on = this.playersOnlySetting.isOn();
         class_1309 livingEntity = HeldItemOverride.computeLivingEntityForClientPlayerEntity(player, on, 4.5);
         if (livingEntity == null) {
            return null;
         }

         class_243 eyePos = mc.field_1724.method_33571();
         class_238 boundingBox = livingEntity.method_5829();
         return new class_3966(
            livingEntity,
            new class_243(
               class_3532.method_15350(MinecraftClientAccess17.getX(eyePos), boundingBox.field_1323, boundingBox.field_1320),
               class_3532.method_15350(eyePos.field_1351, MinecraftClientAccess17.getMinY(boundingBox), boundingBox.field_1325),
               class_3532.method_15350(eyePos.field_1350, MinecraftClientAccess17.getMinZ(boundingBox), boundingBox.field_1324)
            )
         );
      } else {
         return entityHitResult;
      }
   }

   private boolean checkCondition3() {
      class_1799 mainHandStack = mc.field_1724.method_6047();
      if (mc.field_1724.method_75202(mainHandStack, 0)) {
         return false;
      }

      byte byteValue;
      if (mc.field_1724.method_7261(0.0F) >= (float)this.computeDouble()) {
         byteValue = 1;
      } else {
         byteValue = 20;
         ThreadLocalRandom.current().nextInt(13);
         byteValue = 0;
      }

      return byteValue != 0;
   }

   private boolean testKeyBinding(class_304 keyBinding) {
      if (keyBinding instanceof KeyBindingAccessor keyBinding2) {
         if (keyBinding2.getBoundKey() != null) {
            ThreadLocalRandom.current().nextInt(16);
            return KeybindUtils.checkCondition2(keyBinding2.getBoundKey().method_1444());
         }

         ThreadLocalRandom.current().nextInt(6);
      }

      return false;
   }

   public static void setIntState2(TriggerBotModule triggerBotModule, int intState22) {
      triggerBotModule.intState2 = intState22;
   }

   public static BooleanSetting getSpearReachSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.spearReachSetting;
   }

   private void reset() {
      getAttackRangeTimer(this).reset();
   }

   private class_1309 computeLivingEntity() {
      if (mc.field_1687 != null && getId(this) != Integer.MIN_VALUE) {
         class_1309 livingEntity;
         if (MinecraftClientAccess17.getWorld(mc).method_8469(getId(this)) instanceof class_1309 var2) {
            livingEntity = var2;
         } else {
            livingEntity = null;
         }

         class_1309 livingEntity2 = livingEntity;
         return livingEntity2 != null && this.testLivingEntity(livingEntity2) && this.testLivingEntity7(livingEntity2) ? livingEntity2 : null;
      } else {
         return null;
      }
   }

   @EventHandler
   private void onSwing(AttackEvent attackEvent) {
      if (!getTriggerCooldown(this).isRecovering()) {
         ThreadLocalRandom.current().nextInt(7);
      } else {
         this.triggerCooldown.reset();
         this.updateState6();
      }
   }

   public static void setId(TriggerBotModule triggerBotModule, int id2) {
      triggerBotModule.id = id2;
   }

   public boolean getBooleanState22() {
      return getBooleanState2(this);
   }

   public static int getId(TriggerBotModule triggerBotModule) {
      return triggerBotModule.id;
   }

   private boolean checkCondition4() {
      if (mc.field_1690 == null || MinecraftClientAccess17.getOptions(mc).field_1904 == null) {
         return false;
      }

      if (!MinecraftClientAccess17.getUseKey(MinecraftClientAccess17.getOptions(mc)).method_1434()
         && !this.testKeyBinding(MinecraftClientAccess17.getOptions(mc).field_1904)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(6);
      return true;
   }

   public static ChoiceSetting getCritTimingSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.critTimingSetting;
   }

   private boolean testLivingEntity2(class_1309 livingEntity) {
      if (mc.field_1771 > 0) {
         return false;
      }

      class_1799 mainHandStack = mc.field_1724.method_6047();
      return mc.field_1724.method_75202(mainHandStack, 0) ? false : MinecraftClientAccess17.getPlayer(mc).method_7261(0.0F) >= (float)this.computeDouble();
   }

   private boolean testItemStack(class_1799 itemStack) {
      if (itemStack == null || itemStack.method_7960()) {
         return false;
      } else {
         return !(itemStack.method_7909() instanceof class_1743) && !(itemStack.method_7909() instanceof class_9362)
            ? itemStack.method_31573(class_3489.field_42611)
            : true;
      }
   }

   public static TriggerCooldown getTriggerCooldown(TriggerBotModule triggerBotModule) {
      return triggerBotModule.triggerCooldown;
   }

   private void updateStateForLivingEntity(class_1309 livingEntity) {
      MinecraftClientAccess17.setCrosshairTarget(mc, new class_3966(livingEntity));
      if (!AttackActions.testMinecraftClient3(mc)) {
         this.updateState6();
         this.resetIntState2();
      } else {
         ThreadLocalRandom.current().nextInt(14);
         if (CombatActionCoordinator.testCombatActionOwner(CombatActionOwner.TRIGGERBOT)) {
            ThreadLocalRandom.current().nextInt(5);

            Throwable throwable;
            label80: {
               label81: {
                  label82: {
                     try {
                        if (!getSpearReachSetting(this).isOn()
                           || !(livingEntity.method_5829().method_49271(MinecraftClientAccess17.getPlayer(mc).method_33571()) > 9.001)) {
                           break label82;
                        }
                     } catch (Throwable failure) {
                        throwable = failure;
                        break label80;
                     }

                     try {
                        if (!HeldItemOverride.testClientPlayerEntity3(mc.field_1724)) {
                           break label81;
                        }
                     } catch (Throwable failure2) {
                        throwable = failure2;
                        break label80;
                     }

                     try {
                        if (!HeldItemOverride.testMinecraftClient(mc, this, SpearReachModule.checkCondition2())) {
                           break label81;
                        }
                     } catch (Throwable failure3) {
                        throwable = failure3;
                        break label80;
                     }
                  }

                  label56: {
                     try {
                        this.triggerCooldown.beginRecovery(false);
                        if (!AttackActions.testMinecraftClient(mc, "combat.attack.triggerbot")) {
                           break label56;
                        }
                     } catch (Throwable failure4) {
                        throwable = failure4;
                        break label80;
                     }

                     try {
                        setIntState(this, MinecraftClientAccess17.getPlayer(mc).field_6012);
                     } catch (Throwable failure5) {
                        throwable = failure5;
                        break label80;
                     }
                  }

                  CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.TRIGGERBOT);
                  if (getTriggerCooldown(this).isRecovering()) {
                     this.updateState6();
                  }

                  this.resetIntState2();
                  return;
               }

               try {
                  this.updateState6();
                  this.resetIntState2();
               } catch (Throwable failure6) {
                  throwable = failure6;
                  break label80;
               }

               CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.TRIGGERBOT);
               return;
            }

            Throwable throwable2 = throwable;
            CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.TRIGGERBOT);
            throw UncheckedExceptions.rethrow(throwable2);
         }

         this.updateState6();
      }
   }

   private boolean checkCondition5() {
      if (!mc.field_1724.method_24828() && !mc.field_1724.method_6101()) {
         ThreadLocalRandom.current().nextInt(13);
         if (!MinecraftClientAccess17.getPlayer(mc).method_5799()
            && !MinecraftClientAccess17.getPlayer(mc).method_6059(class_1294.field_5919)
            && mc.field_1724.method_5854() == null) {
            return true;
         }
      }

      return false;
   }

   private boolean testLivingEntity3(class_1309 livingEntity) {
      if (livingEntity == null) {
         ThreadLocalRandom.current().nextInt(13);
         return false;
      }

      if (livingEntity.method_6039()) {
         return true;
      }

      class_1799 activeItem = livingEntity.method_6030();
      if (!activeItem.method_7960()) {
         ThreadLocalRandom.current().nextInt(8);
         if (activeItem.method_7909() instanceof class_1819) {
            return true;
         }
      }

      return false;
   }

   private boolean testLivingEntity4(class_1309 livingEntity) {
      return MinecraftClientAccess17.getPlayer(mc).method_5739(livingEntity) <= getCritDistanceSetting(this).getRoundedValue();
   }

   public static boolean getBooleanState2(TriggerBotModule triggerBotModule) {
      return triggerBotModule.booleanState2;
   }

   private void updateState() {
      if (mc.field_1724 != null) {
         if (MinecraftClientAccess17.getInteractionManager(mc) != null) {
            mc.field_1690.field_1904.method_23481(false);
            if (!this.testLivingEntity3(mc.field_1724) && !mc.field_1724.method_6115()) {
               return;
            }

            MinecraftClientAccess17.getInteractionManager(mc).method_2897(MinecraftClientAccess17.getPlayer(mc));
            return;
         }

         ThreadLocalRandom.current().nextInt(4);
      }
   }

   private Boolean equals() {
      return this.critTimingSetting.equals("Prioritized");
   }

   public static BooleanSetting getOnlyOnClickSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.onlyOnClickSetting;
   }

   @Override
   public void onDisable() {
      this.updateState4();
   }

   public static void setIntState(TriggerBotModule triggerBotModule, int intState3) {
      triggerBotModule.intState = intState3;
   }

   private boolean testLivingEntity5(class_1309 livingEntity) {
      TriggerBotReadyEvent triggerBotReadyEvent = new TriggerBotReadyEvent();
      MochiClient.INSTANCE.getMochiEventBus().post(triggerBotReadyEvent);
      if (triggerBotReadyEvent.isCancelled()) {
         ThreadLocalRandom.current().nextInt(9);
         return true;
      }

      for (AttackTargetBlocker attackTargetBlocker : ModuleLookup.computeListForClass(AttackTargetBlocker.class)) {
         if (attackTargetBlocker.shouldBlockAttackTarget(livingEntity)) {
            return true;
         }
      }

      ThreadLocalRandom.current().nextInt(12);
      return false;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      if (mc.field_1724 != null) {
         ThreadLocalRandom.current().nextInt(14);
         if (MinecraftClientAccess17.getWorld(mc) != null) {
            this.updateState8();
            boolean booleanValue = getTriggerCooldown(this).tickDelay();
            if (this.booleanState2) {
               if (!booleanValue) {
                  ThreadLocalRandom.current().nextInt(4);
                  this.updateState6();
               } else {
                  class_304 forwardKey = MinecraftClientAccess17.getForwardKey(mc.field_1690);
                  forwardKey.method_23481(false);
                  class_746 player18 = MinecraftClientAccess17.getPlayer(mc);
                  player18.method_5728(false);
               }
            }

            if (getTriggerCooldown(this).isRecovering()) {
               return;
            }

            ThreadLocalRandom.current().nextInt(14);
            if (MinecraftClientAccess17.getCurrentScreen(mc) != null) {
               this.updateState6();
               this.resetIntState2();
               this.updateState7();
               return;
            }

            this.updateState3();
            return;
         }
      }
   }

   public static DecimalSetting getCritDistanceSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.critDistanceSetting;
   }

   public TriggerBotModule() {
      super("Trigger Bot", "Automatically attacking opponents you're looking at", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Prioritized", "None"};
      this.critTimingSetting = new ChoiceSetting("Crit Timing", "Prioritized", stringArray);
      this.critAssistSetting = new BooleanSetting("Crit Assist", true);
      this.critDistanceSetting = new DecimalSetting("Crit Distance", 2.2, 0.0, 3.0, 1);
      this.onlyCritsSetting = new BooleanSetting("Only Crits", false);
      String[] stringArray2 = new String[]{"Anyone", "Last Hit"};
      this.targetModeSetting = new ChoiceSetting("Target Mode", "Anyone", stringArray2);
      this.cooldownSetting = new DoubleRangeSetting("Cooldown", 0.0, 100.0, 90.0, 100.0, 1.0);
      this.initialHitDelaySetting = new DecimalSetting("Initial Hit Delay", 0.0, 0.0, 5.0, 0);
      this.onlyWhenNotDamagedSetting = new BooleanSetting("Only When Not Damaged", true);
      this.weaponOnlySetting = new BooleanSetting("Weapon Only", false);
      this.onlyOnClickSetting = new BooleanSetting("Only On Click", false);
      this.playersOnlySetting = new BooleanSetting("Players Only", true);
      this.hitInvisiblePlayersSetting = new BooleanSetting("Hit Invisible Players", false);
      this.distanceCheckSetting = new BooleanSetting("Distance Check", false);
      this.distanceRangeSetting = new DoubleRangeSetting("Distance Range", 0.0, 3.0, 0.0, 3.0, 0.01);
      this.antiSweepSetting = new BooleanSetting("Anti Sweep", false);
      this.unshieldSetting = new BooleanSetting("Unshield", false);
      this.ignoreShieldsSetting = new BooleanSetting("Ignore Shields", false);
      this.combatTargetTracker = new CombatTargetTracker();
      this.attackRangeTimer = new AttackRangeTimer();
      this.triggerCooldown = new TriggerCooldown();
      this.shieldAttackState = ShieldAttackState.IDLE;
      this.id = Integer.MIN_VALUE;
      this.intState = -1;
      this.addSetting(this.playersOnlySetting);
      this.addSetting(this.hitInvisiblePlayersSetting);
      this.addSetting(this.weaponOnlySetting);
      this.addSetting(this.targetModeSetting);
      this.addSetting(this.spearReachSetting);
      this.addSetting(this.distanceCheckSetting);
      this.addSetting(this.distanceRangeSetting);
      this.distanceRangeSetting.setVisibility(() -> this.distanceCheckSetting.isOn());
      this.addSetting(this.onlyOnClickSetting);
      this.addSetting(this.onlyWhenNotDamagedSetting);
      this.addSetting(this.cooldownSetting);
      this.addSetting(this.initialHitDelaySetting);
      this.addSetting(this.critTimingSetting);
      this.addSetting(this.critAssistSetting);
      this.addSetting(this.critDistanceSetting);
      this.addSetting(this.onlyCritsSetting);
      this.addSetting(this.antiSweepSetting);
      this.addSetting(this.unshieldSetting);
      this.addSetting(this.ignoreShieldsSetting);
      this.critAssistSetting.setVisibility(() -> this.equals());
   }

   @Override
   public void onEnable() {
      this.updateState4();
   }

   public static BooleanSetting getHitInvisiblePlayersSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.hitInvisiblePlayersSetting;
   }

   public static DoubleRangeSetting getDistanceRangeSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.distanceRangeSetting;
   }

   private void updateState2() {
      if (getBooleanState(this)) {
         ThreadLocalRandom.current().nextInt(13);
         ThreadLocalRandom.current().nextInt(5);
         if (MinecraftClientAccess17.getPlayer(mc) != null && this.checkCondition()) {
            MinecraftClientAccess17.getOptions(mc).field_1904.method_23481(true);
            if (mc.field_1771 <= 0) {
               InventorySynchronization.updateStateForMinecraftClient4(mc);
            }
         }
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      this.shieldAttackState = ShieldAttackState.IDLE;
      setId(this, Integer.MIN_VALUE);
      this.deadlineMillis = 0L;
      this.booleanState = false;
   }

   public static BooleanSetting getAntiSweepSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.antiSweepSetting;
   }

   public static ShieldAttackState getShieldAttackState(TriggerBotModule triggerBotModule) {
      return triggerBotModule.shieldAttackState;
   }

   public static ShieldAttackState getIDLE() {
      return ShieldAttackState.IDLE;
   }

   private void updateState3() {
      if (!CombatActionCoordinator.checkCondition() && !this.checkCondition6()) {
         byte byteValue;
         label117: {
            if (!mc.field_1724.method_6039() && !MinecraftClientAccess17.getPlayer(mc).method_6115()) {
               byteValue = 13;
               ThreadLocalRandom.current().nextInt(12);
               if (!this.checkCondition4()) {
                  byteValue = 0;
                  break label117;
               }
            }

            byteValue = 1;
         }

         byte byteValue2 = byteValue;
         if (this.unshieldSetting.isOn() && this.testLivingEntity3(MinecraftClientAccess17.getPlayer(mc))) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue3 = byteValue;
         if (byteValue2 == 0 || byteValue3 != 0) {
            class_3966 entityHitResult = this.computeEntityHitResult();
            if (entityHitResult == null) {
               this.reset();
            } else if (entityHitResult.method_17782() instanceof class_1309 var4) {
               if (!this.testLivingEntity(var4) || !this.testLivingEntity7(var4)) {
                  this.reset();
               } else if (!this.testEntityHitResult2(entityHitResult, this.computeDouble2())) {
                  this.reset();
               } else if (this.testEntityHitResult(entityHitResult) && (!getAntiSweepSetting(this).isOn() || !this.testLivingEntity6(var4))) {
                  if (!getAttackRangeTimer(this).advanceAndCheckLimit(var4, getInitialHitDelaySetting(this).getRoundedValue())
                     && this.intState != MinecraftClientAccess17.getPlayer(mc).field_6012
                     && (!getOnlyWhenNotDamagedSetting(this).isOn() || MinecraftClientAccess17.getHurtTime(var4) <= 0)) {
                     if (getOnlyOnClickSetting(this).isOn()) {
                        if (!this.checkCondition8()) {
                           return;
                        }

                        byteValue = 8;
                        ThreadLocalRandom.current().nextInt(4);
                     }

                     if (this.testLivingEntity3(var4) && !this.ignoreShieldsSetting.isOn() && this.checkCondition3()) {
                        this.updateStateForLivingEntity2(var4);
                        if (AutoStunModule.booleanState) {
                           return;
                        }
                     }

                     if (this.testLivingEntity2(var4) && (!this.onlyCritsSetting.isOn() || this.checkCondition2()) && !this.testLivingEntity8(var4)) {
                        if (byteValue3 != 0 && byteValue2 != 0) {
                           this.updateStateForLivingEntity3(var4);
                        } else if (this.testLivingEntity3(var4) && !this.ignoreShieldsSetting.isOn()) {
                           this.updateStateForLivingEntity2(var4);
                        } else if (!this.testLivingEntity5(var4)) {
                           this.updateStateForLivingEntity(var4);
                        }
                     }
                  }
               } else {
                  this.reset();
               }
            } else {
               this.reset();
            }
         }
      }
   }

   private double computeDouble() {
      double doubleValue = MathUtils.computeDouble(getCooldownSetting(this).getLowerValue2(), getCooldownSetting(this).getUpperValue3());
      return doubleValue / 100.0;
   }

   public static boolean getBooleanState32(TriggerBotModule triggerBotModule) {
      return triggerBotModule.booleanState3;
   }

   private boolean testLivingEntity6(class_1309 livingEntity) {
      if (MinecraftClientAccess17.getPlayer(mc) != null && MinecraftClientAccess17.getWorld(mc) != null) {
         class_238 boundingBox = mc.field_1724.method_5829();
         class_238 box = boundingBox.method_1009(1.0, 0.25, 1.0);
         Iterator iterator = MinecraftClientAccess17.getWorld(mc).method_8335(MinecraftClientAccess17.getPlayer(mc), box).iterator();

         while (true) {
            if (!iterator.hasNext()) {
               ThreadLocalRandom.current().nextInt(14);
               return false;
            }

            ThreadLocalRandom.current().nextInt(3);
            class_1297 entity = (class_1297)iterator.next();
            if (entity instanceof class_1309 var5 && var5 != livingEntity && var5.method_5805() && !var5.method_31481()) {
               if (!(var5 instanceof class_1657 playerEntity)) {
                  ThreadLocalRandom.current().nextInt(4);
                  break;
               }

               if (!FriendManager.testPlayerEntity(playerEntity)) {
                  break;
               }

               ThreadLocalRandom.current().nextInt(10);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void updateState4() {
      setClientWorld(this, null);
      this.booleanState3 = false;
      this.intState = -1;
      this.resetIntState2();
      this.updateState6();
      this.triggerCooldown.clear();
      this.updateState7();
      this.reset();
   }

   public static void setShieldAttackState(TriggerBotModule triggerBotModule, ShieldAttackState shieldAttackState2) {
      triggerBotModule.shieldAttackState = shieldAttackState2;
   }

   private void updateState5() {
      if (!this.booleanState2) {
         this.booleanState2 = true;
         this.booleanState4 = this.testKeyBinding(MinecraftClientAccess17.getForwardKey(mc.field_1690));
         mc.field_1690.field_1894.method_23481(false);
         class_746 player10 = MinecraftClientAccess17.getPlayer(mc);
         player10.method_5728(false);
         getTriggerCooldown(this).beginDelay();
      }
   }

   private double computeDouble2() {
      if (this.spearReachSetting.isOn()) {
         if (mc.field_1724 != null) {
            class_746 player = mc.field_1724;
            return HeldItemOverride.computeDoubleForClientPlayerEntity(player, 4.5);
         }

         ThreadLocalRandom.current().nextInt(13);
      }

      return 3.0;
   }

   public static ShieldAttackState getATTACK() {
      return ShieldAttackState.ATTACK;
   }

   private boolean testEntityHitResult(class_3966 entityHitResult) {
      if (!getDistanceCheckSetting(this).isOn()) {
         return true;
      }

      if (mc.field_1724 != null) {
         if (entityHitResult != null) {
            double doubleValue = MinecraftClientAccess17.getPlayer(mc).method_33571().method_1022(entityHitResult.method_17784());
            double doubleValue2 = Math.min(this.distanceRangeSetting.getLowerValue2(), getDistanceRangeSetting(this).getUpperValue3());
            double doubleValue3 = Math.max(this.distanceRangeSetting.getLowerValue2(), this.distanceRangeSetting.getUpperValue3());
            if (doubleValue >= doubleValue2) {
               if (doubleValue <= doubleValue3) {
                  return true;
               }

               ThreadLocalRandom.current().nextInt(11);
            }

            return false;
         }

         ThreadLocalRandom.current().nextInt(8);
      }

      return false;
   }

   private boolean checkCondition6() {
      if (this.shieldAttackState == ShieldAttackState.IDLE) {
         return false;
      }

      if (CombatActionCoordinator.checkCondition()) {
         return true;
      }

      if (mc.field_1724 != null
         && MinecraftClientAccess17.getWorld(mc) != null
         && mc.field_1761 != null
         && MinecraftClientAccess17.getCurrentScreen(mc) == null) {
         long longValue = System.currentTimeMillis();
         if (longValue > this.deadlineMillis) {
            this.updateState7();
            return true;
         }

         class_1309 livingEntity = this.computeLivingEntity();
         if (livingEntity == null) {
            this.updateState2();
            return true;
         }

         switch (getShieldAttackState(this)) {
            case LOWER_SHIELD:
               this.updateState();
               if (!this.testLivingEntity3(mc.field_1724) && !mc.field_1724.method_6115()) {
                  this.shieldAttackState = ShieldAttackState.ATTACK;
                  this.deadlineMillis = longValue + 325L;
               }
               break;
            case ATTACK:
               if (this.testLivingEntity3(MinecraftClientAccess17.getPlayer(mc)) || mc.field_1724.method_6115()) {
                  this.updateState();
                  return true;
               }

               class_3966 entityHitResult = this.computeEntityHitResult();
               if (entityHitResult != null
                  && entityHitResult.method_17782() == livingEntity
                  && this.testEntityHitResult2(entityHitResult, this.computeDouble2())
                  && this.testEntityHitResult(entityHitResult)
                  && (!getAntiSweepSetting(this).isOn() || !this.testLivingEntity6(livingEntity))) {
                  if (!this.testLivingEntity2(livingEntity)) {
                     return true;
                  }

                  if (this.testLivingEntity3(livingEntity) && !this.ignoreShieldsSetting.isOn()) {
                     this.updateStateForLivingEntity2(livingEntity);
                  } else if (!this.testLivingEntity5(livingEntity)) {
                     this.updateStateForLivingEntity(livingEntity);
                  }

                  if (getBooleanState(this)) {
                     if (this.checkCondition()) {
                        ThreadLocalRandom.current().nextInt(9);
                        setShieldAttackState(this, ShieldAttackState.RAISE_SHIELD);
                        setDeadlineMillis(this, longValue + 325L);
                        break;
                     }
                  } else {
                     ThreadLocalRandom.current().nextInt(6);
                  }

                  this.updateState2();
                  break;
               }

               this.updateState7();
               return true;
            case RAISE_SHIELD:
               this.updateState2();
         }

         return true;
      } else {
         this.updateState7();
         return true;
      }
   }

   public static AttackRangeTimer getAttackRangeTimer(TriggerBotModule triggerBotModule) {
      return triggerBotModule.attackRangeTimer;
   }

   public static void setBooleanState(TriggerBotModule triggerBotModule, boolean booleanState5) {
      triggerBotModule.booleanState = booleanState5;
   }

   private boolean testLivingEntity7(class_1309 livingEntity) {
      return getCombatTargetTracker(this).computeLivingEntityForLivingEntity3(livingEntity, this.targetModeSetting.equals("Last Hit")) == livingEntity;
   }

   private boolean checkCondition7() {
      if (!MinecraftClientAccess17.getPlayer(mc).method_24828() && !MinecraftClientAccess17.getPlayer(mc).method_6128()) {
         byte byteValue = 13;
         ThreadLocalRandom.current().nextInt(9);
         if (MinecraftClientAccess17.getPlayer(mc).field_6017 >= 1.5 && mc.field_1724.method_18798().field_1351 < -1.0E-4) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue2 = byteValue;
         if (byteValue2 == 0 && getIntState2(this) < 10) {
            setIntState2(this, getIntState2(this) + 1);
            return true;
         } else {
            this.resetIntState2();
            return false;
         }
      } else {
         this.resetIntState2();
         return false;
      }
   }

   private CriticalHitState createCriticalHitState(class_1309 livingEntity) {
      return new CriticalHitState(
         true,
         this.critAssistSetting.isOn(),
         this.testLivingEntity4(livingEntity),
         MinecraftClientAccess17.getPlayer(mc).method_5624(),
         this.checkCondition5(),
         this.checkCondition2(),
         MinecraftClientAccess17.getY(MinecraftClientAccess17.getPlayer(mc).method_18798()) < -1.0E-4,
         this.testKeyBinding(MinecraftClientAccess17.getForwardKey(mc.field_1690)),
         this.testKeyBinding(MinecraftClientAccess17.getOptions(mc).field_1903)
      );
   }

   private boolean testEntityHitResult2(class_3966 entityHitResult, double doubleValue) {
      if (MinecraftClientAccess17.getPlayer(mc) != null) {
         if (entityHitResult != null) {
            double doubleValue2 = MinecraftClientAccess17.getPlayer(mc).method_33571().method_1022(entityHitResult.method_17784());
            if (doubleValue2 <= doubleValue + 1.0E-4) {
               ThreadLocalRandom.current().nextInt(16);
               return true;
            }

            ThreadLocalRandom.current().nextInt(12);
         } else {
            ThreadLocalRandom.current().nextInt(15);
         }
      }

      return false;
   }

   public static void setDeadlineMillis(TriggerBotModule triggerBotModule, long deadlineMillis2) {
      triggerBotModule.deadlineMillis = deadlineMillis2;
   }

   private void updateStateForLivingEntity2(class_1309 livingEntity) {
      if (!MinecraftClientAccess17.getBooleanState()) {
         this.testLivingEntity5(livingEntity);
      }
   }

   private void updateStateForLivingEntity3(class_1309 livingEntity) {
      if (mc.field_1724 != null && MinecraftClientAccess17.getInteractionManager(mc) != null) {
         if (livingEntity != null) {
            int intValue;
            if (this.checkCondition4() && this.checkCondition()) {
               intValue = 21;
               ThreadLocalRandom.current().nextInt(17);
               intValue = 1;
            } else {
               intValue = 22;
               ThreadLocalRandom.current().nextInt(17);
               intValue = 0;
            }

            setBooleanState(this, (boolean)intValue);
            class_304 useKey2 = MinecraftClientAccess17.getUseKey(MinecraftClientAccess17.getOptions(mc));
            intValue = 1697428678;
            useKey2.method_23481(false);
            MinecraftClientAccess17.getInteractionManager(mc).method_2897(MinecraftClientAccess17.getPlayer(mc));
            setShieldAttackState(this, ShieldAttackState.LOWER_SHIELD);
            this.id = livingEntity.method_5628();
            long longValue = System.currentTimeMillis();
            this.deadlineMillis = longValue + 325L;
            return;
         }

         ThreadLocalRandom.current().nextInt(16);
      }
   }

   private void resetIntState2() {
      this.intState2 = 0;
   }

   private void updateState6() {
      this.triggerCooldown.clearDelay();
      if (this.booleanState2) {
         this.booleanState2 = false;
         class_304 forwardKey = mc.field_1690.field_1894;
         byte byteValue;
         if (this.booleanState4 && this.testKeyBinding(MinecraftClientAccess17.getForwardKey(MinecraftClientAccess17.getOptions(mc)))) {
            byteValue = 1;
         } else {
            byteValue = 0;
            ThreadLocalRandom.current().nextInt(15);
         }

         forwardKey.method_23481(byteValue != 0);
      }
   }

   public static BooleanSetting getOnlyWhenNotDamagedSetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.onlyWhenNotDamagedSetting;
   }

   public static DecimalSetting getInitialHitDelaySetting(TriggerBotModule triggerBotModule) {
      return triggerBotModule.initialHitDelaySetting;
   }

   private boolean testLivingEntity8(class_1309 livingEntity) {
      if (getCritTimingSetting(this).equals("Prioritized") && this.testLivingEntity4(livingEntity)) {
         int intState22 = 8;
         ThreadLocalRandom.current().nextInt(4);
         if (this.critAssistSetting.isOn() && !mc.field_1724.method_24828()) {
            int var4 = 4;
            ThreadLocalRandom.current().nextInt(3);
            if (this.checkCondition5() && MinecraftClientAccess17.getPlayer(mc).method_18798().field_1351 >= -1.0E-4) {
               setIntState2(this, this.intState2 + 1);
               int var7 = true;
               return true;
            }
         }

         if (this.testItemStack2(MinecraftClientAccess17.getPlayer(mc).method_6047())) {
            int var6 = 10;
            ThreadLocalRandom.current().nextInt(7);
            return this.checkCondition7();
         }

         AttackWaitState attackWaitState = CriticalHitTiming.computeAttackWaitStateForCriticalHitState(this.createCriticalHitState(livingEntity));
         if (attackWaitState != AttackWaitState.SWING) {
            intState22 = getIntState2(this);
            if (intState22 < 10) {
               setIntState2(this, getIntState2(this) + 1);
               if (attackWaitState == AttackWaitState.RELEASE_AND_WAIT) {
                  this.updateState5();
               }

               return true;
            }
         }

         this.resetIntState2();
         return false;
      } else {
         this.resetIntState2();
         return false;
      }
   }

   private boolean testItemStack2(class_1799 itemStack) {
      if (itemStack != null && !itemStack.method_7960()) {
         if (itemStack.method_7909() instanceof class_9362) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(5);
      }

      return false;
   }

   public static CombatTargetTracker getCombatTargetTracker(TriggerBotModule triggerBotModule) {
      return triggerBotModule.combatTargetTracker;
   }

   private boolean checkCondition8() {
      int intValue = GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), 0);
      byte byteValue;
      if (intValue == 1) {
         byteValue = 16;
         ThreadLocalRandom.current().nextInt(12);
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   private void updateState7() {
      this.updateState2();
   }

   private void updateState8() {
      class_638 world = MinecraftClientAccess17.getWorld(mc);
      if (!getBooleanState32(this) || this.clientWorld != world) {
         this.updateState4();
         setClientWorld(this, world);
         setBooleanState3(this, true);
      }
   }
}
