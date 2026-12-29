package cc.mochi262;

import net.minecraft.world.phys.AABB;

public record HazardVolume(HazardKind danger, AABB box, double value) {
   public double getValue() {
      return this.value;
   }

   public AABB getBox2() {
      return getBox(this);
   }

   public HazardKind getDanger2() {
      return getDanger(this);
   }

   public static HazardKind getDanger(HazardVolume hazardVolume) {
      return hazardVolume.danger;
   }

   public static AABB getBox(HazardVolume hazardVolume) {
      return hazardVolume.box;
   }
}
