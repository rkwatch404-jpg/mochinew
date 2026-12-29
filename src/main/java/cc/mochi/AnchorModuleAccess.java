package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_239;
import net.minecraft.class_3965;

public class AnchorModuleAccess {
   public static void updateStateForHitResult(class_239 hitResult) {
      if (hitResult instanceof class_3965 var1) {
         try {
            for (AnchorModule anchorModule : ModuleLookup.computeListForClass(AnchorModule.class)) {
               anchorModule.updateStateForBlockHitResult(var1);
            }
         } catch (Exception failure) {
            ThreadLocalRandom.current().nextInt(9);
         }
      }
   }
}
