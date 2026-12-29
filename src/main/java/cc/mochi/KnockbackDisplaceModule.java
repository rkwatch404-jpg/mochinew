package cc.mochi;

import cc.mochi.event.impl.network.DisconnectEvent;
import cc.mochi.event.impl.player.MovementSendEvent;
import cc.mochi.event.impl.player.TickEvent;
import cc.mochi.event.impl.world.WorldChangeEvent;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.client.player.LocalPlayer;

public final class KnockbackDisplaceModule extends Module implements AttackInputBlocker, AttackTargetBlocker {
   private float floatState;
   private final DoubleSetting customOffsetSetting;
   private float floatState2;
   private float floatState3;
   private static KnockbackDisplaceModule knockbackDisplaceModule;
   private int counter;
   private float floatState4;
   private final BooleanSetting hideFlickSetting;
   private final ChoiceSetting triggerSetting = new ChoiceSetting("Trigger", "On Attack", "On Attack", "On Key");
   private boolean booleanState;
   private int counter2;
   private KnockbackCandidate knockbackCandidate;
   private int intState;
   private final DoubleSetting predictionTicksSetting;
   private float floatState5;
   private KnockbackDisplaceState knockbackDisplaceState;
   private boolean booleanState2;
   private float floatState6;
   private KnockbackSimulationInput knockbackSimulationInput;
   private final DoubleSetting holdTicksSetting;
   private int intState2;
   private final BooleanSetting powderSnowSetting;
   private final BooleanSetting fireAndCampfiresSetting;
   private final DoubleSetting smoothnessSetting;
   private final KeybindSetting activationKeySetting = new KeybindSetting("Activation Key", -1, false);
   private final BooleanSetting cobwebsSetting;
   private final BooleanSetting kBHitSetting;
   private Player playerEntity;
   private final BooleanSetting waitForChargeSetting;
   private HazardPreferences hazardPreferences;
   private WorldHazardView worldHazardView;
   private final BooleanSetting spearReachSetting;
   private boolean booleanState3;
   private boolean booleanState4;
   private final BooleanSetting voidSetting;
   private float floatState7;
   private RotationProfile rotationProfile;
   private int intState3;
   private final ChoiceSetting smartPrioritySetting;
   private final BooleanSetting contactHazardsSetting;
   private double doubleState;
   private boolean booleanState5;
   private final ChoiceSetting rotationSetting;
   private final HumanizedRandom humanizedRandom;
   private boolean booleanState6;
   private final BooleanSetting lavaSetting;
   private final ChoiceSetting directionSetting;
   private final BooleanSetting damagingFallsSetting;
   private final DoubleSetting flickSpeedSetting;
   private final BooleanSetting weaponOnlySetting;

   public static void setKnockbackSimulationInput(KnockbackDisplaceModule knockbackDisplaceModule2, KnockbackSimulationInput knockbackSimulationInput2) {
      knockbackDisplaceModule2.knockbackSimulationInput = knockbackSimulationInput2;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState8(true);
      this.booleanState2 = false;
   }

   public static float getFloatState(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState;
   }

   public static BooleanSetting getVoidSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.voidSetting;
   }

   public static float getFloatState7(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState7;
   }

   public static void setBooleanState(KnockbackDisplaceModule knockbackDisplaceModule2, boolean booleanState7) {
      knockbackDisplaceModule2.booleanState = booleanState7;
   }

   private boolean checkCondition() {
      if (mc.player.internalSetAbsorptionAmount(this.playerEntity) && getKnockbackCandidate(this) != null && getWorldHazardView(this) != null) {
         return getBooleanState6(this)
               || BlockInteractUtils.computeHitResult(this.computeFloat(), this.floatState3, this.doubleState) instanceof EntityHitResult var2
                  && var2.getEntity() == getPlayerEntity(this)
            ? KnockbackSimulator.testKnockbackSimulationInput(
               this.computeKnockbackSimulationInput(false), getWorldHazardView(this), getFloatState7(this), this.knockbackCandidate.getHazard2()
            )
            : false;
      } else {
         return false;
      }
   }

   public static void setFloatState2(KnockbackDisplaceModule knockbackDisplaceModule2, float floatState22) {
      knockbackDisplaceModule2.floatState2 = floatState22;
   }

   private int computeInt(float floatValue) {
      double floatValue2 = floatValue;
      double doubleValue32 = 0.0;

      int intValue;
      for (intValue = 0; floatValue2 > 3.0 && intValue < 60; intValue++) {
         double doubleValue3 = this.computeDouble(floatValue2, doubleValue32, 0.95);
         floatValue2 -= doubleValue3;
         doubleValue32 = doubleValue3;
      }

      return intValue;
   }

   private void updateState() {
      if (MovementInputOverride.checkCondition(this, MinecraftClientAccess40.getTRUE(), null, null, MinecraftClientAccess40.getTRUE(), null)) {
         ThreadLocalRandom.current().nextInt(4);
         this.intState2 = getIntState(this);
      }
   }

   public static Player getPlayerEntity(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.playerEntity;
   }

   private boolean checkCondition2() {
      ItemStack mainHandStack = MinecraftClientAccess40.getPlayer(mc).getMainHandItem();
      return mainHandStack.lambda$static$2(MinecraftClientAccess40.getSWORDS()) || mainHandStack.lambda$static$2(MinecraftClientAccess40.getAXES());
   }

   private boolean checkCondition3() {
      if (this.equals3()) {
         if (this.knockbackCandidate != null && getKnockbackSimulationInput(this) != null) {
            double bonus = this.knockbackSimulationInput.getBonus();
            if (bonus > 0.0) {
               return true;
            }
         }

         return false;
      } else {
         if (!this.equals3() && Math.abs(this.floatState2) < 1.0F) {
            return false;
         }

         if (!getBooleanState6(this) && !this.checkCondition7()) {
            if (this.kBHitSetting.isOn()) {
               if (this.checkCondition8()) {
                  return true;
               }

               ThreadLocalRandom.current().nextInt(12);
            }

            return false;
         } else {
            return true;
         }
      }
   }

   public static BooleanSetting getWeaponOnlySetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.weaponOnlySetting;
   }

   private boolean testPlayerEntity(Player playerEntity2) {
      if (playerEntity2 != null && this.booleanState2) {
         ThreadLocalRandom.current().nextInt(8);
         this.booleanState6 = getSpearReachSetting(this).isOn()
            && playerEntity2.getBoundingBox().hasNaN(MinecraftClientAccess40.getPlayer(mc).getEyePosition()) > 9.0;
         double doubleState2;
         if (getBooleanState6(this)) {
            ThreadLocalRandom.current().nextInt(3);
            ThreadLocalRandom.current().nextInt(13);
            doubleState2 = HeldItemOverride.computeDoubleForClientPlayerEntity(MinecraftClientAccess40.getPlayer(mc), 4.5);
         } else {
            doubleState2 = 3.0;
         }

         this.doubleState = doubleState2;
         if (this.testPlayerEntity3(playerEntity2)) {
            ThreadLocalRandom.current().nextInt(6);
            if (CombatActionCoordinator.testCombatActionOwner(CombatActionOwner.KNOCKBACK)) {
               setFloatState2(this, this.computeFloat2());
               setPlayerEntity(this, playerEntity2);
               if (this.equals3()) {
                  ThreadLocalRandom.current().nextInt(17);
                  if (!this.checkCondition6()) {
                     CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.KNOCKBACK);
                     this.playerEntity = null;
                     this.knockbackCandidate = null;
                     setWorldHazardView(this, null);
                     setKnockbackSimulationInput(this, null);
                     setHazardPreferences(this, null);
                     this.intState3 = -1;
                     this.updateState12();
                     return false;
                  }
               }

               if (!this.checkCondition3()) {
                  CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.KNOCKBACK);
                  this.playerEntity = null;
                  this.updateState12();
                  return false;
               }

               setPlayerEntity(this, playerEntity2);
               this.intState = 0;
               this.floatState = 0.0F;
               RotationProfile rotationProfile2 = RotationProfile.createRotationProfile().withMaxRotationSpeed(3600.0);
               RotationProfile rotationProfile3 = rotationProfile2.computeRotationProfile10(1.0)
                  .withSilentAim(this.rotationSetting.equals("Silent"))
                  .computeRotationProfile7(true)
                  .computeRotationProfile4(0.0);
               this.rotationProfile = rotationProfile3.computeRotationProfile3(0.0).computeRotationProfile9(0L);
               this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.ARMED);
               this.updateState10();
               return true;
            }
         }

         this.updateState12();
         return false;
      } else {
         return false;
      }
   }

   public static KnockbackDisplaceState getKnockbackDisplaceState(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.knockbackDisplaceState;
   }

   public static void setWorldHazardView(KnockbackDisplaceModule knockbackDisplaceModule2, WorldHazardView worldHazardView2) {
      knockbackDisplaceModule2.worldHazardView = worldHazardView2;
   }

   public static void setBooleanState5(KnockbackDisplaceModule knockbackDisplaceModule2, boolean booleanState52) {
      knockbackDisplaceModule2.booleanState5 = booleanState52;
   }

   public static int getIntState(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.intState;
   }

   private double computeDouble(double doubleValue, double doubleValue2, double doubleValue3) {
      double doubleValue4 = getFlickSpeedSetting(this).getValue() * 0.05;
      double value = this.smoothnessSetting.getValue();
      double doubleValue5 = Math.min(doubleValue, doubleValue4);
      if (value > 0.0) {
         double doubleValue6 = doubleValue * (1.0 - 0.75 * value * doubleValue3);
         double doubleValue7 = doubleValue - doubleValue6;
         if (doubleValue7 > 6.0) {
            doubleValue5 = Math.min(doubleValue5, doubleValue6);
         }

         double doubleValue8 = Math.max(doubleValue2 * (1.6 + 2.0 * (1.0 - value)), doubleValue4 * (1.0 - 0.7 * value));
         doubleValue5 = Math.min(doubleValue5, doubleValue8);
      }

      return Math.max(doubleValue5, Math.min(doubleValue, 0.5));
   }

   public static double getDoubleState(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.doubleState;
   }

   public static boolean checkCondition4() {
      KnockbackDisplaceModule knockbackDisplaceModule2 = getKnockbackDisplaceModule();
      return knockbackDisplaceModule2 != null
         && knockbackDisplaceModule2.isEnabled()
         && getSpearReachSetting(knockbackDisplaceModule2).isOn()
         && knockbackDisplaceModule2.shouldBlockAttackInput();
   }

   public static BooleanSetting getContactHazardsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.contactHazardsSetting;
   }

   public static BooleanSetting getCobwebsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.cobwebsSetting;
   }

   private void updateState2() {
      this.updateState8(false);
   }

   public static void setFloatState4(KnockbackDisplaceModule knockbackDisplaceModule2, float floatState42) {
      knockbackDisplaceModule2.floatState4 = floatState42;
   }

   public static int getCounter(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.counter;
   }

   public static DoubleSetting getHoldTicksSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.holdTicksSetting;
   }

   public static boolean getBooleanState4(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.booleanState4;
   }

   private boolean checkCondition5() {
      return AttackActions.testMinecraftClient4(mc, getPlayerEntity(this), "combat.attack.knockbackDisplace");
   }

   public static float getFloatState4(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState4;
   }

   public static ChoiceSetting getTriggerSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.triggerSetting;
   }

   public static KnockbackDisplaceState getARMED() {
      return KnockbackDisplaceState.ARMED;
   }

   private Boolean equals() {
      return this.triggerSetting.equals("On Key");
   }

   private Player computePlayerEntity() {
      Player playerEntity2 = this.computePlayerEntity2();
      if (playerEntity2 == null && this.spearReachSetting.isOn()) {
         Player playerEntity3;
         if (HeldItemOverride.computeLivingEntityForClientPlayerEntity(mc.player, true, 4.5) instanceof Player livingEntity2) {
            playerEntity3 = livingEntity2;
         } else {
            playerEntity3 = null;
            ThreadLocalRandom.current().nextInt(8);
         }

         return playerEntity3;
      } else {
         return playerEntity2;
      }
   }

   public static KnockbackSimulationInput getKnockbackSimulationInput(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.knockbackSimulationInput;
   }

   private float computeFloat() {
      return this.computeFloatForPlayerEntity2(this.playerEntity);
   }

   public static float getFloatState6(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState6;
   }

   private void updateState3() {
      if (getCounter(this) > getHoldTicksSetting(this).getValue()) {
         this.updateState2();
      } else {
         this.updateState6();
      }
   }

   public static KnockbackCandidate getKnockbackCandidate(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.knockbackCandidate;
   }

   public static void setRotationProfile(KnockbackDisplaceModule knockbackDisplaceModule2, RotationProfile rotationProfile2) {
      knockbackDisplaceModule2.rotationProfile = rotationProfile2;
   }

   public static KnockbackDisplaceState getIDLE() {
      return KnockbackDisplaceState.IDLE;
   }

   @Override
   public boolean checkCondition15() {
      return true;
   }

   private KnockbackSimulationInput computeKnockbackSimulationInput(boolean booleanValue) {
      if (this.playerEntity != null
         && !getPlayerEntity(this).isPassenger()
         && !getPlayerEntity(this).isFallFlying()
         && !getPlayerEntity(this).getAbilities().flying
         && !getPlayerEntity(this).isSpectator()
         && !MinecraftClientAccess40.getInvulnerable(this.playerEntity.getAbilities())) {
         byte byteValue = 22;
         ThreadLocalRandom.current().nextInt(15);
         if (!getPlayerEntity(this).isBlocking()
            && !getPlayerEntity(this).isInWater()
            && !this.playerEntity.isInLava()
            && !getPlayerEntity(this).onClimbable()
            && !this.playerEntity.lambda$readAdditionalSaveData$5(MinecraftClientAccess40.getLEVITATION())) {
            if (!this.playerEntity.lambda$readAdditionalSaveData$5(MobEffects.SLOW_FALLING)) {
               if (this.playerEntity.hurtTime <= 0
                  && MinecraftClientAccess40.getPlayer(mc).isAlive()
                  && (!this.weaponOnlySetting.isOn() || this.checkCondition2())) {
                  ItemStack itemStack = MinecraftClientAccess40.getPlayer(mc).getMainHandItem();
                  if (getBooleanState6(this)) {
                     int intValue = HeldItemOverride.computeIntForClientPlayerEntity(mc.player);
                     if (intValue < 0) {
                        return null;
                     }

                     itemStack = mc.player.getInventory().lambda$hasAnyOf$0(intValue);
                  }

                  int intValue2;
                  label80: {
                     intValue2 = EnchantmentUtils.computeIntForItemStack(itemStack, MinecraftClientAccess40.getKNOCKBACK());
                     if (booleanValue && this.kBHitSetting.isOn() && !this.checkCondition7()) {
                        byteValue = 5;
                        ThreadLocalRandom.current().nextInt(4);
                        if (this.checkCondition8()) {
                           byteValue = 1;
                           break label80;
                        }
                     }

                     byteValue = 0;
                  }

                  int byteValue2 = byteValue;
                  int intValue4 = !getBooleanState6(this) && (mc.player.isSprinting() || byteValue2 != 0) ? 1 : 0;
                  if (!booleanValue) {
                     float attackCooldownProgress = mc.player.permissions(0.5F);
                     if (attackCooldownProgress <= 0.9F) {
                        intValue4 = 0;
                     }
                  }

                  double doubleValue = KnockbackSimulator.computeDouble(
                     intValue2, mc.player.lambda$activeLocationDependentEnchantments$14(MinecraftClientAccess40.getATTACK_KNOCKBACK()), intValue4 != 0, this.booleanState6
                  );
                  if (!getPlayerEntity(this).getAbilities().mayfly && !getPlayerEntity(this).lambda$readAdditionalSaveData$5(MinecraftClientAccess40.getSLOW_FALLING())) {
                     byteValue = 1;
                  } else {
                     byteValue = 0;
                  }

                  int byteValue3 = byteValue;
                  Vec3 vec3d = EntityMotionTracker.computeVec3dForLivingEntity(getPlayerEntity(this));
                  return new KnockbackSimulationInput(
                     this.playerEntity.getBoundingBox(),
                     vec3d,
                     MinecraftClientAccess40.getPlayer(mc).position(),
                     getPlayerEntity(this).onGround(),
                     this.playerEntity.lambda$activeLocationDependentEnchantments$14(Attributes.KNOCKBACK_RESISTANCE),
                     doubleValue,
                     getPlayerEntity(this).getGravity(),
                     this.playerEntity.getMaxFallDistance(),
                     this.playerEntity.fallDistance,
                     byteValue3 != 0,
                     this.predictionTicksSetting.intValue()
                  );
               }
            } else {
               byteValue = 23;
               ThreadLocalRandom.current().nextInt(16);
            }
         }
      }

      return null;
   }

   public static ChoiceSetting getDirectionSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.directionSetting;
   }

   public static KnockbackDisplaceModule getKnockbackDisplaceModule() {
      return knockbackDisplaceModule;
   }

   public static HumanizedRandom getHumanizedRandom(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.humanizedRandom;
   }

   private void updateState4() {
      if (this.equals3() && !this.checkCondition6()) {
         this.updateState2();
      } else if (!this.checkCondition3()) {
         this.updateState9();
         this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.ARMED);
      } else {
         if (!this.equals3()) {
            this.floatState4 = this.computeFloat() + this.floatState2;
         }

         float floatValue = Mth.lengthSquared(getFloatState4(this) - getFloatState7(this));
         int intValue;
         if (!Float.isNaN(getFloatState5(this))
            && Math.abs(Mth.lengthSquared(getFloatState5(this) - this.floatState7)) <= 3.0F
            && Math.abs(floatValue) <= 20.0F) {
            intValue = 1;
         } else {
            intValue = 0;
         }

         int intValue2 = intValue;
         if (this.booleanState6) {
            int var11 = 7;
            ThreadLocalRandom.current().nextInt(5);
            intValue = HeldItemOverride.testClientPlayerEntity3(mc.player) ? 1 : 0;
         } else if (this.computeInt2() != 0 && getWaitForChargeSetting(this).isOn() && getIntState(this) < 20) {
            intValue = 0;
         } else {
            intValue = 1;
         }

         int intValue3 = intValue;
         byte var12;
         if (getIntState22(this) == getIntState(this) - 1 && !mc.player.isSprinting()) {
            var12 = 1;
         } else {
            var12 = 0;
         }

         int intValue4 = var12;
         if (intValue2 != 0 && intValue3 != 0 && (this.booleanState6 || this.checkCondition7() || intValue4 != 0)) {
            if (this.equals3() && !this.checkCondition()) {
               if (intValue4 != 0) {
                  this.updateState2();
               } else {
                  this.updateState9();
                  this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.ARMED);
               }

               return;
            }

            if (getBooleanState6(this) && !this.checkCondition10()) {
               this.updateState9();
               this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.ARMED);
            } else {
               if (!getBooleanState6(this)) {
                  this.checkCondition5();
               }

               this.updateState9();
               this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.HOLD);
            }
         } else {
            if (intValue2 == 0) {
               this.counter2++;
            }

            this.floatState5 = getFloatState4(this);
            if (intValue2 == 0) {
               this.updateState11(Math.abs(floatValue));
            }

            float floatValue2 = this.computeFloat3(Math.abs(floatValue));
            float floatValue3 = getFloatState7(this) + Math.signum(floatValue) * floatValue2;
            this.updateStateForSupplier(() -> computeFloat4(floatValue3));
            if (RotationManager.computeVec3d(this) == null) {
               if (!this.booleanState6 && !this.equals3()) {
                  this.checkCondition5();
               }

               this.updateState2();
            } else {
               int intValue5;
               label96: {
                  intValue5 = intValue2 == 0 && !(floatValue2 >= Math.abs(floatValue) - 0.001F) ? 0 : 1;
                  if (this.computeInt2() > 1) {
                     if (getWaitForChargeSetting(this).isOn() && getIntState(this) + 1 < 20) {
                        var12 = 0;
                        break label96;
                     }
                  } else {
                     var12 = 18;
                     ThreadLocalRandom.current().nextInt(15);
                  }

                  var12 = 1;
               }

               int intValue6 = var12;
               if (!getBooleanState6(this) && this.kBHitSetting.isOn() && intValue5 != 0 && intValue6 != 0 && !this.checkCondition7()) {
                  this.updateState();
               }
            }
         }
      }
   }

   public static void setPlayerEntity(KnockbackDisplaceModule knockbackDisplaceModule2, Player playerEntity2) {
      knockbackDisplaceModule2.playerEntity = playerEntity2;
   }

   public static boolean getBooleanState6(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.booleanState6;
   }

   @Override
   public void onEnable() {
      this.updateState8(false);
      this.booleanState2 = false;
      setBooleanState(this, this.checkCondition9());
   }

   public static int getIntState22(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.intState2;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState8(true);
      this.booleanState2 = false;
   }

   private void updateState5() {
      setFloatState(this, 0.0F);
      this.counter2 = 0;
      setFloatState5(this, Float.NaN);
      setBooleanState3(this, false);
      this.updateStateForKnockbackDisplaceState(KnockbackDisplaceState.TURNING);
      this.updateState4();
   }

   private boolean checkCondition6() {
      KnockbackSimulationInput knockbackSimulationInput2 = this.computeKnockbackSimulationInput(true);
      if (knockbackSimulationInput2 != null) {
         ThreadLocalRandom.current().nextInt(5);
         double bonus = knockbackSimulationInput2.getBonus();
         if (!(bonus <= 0.0) && !(knockbackSimulationInput2.getResistance2() >= 1.0)) {
            HazardPreferences hazardPreferences2 = new HazardPreferences(
               getVoidSetting(this).isOn(),
               getDamagingFallsSetting(this).isOn(),
               getCobwebsSetting(this).isOn(),
               this.lavaSetting.isOn(),
               this.fireAndCampfiresSetting.isOn(),
               getContactHazardsSetting(this).isOn(),
               getPowderSnowSetting(this).isOn(),
               this.smartPrioritySetting.getSelected()
            );
            if (this.intState == this.intState3) {
               ThreadLocalRandom.current().nextInt(6);
               if (knockbackSimulationInput2.equals(getKnockbackSimulationInput(this)) && hazardPreferences2.equals(getHazardPreferences(this))) {
                  return getKnockbackCandidate(this) != null;
               }
            }

            setIntState3(this, getIntState(this));
            setKnockbackSimulationInput(this, knockbackSimulationInput2);
            this.hazardPreferences = hazardPreferences2;
            double doubleValue = knockbackSimulationInput2.getBonus() + 0.2;
            double doubleValue2 = doubleValue * (1.0 - knockbackSimulationInput2.getResistance2());
            double doubleValue3 = 3.0 + doubleValue2 * 5.0 + knockbackSimulationInput2.getVelocity().projectedOn() * 4.0;
            this.worldHazardView = new WorldHazardView(mc.level, this.playerEntity, hazardPreferences2, doubleValue3);
            this.knockbackCandidate = KnockbackSimulator.computeKnockbackCandidateForKnockbackSimulationInput(
               knockbackSimulationInput2,
               getWorldHazardView(this),
               this.knockbackCandidate == null ? getFloatState7(this) : getKnockbackCandidate(this).getYaw()
            );
            if (getKnockbackCandidate(this) == null) {
               return false;
            }

            setFloatState4(this, RotationMath.computeFloat(getKnockbackCandidate(this).getYaw(), this.floatState7));
            setFloatState2(this, Mth.lengthSquared(this.floatState4 - this.computeFloat()));
            return true;
         }
      }

      return false;
   }

   private boolean checkCondition7() {
      ItemStack mainHandStack = mc.player.getMainHandItem();
      if (this.equals3()) {
         if (!mc.player.isSprinting() && EnchantmentUtils.computeIntForItemStack(mainHandStack, Enchantments.KNOCKBACK) <= 0) {
            double attributeValue = MinecraftClientAccess40.getPlayer(mc).lambda$activeLocationDependentEnchantments$14(Attributes.ATTACK_KNOCKBACK);
            if (!(attributeValue > 0.0)) {
               return false;
            }
         }

         return true;
      } else {
         if (!mc.player.isSprinting() && !EnchantmentUtils.testItemStack4(mainHandStack, mc.level, MinecraftClientAccess40.getKNOCKBACK())) {
            return false;
         }

         ThreadLocalRandom.current().nextInt(13);
         return true;
      }
   }

   private void updateState6() {
      Player playerEntity2 = this.playerEntity;
      this.updateStateForSupplier(() -> this.computeFloatForPlayerEntity(playerEntity2));
   }

   @Override
   public boolean shouldBlockAttackTarget(Entity entity) {
      if (!this.isWorldUnavailable() && mc.screen == null) {
         if (getKnockbackDisplaceState(this) != KnockbackDisplaceState.IDLE) {
            return true;
         }

         if (getTriggerSetting(this).equals("On Attack")) {
            if (entity instanceof Player entity2 && this.testPlayerEntity(entity2)) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(6);
         }

         return false;
      } else {
         return false;
      }
   }

   public static BooleanSetting getSpearReachSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.spearReachSetting;
   }

   public static KeybindSetting getActivationKeySetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.activationKeySetting;
   }

   public static boolean getBooleanState(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.booleanState;
   }

   public static void setFloatState(KnockbackDisplaceModule knockbackDisplaceModule2, float floatState8) {
      knockbackDisplaceModule2.floatState = floatState8;
   }

   public static WorldHazardView getWorldHazardView(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.worldHazardView;
   }

   private void updateState7() {
      if (this.booleanState4) {
         this.booleanState4 = false;
         OutgoingPacketQueue.getINSTANCE2().updateState4(this);
      }
   }

   public static HazardPreferences getHazardPreferences(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.hazardPreferences;
   }

   public static BooleanSetting getPowderSnowSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.powderSnowSetting;
   }

   public static void setBooleanState3(KnockbackDisplaceModule knockbackDisplaceModule2, boolean booleanState32) {
      knockbackDisplaceModule2.booleanState3 = booleanState32;
   }

   private boolean checkCondition8() {
      LocalPlayer player = mc.player;
      int foodLevel = player.getFoodData().setFoodLevel();
      if (foodLevel > 6 || MinecraftClientAccess40.getAllowFlying(player.getAbilities())) {
         if (!player.isUsingItem()) {
            if (!player.isShiftKeyDown()
               && !player.isFallFlying()
               && !player.isPassenger()
               && !player.isInWater()
               && !player.lambda$readAdditionalSaveData$5(MobEffects.BLINDNESS)
               && MovementInputOverride.checkCondition4(this)) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(8);
         }
      }

      return false;
   }

   public KnockbackDisplaceModule() {
      super(
         "Knockback Displace",
         "Flicks the server-facing look off the target for one hit, sending its knockback sideways or back towards you",
         ModuleCategory.COMBAT
      );
      String[] stringArray = new String[]{"Backward", "Left", "Right", "Custom", "Smart"};
      this.directionSetting = new ChoiceSetting("Direction", "Backward", stringArray);
      this.customOffsetSetting = new DoubleSetting("Custom Offset", -180.0, 180.0, 135.0, 1.0);
      String[] stringArray2 = new String[]{"Silent", "Legit"};
      this.rotationSetting = new ChoiceSetting("Rotation", "Silent", stringArray2);
      this.flickSpeedSetting = new DoubleSetting("Flick Speed", 360.0, 3600.0, 1440.0, 30.0);
      this.smoothnessSetting = new DoubleSetting("Smoothness", 0.0, 0.9, 0.5, 0.05);
      this.kBHitSetting = new BooleanSetting("KB Hit", true);
      this.hideFlickSetting = new BooleanSetting("Hide Flick", false);
      this.spearReachSetting = new BooleanSetting("Spear Reach", false);
      this.waitForChargeSetting = new BooleanSetting("Wait For Charge", true);
      this.holdTicksSetting = new DoubleSetting("Hold Ticks", 0.0, 10.0, 2.0, 1.0);
      this.weaponOnlySetting = new BooleanSetting("Weapon Only", true);
      String[] stringArray3 = new String[]{"Balanced", "Traps", "Damage"};
      this.smartPrioritySetting = new ChoiceSetting("Smart Priority", "Balanced", stringArray3);
      this.predictionTicksSetting = new DoubleSetting("Prediction Ticks", 0.0, 4.0, 1.0, 1.0);
      this.voidSetting = new BooleanSetting("Void", true);
      this.damagingFallsSetting = new BooleanSetting("Damaging Falls", true);
      this.cobwebsSetting = new BooleanSetting("Cobwebs", true);
      this.lavaSetting = new BooleanSetting("Lava", true);
      this.fireAndCampfiresSetting = new BooleanSetting("Fire And Campfires", true);
      this.contactHazardsSetting = new BooleanSetting("Contact Hazards", true);
      this.powderSnowSetting = new BooleanSetting("Powder Snow", true);
      this.knockbackDisplaceState = KnockbackDisplaceState.IDLE;
      this.floatState5 = Float.NaN;
      this.intState2 = Integer.MIN_VALUE;
      this.doubleState = 3.0;
      this.intState3 = -1;
      this.humanizedRandom = new HumanizedRandom();
      Setting[] settingArray = new Setting[]{
         this.triggerSetting,
         this.activationKeySetting,
         this.directionSetting,
         this.customOffsetSetting,
         this.rotationSetting,
         this.flickSpeedSetting,
         this.smoothnessSetting,
         this.kBHitSetting,
         this.hideFlickSetting,
         this.spearReachSetting,
         this.waitForChargeSetting,
         this.holdTicksSetting,
         this.weaponOnlySetting,
         this.smartPrioritySetting,
         this.predictionTicksSetting,
         this.voidSetting,
         this.damagingFallsSetting,
         this.cobwebsSetting,
         this.lavaSetting,
         this.fireAndCampfiresSetting,
         this.contactHazardsSetting,
         this.powderSnowSetting
      };
      this.addSettings(settingArray);
      this.activationKeySetting.setVisibility(() -> this.equals());
      this.customOffsetSetting.setVisibility(() -> this.equals2());
      Setting[] settingArray2 = new Setting[]{
         this.smartPrioritySetting,
         this.predictionTicksSetting,
         this.voidSetting,
         this.damagingFallsSetting,
         this.cobwebsSetting,
         this.lavaSetting,
         this.fireAndCampfiresSetting,
         this.contactHazardsSetting,
         this.powderSnowSetting
      };

      for (Setting setting : settingArray2) {
         setting.setVisibility(() -> this.equals3());
      }

      knockbackDisplaceModule = this;
   }

   private Boolean equals2() {
      return this.directionSetting.equals("Custom");
   }

   private void updateState8(boolean booleanValue) {
      if (RotationManager.computeVec3d(this) != null) {
         if (booleanValue) {
            RotationManager.updateState(this);
         } else {
            RotationManager.updateState9(this);
         }
      }

      if (CombatActionCoordinator.getCombatActionOwner22() == CombatActionOwner.KNOCKBACK) {
         CombatActionCoordinator.updateStateForCombatActionOwner(CombatActionOwner.KNOCKBACK);
         ThreadLocalRandom.current().nextInt(13);
      }

      this.knockbackDisplaceState = KnockbackDisplaceState.IDLE;
      setCounter(this, this.intState = 0);
      this.playerEntity = null;
      setRotationProfile(this, null);
      setFloatState(this, 0.0F);
      setFloatState5(this, Float.NaN);
      this.intState2 = Integer.MIN_VALUE;
      MovementInputOverride.updateState(this);
      this.updateState7();
      this.booleanState3 = false;
      this.updateState12();
      this.knockbackCandidate = null;
      setWorldHazardView(this, null);
      this.knockbackSimulationInput = null;
      this.hazardPreferences = null;
      this.intState3 = -1;
   }

   private void updateState9() {
      long longValue = Math.max(1, this.counter2);
      RotationManager.updateState7(this, longValue * 50L);
      this.updateState6();
   }

   private boolean equals3() {
      return this.directionSetting.equals("Smart");
   }

   public static void setCounter(KnockbackDisplaceModule knockbackDisplaceModule2, int counter3) {
      knockbackDisplaceModule2.counter = counter3;
   }

   private static Vec3 computeVec3dForSupplier(Supplier supplier) {
      if (mc.player == null) {
         return null;
      }

      Float objectValue = (Float)supplier.get();
      Vec3 eyePos;
      if (objectValue == null) {
         eyePos = null;
      } else {
         eyePos = MinecraftClientAccess40.getPlayer(mc).getEyePosition();
         Vec3 vec3d = RotationMath.computeVec3d(objectValue, mc.player.getXRot());
         eyePos = eyePos.reverse(vec3d.z(10.0));
      }

      return eyePos;
   }

   private float computeFloat2() {
      String selected = getDirectionSetting(this).getSelected();
      byte byteValue = -1;
      switch (selected.hashCode()) {
         case -2108346365:
            if (selected.equals("Backward")) {
               byteValue = 0;
            }
            break;
         case 2364455:
            if (selected.equals("Left")) {
               byteValue = 1;
            }
            break;
         case 78959100:
            if (selected.equals("Right")) {
               byteValue = 2;
            } else {
               ThreadLocalRandom.current().nextInt(8);
            }
      }
      return switch (byteValue) {
         case 0 -> 180.0F;
         case 1 -> -90.0F;
         case 2 -> 90.0F;
         default -> (float)this.customOffsetSetting.getValue();
      };
   }

   private void updateStateForKnockbackDisplaceState(KnockbackDisplaceState knockbackDisplaceState2) {
      setKnockbackDisplaceState(this, knockbackDisplaceState2);
      setCounter(this, 0);
   }

   private Player computePlayerEntity2() {
      HitResult crosshairTarget = mc.hitResult;
      return crosshairTarget != null
            && crosshairTarget.getType() == MinecraftClientAccess40.getENTITY()
            && crosshairTarget instanceof EntityHitResult var3
            && var3.getEntity() instanceof Player var2
         ? var2
         : null;
   }

   private void updateStateForSupplier(Supplier supplier) {
      this.updateStateForSupplier2(() -> computeVec3dForSupplier(supplier));
   }

   public static BooleanSetting getWaitForChargeSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.waitForChargeSetting;
   }

   private float computeFloat3(float floatValue) {
      double floatValue2 = floatValue;
      double floatState8 = getFloatState(this);
      HumanizedRandom humanizedRandom2 = getHumanizedRandom(this);
      float floatState9 = (float)this.computeDouble(floatValue2, floatState8, humanizedRandom2.computeDouble5(0.9, 1.0));
      this.floatState = floatState9;
      return floatState9;
   }

   public static DoubleSetting getFlickSpeedSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.flickSpeedSetting;
   }

   public static void setHazardPreferences(KnockbackDisplaceModule knockbackDisplaceModule2, HazardPreferences hazardPreferences2) {
      knockbackDisplaceModule2.hazardPreferences = hazardPreferences2;
   }

   public static float getFloatState2(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState2;
   }

   private void updateState10() {
      if (this.equals3()) {
         if (!this.checkCondition6()) {
            this.updateState2();
            return;
         }
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      if (this.booleanState6) {
         if (!HeldItemOverride.testClientPlayerEntity(mc.player, getPlayerEntity(this), this.floatState7, this.floatState3)) {
            this.updateState6();
         } else {
            if (!this.equals3()) {
               this.floatState4 = this.computeFloat() + getFloatState2(this);
            }

            int intValue = this.computeInt(Math.abs(Mth.lengthSquared(getFloatState4(this) - this.floatState7)));
            if (HeldItemOverride.computeIntForClientPlayerEntity2(MinecraftClientAccess40.getPlayer(mc), 20) > intValue) {
               this.updateState6();
            } else {
               this.updateState5();
            }
         }
      } else {
         int intValue2 = this.intState < 20 && this.waitForChargeSetting.isOn() ? 0 : 1;
         int intValue3 = this.computeInt2();
         if (this.checkCondition3()) {
            if (!this.equals3()) {
               setFloatState4(this, this.computeFloat() + this.floatState2);
            }

            int intValue4 = this.computeInt(Math.abs(Mth.lengthSquared(getFloatState4(this) - this.floatState7)));
            if (intValue2 != 0 || intValue3 <= intValue4) {
               this.updateState5();
            }
         } else if (intValue3 == 0 || intValue2 != 0) {
            this.checkCondition5();
            this.updateState2();
         }
      }
   }

   private void updateState11(float floatValue) {
      if (this.hideFlickSetting.isOn() || this.booleanState6) {
         if (!getBooleanState4(this) && !this.booleanState3) {
            this.booleanState3 = true;
            this.floatState6 = this.floatState7;
            long longValue = this.computeInt(floatValue) + 3;
            long longValue2 = Math.min(600L, longValue * 50L);
            this.booleanState4 = OutgoingPacketQueue.getINSTANCE2().checkCondition(this, longValue2);
         }
      }
   }

   public static void setFloatState5(KnockbackDisplaceModule knockbackDisplaceModule2, float floatState52) {
      knockbackDisplaceModule2.floatState5 = floatState52;
   }

   private boolean testPlayerEntity2(Player playerEntity2) {
      AABB boundingBox = playerEntity2.getBoundingBox();
      byte byteValue;
      if (boundingBox.hasNaN(mc.player.getEyePosition()) <= getDoubleState(this) * getDoubleState(this)) {
         byteValue = 1;
      } else {
         byteValue = 0;
         ThreadLocalRandom.current().nextInt(7);
      }

      return byteValue != 0;
   }

   private boolean checkCondition9() {
      int keyCode = getActivationKeySetting(this).getKeyCode();
      return keyCode != -1 && keyCode != 0 && MinecraftClientAccess40.getCurrentScreen(mc) == null ? KeybindUtils.checkCondition2(keyCode) : false;
   }

   private boolean checkCondition10() {
      if (getBooleanState4(this)) {
         if (OutgoingPacketQueue.getINSTANCE2().checkCondition4(this)
            && HeldItemOverride.testClientPlayerEntity(MinecraftClientAccess40.getPlayer(mc), this.playerEntity, getFloatState6(this), getFloatState3(this))
            && HeldItemOverride.testMinecraftClient(mc, this, SpearReachModule.checkCondition2())) {
            setBooleanState5(this, true);
            boolean booleanValue = false;

            try {
               booleanValue = true;
               AttackActions.testMinecraftClient(mc, "combat.attack.knockbackDisplace");
               booleanValue = false;
            } finally {
               if (booleanValue) {
                  setBooleanState5(this, false);
               }
            }

            setBooleanState5(this, false);
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(7);
      }

      return false;
   }

   public static KnockbackDisplaceState getTURNING() {
      return KnockbackDisplaceState.TURNING;
   }

   public static float getFloatState5(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState5;
   }

   private boolean testPlayerEntity3(Player playerEntity2) {
      return playerEntity2 != mc.player
         && playerEntity2.isAlive()
         && !playerEntity2.isRemoved()
         && !FriendManager.testPlayerEntity(playerEntity2)
         && this.testPlayerEntity2(playerEntity2)
         && !mc.player.isUsingItem()
         && !MinecraftClientAccess40.getPlayer(mc).isPassenger()
         && MinecraftClientAccess40.getInteractionManager(mc) != null
         && mc.gameMode.getPlayerMode() != MinecraftClientAccess40.getSPECTATOR()
         && (!getWeaponOnlySetting(this).isOn() || this.checkCondition2());
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      MovementInputOverride.updateState(this);
      boolean booleanState7 = this.checkCondition9();
      byte byteValue;
      if (booleanState7 && !getBooleanState(this)) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      int byteValue2 = byteValue;
      setBooleanState(this, booleanState7);
      if (this.knockbackDisplaceState == KnockbackDisplaceState.IDLE) {
         if (byteValue2 != 0 && this.triggerSetting.equals("On Key") && !this.isWorldUnavailable() && MinecraftClientAccess40.getCurrentScreen(mc) == null) {
            this.testPlayerEntity(this.computePlayerEntity());
         }
      } else if (!this.isWorldUnavailable() && this.checkCondition11()) {
         this.counter++;
         int intState4 = getIntState(this);
         if ((this.intState = intState4 + 1) > 60) {
            byteValue = 9;
            ThreadLocalRandom.current().nextInt(6);
            this.updateState2();
         } else {
            switch (this.knockbackDisplaceState) {
               case ARMED:
                  this.updateState10();
                  break;
               case TURNING:
                  this.updateState4();
                  break;
               case HOLD:
                  this.updateState3();
                  break;
               default:
                  this.updateState8(true);
            }
         }
      } else {
         this.updateState8(true);
      }
   }

   public static BooleanSetting getDamagingFallsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.damagingFallsSetting;
   }

   public static KnockbackDisplaceState getHOLD() {
      return KnockbackDisplaceState.HOLD;
   }

   private Float computeFloatForPlayerEntity(Player playerEntity2) {
      return playerEntity2 != null && !playerEntity2.isRemoved() && mc.player != null ? this.computeFloatForPlayerEntity2(playerEntity2) : null;
   }

   public static void setKnockbackDisplaceState(KnockbackDisplaceModule knockbackDisplaceModule2, KnockbackDisplaceState knockbackDisplaceState2) {
      knockbackDisplaceModule2.knockbackDisplaceState = knockbackDisplaceState2;
   }

   private void updateState12() {
      this.booleanState6 = false;
      this.doubleState = 3.0;
   }

   public static float getFloatState3(KnockbackDisplaceModule knockbackDisplaceModule2) {
      return knockbackDisplaceModule2.floatState3;
   }

   private void updateStateForSupplier2(Supplier supplier) {
      RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, supplier, this.rotationProfile);
      if (RotationManager.computeVec3d(this) != null) {
         RotationManager.updateState11(this, getFloatState7(this), getFloatState3(this));
      }
   }

   private static Float computeFloat4(float floatValue) {
      return floatValue;
   }

   @Override
   public boolean shouldBlockAttackInput() {
      if (!this.booleanState5) {
         ThreadLocalRandom.current().nextInt(6);
         if (!this.isWorldUnavailable()) {
            ThreadLocalRandom.current().nextInt(13);
            if (MinecraftClientAccess40.getCurrentScreen(mc) == null) {
               if (this.knockbackDisplaceState != KnockbackDisplaceState.IDLE) {
                  return true;
               }

               if (this.triggerSetting.equals("On Attack") && this.testPlayerEntity(this.computePlayerEntity())) {
                  return true;
               }

               return false;
            }

            ThreadLocalRandom.current().nextInt(6);
         }
      }

      return false;
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      this.floatState7 = after.yaw();
      this.floatState3 = after.pitch();
      this.booleanState2 = true;
      if (this.knockbackDisplaceState != KnockbackDisplaceState.TURNING) {
         this.updateState7();
      }
   }

   private boolean checkCondition11() {
      if (mc.screen == null) {
         if (getPlayerEntity(this) != null) {
            ThreadLocalRandom.current().nextInt(9);
            if (getPlayerEntity(this).isAlive()) {
               if (!this.playerEntity.isRemoved()) {
                  if (this.equals3() == (this.knockbackCandidate != null)
                     && mc.level.lambda$getEntities$0(getPlayerEntity(this).getId()) == getPlayerEntity(this)
                     && !FriendManager.testPlayerEntity(this.playerEntity)
                     && this.testPlayerEntity2(getPlayerEntity(this))) {
                     ThreadLocalRandom.current().nextInt(14);
                     if (!mc.player.isUsingItem()
                        && !MinecraftClientAccess40.getPlayer(mc).isPassenger()
                        && (this.knockbackDisplaceState == KnockbackDisplaceState.ARMED || RotationManager.computeVec3d(this) != null)) {
                        return true;
                     }
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(7);
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(6);
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.updateState8(true);
   }

   public static void setIntState3(KnockbackDisplaceModule knockbackDisplaceModule2, int intState32) {
      knockbackDisplaceModule2.intState3 = intState32;
   }

   private float computeFloatForPlayerEntity2(Player playerEntity2) {
      Vec3 eyePos = MinecraftClientAccess40.getPlayer(mc).getEyePosition();
      Vec3 center = playerEntity2.getBoundingBox().getCenter();
      float floatValue = (float)Math.toDegrees(
            Math.atan2(MinecraftClientAccess40.getZ(center) - MinecraftClientAccess40.getZ(eyePos), center.x - MinecraftClientAccess40.getX(eyePos))
         )
         - 90.0F;
      return RotationMath.computeFloat(floatValue, this.floatState7);
   }

   private int computeInt2() {
      for (int intValue = 0; intValue < 20; intValue++) {
         float attackCooldownProgress = mc.player.permissions(0.5F + intValue);
         if (attackCooldownProgress >= 1.0F) {
            return intValue;
         }
      }

      ThreadLocalRandom.current().nextInt(4);
      return 20;
   }
}
