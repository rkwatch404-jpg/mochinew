package cc.mochi;

import net.minecraft.class_2338;

public record BlockExposure(class_2338 cell, double exposure) {
   public static class_2338 getCell(BlockExposure blockExposure) {
      return blockExposure.cell;
   }

   public double getExposure() {
      return this.exposure;
   }

   public class_2338 getCell2() {
      return getCell(this);
   }
}
