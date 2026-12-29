package cc.mochi262;

import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_1847;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;

public class MinecraftClientAccess29 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_9331<class_1844> getPOTION_CONTENTS() {
      return class_9334.field_49651;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_6880<class_1842> getHEALING() {
      return class_1847.field_8963;
   }

   public static class_6880<class_1842> getSTRONG_HEALING() {
      return class_1847.field_8980;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }
}
