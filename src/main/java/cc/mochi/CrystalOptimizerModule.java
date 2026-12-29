package cc.mochi262;

import cc.mochi262.event.impl.player.DoAttackEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1511;
import net.minecraft.class_1799;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public final class CrystalOptimizerModule extends Module {
   public CrystalOptimizerModule() {
      super("Crystal Optimizer", "Makes crystals disappear faster client-side for quicker placement.", -1, ModuleCategory.COMBAT);
   }

   @EventHandler
   private void onAttackEvent(DoAttackEvent doAttackEvent) {
      if (!this.isWorldUnavailable() && CrystalRemovalAccess.getCrosshairTarget(mc) != null) {
         if (mc.field_1765.method_17783() != class_240.field_1331) {
            ThreadLocalRandom.current().nextInt(5);
         } else if (mc.field_1765 instanceof class_3966 var2 && var2.method_17782() instanceof class_1511 entity2) {
            byte byteValue;
            label38: {
               class_1293 statusEffect = mc.field_1724.method_6112(class_1294.field_5911);
               class_1293 statusEffect2 = CrystalRemovalAccess.getPlayer(mc).method_6112(CrystalRemovalAccess.getSTRENGTH());
               class_1799 mainHandStack = mc.field_1724.method_6047();
               if (statusEffect != null) {
                  if (statusEffect2 != null && statusEffect2.method_5578() > statusEffect.method_5578()) {
                     byteValue = 10;
                     ThreadLocalRandom.current().nextInt(8);
                  } else if (!mainHandStack.method_31573(class_3489.field_42614)
                     && !mainHandStack.method_31573(class_3489.field_42612)
                     && !mainHandStack.method_31573(CrystalRemovalAccess.getSHOVELS())) {
                     if (!mainHandStack.method_31573(CrystalRemovalAccess.getHOES())) {
                        if (!mainHandStack.method_31573(class_3489.field_42611)) {
                           byteValue = 0;
                           break label38;
                        }
                     } else {
                        byteValue = 12;
                        ThreadLocalRandom.current().nextInt(11);
                     }
                  }
               }

               byteValue = 1;
            }

            byte byteValue2 = byteValue;
            if (byteValue2 != 0) {
               entity2.method_31745(CrystalRemovalAccess.getKILLED());
               entity2.method_36209();
            }
         }
      }
   }
}
