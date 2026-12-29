package cc.mochi;

import net.minecraft.Entity;

public interface AttackTargetBlocker {
   boolean shouldBlockAttackTarget(Entity var1);
}
