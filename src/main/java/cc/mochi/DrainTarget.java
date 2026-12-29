package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_243;

public record DrainTarget(DrainAction kind, class_2338 cell, class_243 aim, boolean rescue) {
   public static class_2338 getCell(DrainTarget drainTarget) {
      return drainTarget.cell;
   }

   public boolean getRescue2() {
      return getRescue(this);
   }

   public class_243 getAim() {
      return this.aim;
   }

   public static boolean getRescue(DrainTarget drainTarget) {
      return drainTarget.rescue;
   }

   public DrainAction getKind() {
      return this.kind;
   }

   public class_2338 getCell2() {
      return getCell(this);
   }
}
