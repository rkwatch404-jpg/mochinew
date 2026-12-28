package cc.mochi;

import net.minecraft.class_238;

public record HazardVolume(HazardKind danger, class_238 box, double value) {
   public double getValue() {
      return this.value;
   }

   public class_238 getBox2() {
      return getBox(this);
   }

   public HazardKind getDanger2() {
      return getDanger(this);
   }

   public static HazardKind getDanger(HazardVolume hazardVolume) {
      return hazardVolume.danger;
   }

   public static class_238 getBox(HazardVolume hazardVolume) {
      return hazardVolume.box;
   }
}
