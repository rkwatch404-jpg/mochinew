package cc.mochi.mixin;

import cc.mochi.ActionSchedulers;
import cc.mochi.AttackInputBlocker;
import cc.mochi.AutoMaceModule;
import cc.mochi.BlockInteractUtils;
import cc.mochi.CombatTickBudget;
import cc.mochi.FriendManager;
import cc.mochi.HeldItemOverride;
import cc.mochi.IncomingPacketQueue;
import cc.mochi.InventorySynchronization;
import cc.mochi.MinecraftAccess;
import cc.mochi.MochiClient;
import cc.mochi.ModuleLookup;
import cc.mochi.OutgoingPacketQueue;
import cc.mochi.ProfileManager;
import cc.mochi.RenderBackendManager;
import cc.mochi.RotationManager;
import cc.mochi.SpearReachModule;
import cc.mochi.event.impl.network.DisconnectEvent;
import cc.mochi.event.impl.player.DoAttackEvent;
import cc.mochi.event.impl.player.ItemUseEvent;
import cc.mochi.event.impl.player.TickEndEvent;
import cc.mochi.event.impl.player.TickEvent;
import cc.mochi.event.impl.world.WorldChangeEvent;
import java.util.Optional;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftClientMixin implements MinecraftAccess {
   private float preAttackPitch;
   private HitResult preBreakingCrosshairTarget;
   private float preItemUseYaw;
   private boolean reroutedAttack;
   @Shadow
   public MultiPlayerGameMode gameMode;
   private boolean reroutedBreaking;
   private HitResult preAttackCrosshairTarget = null;
   private float preItemUsePitch;
   @Shadow
   public HitResult hitResult;
   private float preBreakingYaw;
   private boolean reroutedItemUse;
   @Shadow
   public LocalPlayer player;
   @Shadow
   public ClientLevel level;
   private HitResult preItemUseCrosshairTarget;
   private float preAttackYaw;
   private float preBreakingPitch;
   @Shadow
   @Final
   private Timer deltaTracker;

   @Inject(method = "run", at = @At("HEAD"))
   public void runInject(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         ProfileManager profileManager = MochiClient.INSTANCE.getProfileManager();
         profileManager.updateState("default");
      }
   }

   private float getReroutedYaw() {
      return RotationManager.computeFloat2();
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   public void handleBlockBreakingInject(boolean breaking, CallbackInfo ci) {
      // Minimal 26.2 build: anchor / crystal hit modules unhooked (not registered)
      if (true) {
         if (breaking) {
            CombatTickBudget.updateState4();
         }

         try {
            if (this.shouldRerouteSilentClicks() && this.player != null) {
               this.preBreakingCrosshairTarget = this.hitResult;
               this.preBreakingYaw = this.player.getYRot();
               this.preBreakingPitch = this.player.getXRot();
               float reroutedYaw = this.getReroutedYaw();
               float reroutedPitch = this.getReroutedPitch();
               this.player.setYRot(reroutedYaw);
               this.player.setXRot(reroutedPitch);
               HitResult reroutedCrosshairTarget = this.getReroutedCrosshairTarget();
               if (reroutedCrosshairTarget != null) {
                  this.hitResult = reroutedCrosshairTarget;
               }

               this.reroutedBreaking = true;
            }
         } catch (Throwable var6) {
         }
      } else {
         ci.cancel();
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void onTick(CallbackInfo ci) {
      ActionSchedulers.updateState3();
      if (MochiClient.INSTANCE != null && MochiClient.mc != null) {
         HeldItemOverride.updateStateForMinecraftClient((Minecraft)(Object)this);
         IncomingPacketQueue.getINSTANCE().updateState6();
         OutgoingPacketQueue.getINSTANCE2().updateState2();
         if (this.level != null) {
            MochiClient.INSTANCE.getMochiEventBus().post(new TickEvent());
         }

      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void onTickEnd(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null && MochiClient.mc != null && this.level != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new TickEndEvent());
      }
   }

   @Inject(method = "startUseItem", at = @At("RETURN"))
   public final void doItemUseReturnInject(CallbackInfo ci) {
      if (this.reroutedItemUse) {
         if (this.player != null) {
            this.player.setYRot(this.preItemUseYaw);
            this.player.setXRot(this.preItemUsePitch);
         }

         this.hitResult = this.preItemUseCrosshairTarget;
         this.reroutedItemUse = false;
      }
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   public void stopInject(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         ProfileManager profileManager = MochiClient.INSTANCE.getProfileManager();
         profileManager.updateState5("default", true);
      }
   }

   private float getReroutedPitch() {
      return RotationManager.computeFloat7();
   }

   private boolean shouldRerouteSilentClicks() {
      return RotationManager.checkCondition4() && this.player != null;
   }

   @Inject(method = "clearDownloadedResourcePacks", at = @At("HEAD"))
   public final void onDisconnected(CallbackInfo ci) {
      IncomingPacketQueue.getINSTANCE().updateState5();
      OutgoingPacketQueue.getINSTANCE2().updateState3();
      HeldItemOverride.updateState();
      RotationManager.updateState5();
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new DisconnectEvent());
      }
   }

   @Inject(method = "continueAttack", at = @At("RETURN"))
   public void handleBlockBreakingReturnInject(boolean breaking, CallbackInfo ci) {
      if (this.reroutedBreaking) {
         if (this.player != null) {
            this.player.setYRot(this.preBreakingYaw);
            this.player.setXRot(this.preBreakingPitch);
         }

         this.hitResult = this.preBreakingCrosshairTarget;
         this.reroutedBreaking = false;
      }
   }

   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   public final void doAttackInject(CallbackInfoReturnable<Boolean> cir) {
      if (SpearReachModule.checkCondition(true)) {
         cir.setReturnValue(false);
      } else if (InventorySynchronization.checkCondition3()
         && this.hitResult instanceof EntityHitResult var2
         && var2.getEntity() instanceof Player var3
         && FriendManager.testPlayerEntity(var3)) {
         InventorySynchronization.checkCondition2();
         cir.setReturnValue(false);
      } else {
         try {
            if (this.shouldRerouteSilentClicks() && this.player != null) {
               this.preAttackCrosshairTarget = this.hitResult;
               this.preAttackYaw = this.player.getYRot();
               this.preAttackPitch = this.player.getXRot();
               float reroutedYaw = this.getReroutedYaw();
               float reroutedPitch = this.getReroutedPitch();
               this.player.setYRot(reroutedYaw);
               this.player.setXRot(reroutedPitch);
               HitResult reroutedCrosshairTarget = this.getReroutedCrosshairTarget();
               if (reroutedCrosshairTarget != null) {
                  this.hitResult = reroutedCrosshairTarget;
               }

               this.reroutedAttack = true;
            }
         } catch (Throwable var7) {
         }

         try {
            for (AttackInputBlocker attackInputBlocker : ModuleLookup.computeListForClass(AttackInputBlocker.class)) {
               if (attackInputBlocker.shouldBlockAttackInput()) {
                  cir.setReturnValue(false);
                  return;
               }
            }
         } catch (Throwable var9) {
         }

         DoAttackEvent doAttackEvent = new DoAttackEvent();
         MochiClient.INSTANCE.getMochiEventBus().post(doAttackEvent);
      }
   }

   @Inject(method = "startAttack", at = @At("RETURN"))
   public final void doAttackReturnInject(CallbackInfoReturnable<Boolean> cir) {
      if (this.reroutedAttack) {
         if (this.player != null) {
            this.player.setYRot(this.preAttackYaw);
            this.player.setXRot(this.preAttackPitch);
         }

         this.hitResult = this.preAttackCrosshairTarget;
         this.reroutedAttack = false;
      }
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   public final void doItemUseInject(CallbackInfo ci) {
      if (HeldItemOverride.checkCondition2()) {
         ci.cancel();
      } else {
         try {
            if (this.shouldRerouteSilentClicks() && this.player != null) {
               this.preItemUseCrosshairTarget = this.hitResult;
               this.preItemUseYaw = this.player.getYRot();
               this.preItemUsePitch = this.player.getXRot();
               float reroutedYaw = this.getReroutedYaw();
               float reroutedPitch = this.getReroutedPitch();
               this.player.setYRot(reroutedYaw);
               this.player.setXRot(reroutedPitch);
               HitResult reroutedCrosshairTarget = this.getReroutedCrosshairTarget();
               if (reroutedCrosshairTarget != null) {
                  this.hitResult = reroutedCrosshairTarget;
               }

               this.reroutedItemUse = true;
            }
         } catch (Throwable var5) {
         }

         ItemUseEvent itemUseEvent = new ItemUseEvent();
         MochiClient.INSTANCE.getMochiEventBus().post(itemUseEvent);
         if (itemUseEvent.isCancelled()) {
            ci.cancel();
         } else {
            CombatTickBudget.enableBooleanState4();
         }
      }
   }

   @Inject(method = "updateLevelInEngines", at = @At("HEAD"))
   public void onWorldChangeInject(ClientLevel newWorld, boolean isNewWorld, CallbackInfo ci) {
      if (this.level != newWorld) {
         IncomingPacketQueue.getINSTANCE().updateState5();
         OutgoingPacketQueue.getINSTANCE2().updateState5();
         HeldItemOverride.updateState();
         RotationManager.updateState5();
         RenderBackendManager.getINSTANCE().enableBooleanState();
      }

      if (MochiClient.INSTANCE != null && MochiClient.mc != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new WorldChangeEvent(newWorld));
      }
   }

   private HitResult getReroutedCrosshairTarget() {
      Optional optional = MochiClient.INSTANCE.getModuleManager().findFirst(AutoMaceModule.class);
      return optional.isPresent() && ((AutoMaceModule)optional.get()).isEnabled() && ((AutoMaceModule)optional.get()).checkCondition10()
         ? BlockInteractUtils.computeHitResult(RotationManager.computeFloat2(), RotationManager.computeFloat7(), 4.5)
         : BlockInteractUtils.computeHitResult3(RotationManager.computeFloat2(), RotationManager.computeFloat7());
   }

   public MinecraftClientMixin() {
      this.reroutedAttack = false;
      this.preItemUseCrosshairTarget = null;
      this.reroutedItemUse = false;
      this.preBreakingCrosshairTarget = null;
      this.reroutedBreaking = false;
   }
}
