package cc.mochi;

import net.minecraft.class_2338;
import net.minecraft.class_2350;

public record BlockPlacementPlan(class_2338 cell, class_2338 support, class_2350 face, boolean plannedSupport) {
   public boolean getPlannedSupport2() {
      return getPlannedSupport(this);
   }

   public static boolean getPlannedSupport(BlockPlacementPlan blockPlacementPlan) {
      return blockPlacementPlan.plannedSupport;
   }

   public static class_2338 getSupport(BlockPlacementPlan blockPlacementPlan) {
      return blockPlacementPlan.support;
   }

   public class_2350 getFace() {
      return this.face;
   }

   public static class_2338 getCell(BlockPlacementPlan blockPlacementPlan) {
      return blockPlacementPlan.cell;
   }

   public class_2338 getSupport2() {
      return getSupport(this);
   }

   public class_2338 getCell2() {
      return getCell(this);
   }
}
