package cc.mochi262;

import java.util.List;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public record ProjectileLanding(BlockHitResult landing, List<Vec3> path, int initialAge) {
   public List getPath2() {
      return getPath(this);
   }

   public static List<Vec3> getPath(ProjectileLanding projectileLanding) {
      return projectileLanding.path;
   }

   public BlockHitResult getLanding() {
      return this.landing;
   }

   public int getInitialAge() {
      return this.initialAge;
   }
}
