package cc.mochi262;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public record CoverPlacementScore(BlockPos cell, ItemStack stack, List<AABB> collision, double after, double score, double distance) {
   public static double getAfter(CoverPlacementScore coverPlacementScore) {
      return coverPlacementScore.after;
   }

   public double getAfter2() {
      return getAfter(this);
   }

   public BlockPos getCell() {
      return this.cell;
   }

   public double getScore() {
      return this.score;
   }

   public double getDistance() {
      return this.distance;
   }

   public List getCollision() {
      return this.collision;
   }

   public ItemStack getStack() {
      return this.stack;
   }
}
