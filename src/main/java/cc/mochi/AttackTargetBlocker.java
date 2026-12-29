package cc.mochi262;

import net.minecraft.world.entity.Entity;

public interface AttackTargetBlocker {
   boolean shouldBlockAttackTarget(Entity var1);
}
