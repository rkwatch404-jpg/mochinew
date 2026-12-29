package cc.mochi.mixin;

import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftClientAccessor {
   @Invoker("doItemUse")
   void invokeDoItemUse();

   @Accessor("itemUseCooldown")
   void setItemUseCooldown(int var1);

   @Invoker("doAttack")
   boolean invokeDoAttack();

   @Accessor("crosshairTarget")
   void setCrosshairTarget(HitResult var1);

   @Accessor("mouse")
   MouseHandler getMouse();
}
