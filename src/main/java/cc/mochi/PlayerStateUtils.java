package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_418;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class PlayerStateUtils implements MinecraftAccess {
   private static int airborneTicks;
   static final boolean assertionsDisabled;
   private static int groundedTicks;

   public static boolean isPlayerUnavailable() {
      if (mc.field_1724 != null
         && MinecraftClientAccess.getWorld(mc) != null
         && !mc.field_1724.method_29504()
         && !(MinecraftClientAccess.getPlayer(mc).method_6032() <= 0.0F)) {
         if (!mc.field_1724.method_7325()) {
            ThreadLocalRandom.current().nextInt(6);
            if (!(mc.field_1755 instanceof class_418)) {
               return false;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }

      return true;
   }

   private PlayerStateUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setGroundedTicks(int groundedTicks2) {
      groundedTicks = groundedTicks2;
   }

   public static int getAirborneTicks() {
      return airborneTicks;
   }

   public static boolean getAssertionsDisabled() {
      return assertionsDisabled;
   }

   public static int updateGroundTicks() {
      if (!getAssertionsDisabled() && MinecraftClientAccess.getPlayer(mc) == null) {
         throw new AssertionError();
      }

      if (mc.field_1724.method_24828()) {
         groundedTicks++;
         airborneTicks = 0;
      } else {
         setGroundedTicks(0);
         setAirborneTicks(getAirborneTicks() + 1);
      }

      return getAirborneTicks();
   }

   public static boolean isLookingAtBlock(class_2338 blockPos, double doubleValue) {
      if (MinecraftClientAccess.getPlayer(mc) != null && MinecraftClientAccess.getWorld(mc) != null) {
         class_243 cameraPosVec = mc.field_1724.method_5836(1.0F);
         class_243 rotationVec = mc.field_1724.method_5828(1.0F);
         class_243 vec3d = cameraPosVec.method_1019(rotationVec.method_1021(doubleValue));
         class_3965 blockHitResult = mc.field_1687
            .method_17742(new class_3959(cameraPosVec, vec3d, class_3960.field_17559, class_242.field_1348, MinecraftClientAccess.getPlayer(mc)));
         if (blockHitResult != null) {
            if (blockHitResult.method_17777().equals(blockPos)) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(14);
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean canInteract() {
      return !isPlayerUnavailable() && MinecraftClientAccess.getCurrentScreen(mc) == null;
   }

   public static void setAirborneTicks(int airborneTicks2) {
      airborneTicks = airborneTicks2;
   }

   static {
      byte byteValue;
      if (!PlayerStateUtils.class.desiredAssertionStatus()) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      assertionsDisabled = byteValue != 0;
      airborneTicks = 0;
      groundedTicks = 0;
   }
}
