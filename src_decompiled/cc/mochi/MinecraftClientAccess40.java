package cc.mochi;

import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1320;
import net.minecraft.class_1656;
import net.minecraft.class_1792;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_1934;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_437;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_636;
import net.minecraft.class_6862;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess40 {
   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_5321<class_1887> getKNOCKBACK() {
      return class_1893.field_9121;
   }

   public static class_240 getENTITY() {
      return class_240.field_1331;
   }

   public static CombatActionOwner getKNOCKBACK3() {
      return CombatActionOwner.KNOCKBACK;
   }

   public static boolean getInvulnerable(class_1656 playerAbilities) {
      return playerAbilities.field_7480;
   }

   public static Boolean getTRUE() {
      return Boolean.TRUE;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_6862<class_1792> getAXES() {
      return class_3489.field_42612;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static class_6880<class_1291> getLEVITATION() {
      return class_1294.field_5902;
   }

   public static class_6880<class_1291> getSLOW_FALLING() {
      return class_1294.field_5906;
   }

   public static boolean getAllowFlying(class_1656 playerAbilities) {
      return playerAbilities.field_7478;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_1934 getSPECTATOR() {
      return class_1934.field_9219;
   }

   public static class_6880<class_1320> getATTACK_KNOCKBACK() {
      return class_5134.field_23722;
   }
}
