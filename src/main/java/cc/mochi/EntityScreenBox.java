package cc.mochi262;

import net.minecraft.class_1309;

public record EntityScreenBox(class_1309 entity, float[] box) {
   public float[] getBox() {
      return this.box;
   }

   public class_1309 getEntity() {
      return this.entity;
   }
}
