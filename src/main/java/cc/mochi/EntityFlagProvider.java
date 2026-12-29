package cc.mochi;

import net.minecraft.Entity;

@FunctionalInterface
public interface EntityFlagProvider {
   int flags(Entity var1);
}
