package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.player.LocalPlayer;

public final class SpearReachModule extends Module {
   private final ChoiceSetting swapModeSetting;
   private final DoubleSetting maxReachSetting;
   private final BooleanSetting playersOnlySetting;
   private static SpearReachModule spearReachModule;

   public static DoubleSetting getMaxReachSetting(SpearReachModule spearReachModule2) {
      return spearReachModule2.maxReachSetting;
   }

   public SpearReachModule() {
      super("Spear Reach", "Swaps to a hotbar spear and jabs enemies out to 4.5 blocks", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Normal", "Silent"};
      this.swapModeSetting = new ChoiceSetting("Swap Mode", "Normal", stringArray);
      this.playersOnlySetting = new BooleanSetting("Players Only", true);
      this.maxReachSetting = new DoubleSetting("Max Reach", 3.1, 4.5, 4.5, 0.1);
      this.addSettings(this.swapModeSetting, this.playersOnlySetting, this.maxReachSetting);
      spearReachModule = this;
   }

   public static boolean checkCondition(boolean booleanValue) {
      if (booleanValue && !AttackActions.getBooleanState2() && KnockbackDisplaceModule.checkCondition4()) {
         return true;
      }

      SpearReachModule spearReachModule2 = getSpearReachModule();
      if (booleanValue
         && spearReachModule2 != null
         && spearReachModule2.isEnabled()
         && !spearReachModule2.isWorldUnavailable()
         && !AttackActions.getBooleanState2()
         && !HeldItemOverride.checkCondition()) {
         LocalPlayer player = mc.player;
         if (ScreenAccess.getScreen(mc) == null) {
            ThreadLocalRandom.current().nextInt(16);
            if (mc.gameMode != null
               && getAttackCooldown(mc) <= 0
               && player.isAlive()
               && !player.isSpectator()
               && !player.isPassenger()
               && !player.isUsingItem()) {
               if (mc.hitResult instanceof EntityHitResult var3 && var3.getEntity().getBoundingBox().distanceToSqr(player.getEyePosition()) <= 9.0) {
                  return false;
               }

               if (HeldItemOverride.computeLivingEntityForClientPlayerEntity(
                     player, getPlayersOnlySetting(spearReachModule2).isOn(), getMaxReachSetting(spearReachModule2).getValue()
                  )
                  == null) {
                  return false;
               }

               if (!HeldItemOverride.testClientPlayerEntity3(player)) {
                  return true;
               }

               HeldItemOverride.testMinecraftClient(mc, spearReachModule2, checkCondition2());
               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int getAttackCooldown(Minecraft minecraftClient) {
      return minecraftClient.missTime;
   }

   public static BooleanSetting getPlayersOnlySetting(SpearReachModule spearReachModule2) {
      return spearReachModule2.playersOnlySetting;
   }

   public static boolean checkCondition2() {
      return getSpearReachModule() != null && getSwapModeSetting(spearReachModule).equals("Silent");
   }

   public static SpearReachModule getSpearReachModule() {
      return spearReachModule;
   }

   public static ChoiceSetting getSwapModeSetting(SpearReachModule spearReachModule2) {
      return spearReachModule2.swapModeSetting;
   }
}
