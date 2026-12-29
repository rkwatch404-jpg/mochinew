package cc.mochi;

import net.minecraft.world.entity.Entity;

@FunctionalInterface
public interface EntityFlagProvider {
   int flags(Entity var1);
}
