package cc.mochi262.mixin;

import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = Minecraft.class, remap = false)
public interface MinecraftClientAccessor {
   @Invoker("startUseItem")
   void invokeDoItemUse();

   @Accessor("rightClickDelay:I")
   void setItemUseCooldown(int var1);

   @Invoker("startAttack")
   boolean invokeDoAttack();

   @Accessor("hitResult:Lnet/minecraft/world/phys/HitResult;")
   void setCrosshairTarget(HitResult var1);

   @Accessor("mouseHandler:Lnet/minecraft/client/MouseHandler;")
   MouseHandler getMouse();
}
