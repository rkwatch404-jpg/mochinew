package cc.mochi262;

import net.minecraft.class_243;

public record TimedParticleOrigin(class_243 pos, long spawnTime) {
   public long getSpawnTime() {
      return this.spawnTime;
   }

   public class_243 getPos() {
      return this.pos;
   }
}
