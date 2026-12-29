package cc.mochi262;

import cc.mochi262.event.impl.player.AttackEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1799;
import net.minecraft.class_3489;

public final class AntiMissModule extends Module {
   static final boolean booleanState;

   public static boolean checkCondition() {
      if (MinecraftClientAccess15.getPlayer(mc) == null) {
         ThreadLocalRandom.current().nextInt(6);
         return false;
      } else {
         class_1799 mainHandStack = MinecraftClientAccess15.getPlayer(mc).method_6047();
         return mainHandStack.method_31573(class_3489.field_42611) || mainHandStack.method_31573(class_3489.field_42612);
      }
   }

   public AntiMissModule() {
      super("Anti Miss", "Doesn't let you click if it isn't on a target.", -1, ModuleCategory.COMBAT);
   }

   @EventHandler
   private void onAttackEvent(AttackEvent attackEvent) {
      if (this.isWorldUnavailable()) {
         ThreadLocalRandom.current().nextInt(7);
      } else if (checkCondition()) {
         if (!booleanState && mc.field_1765 == null) {
            throw new AssertionError();
         }

         if (MinecraftClientAccess15.getCrosshairTarget(mc).method_17783().equals(MinecraftClientAccess15.getMISS())) {
            attackEvent.cancel();
         }
      }
   }

   static {
      byte byteValue;
      if (!AntiMissModule.class.desiredAssertionStatus()) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      booleanState = byteValue != 0;
   }
}
