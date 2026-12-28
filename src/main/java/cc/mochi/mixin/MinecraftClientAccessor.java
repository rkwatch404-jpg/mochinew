package cc.mochi.mixin;

import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_310.class)
public interface MinecraftClientAccessor {
   @Invoker("doItemUse")
   void invokeDoItemUse();

   @Accessor("itemUseCooldown")
   void setItemUseCooldown(int var1);

   @Invoker("doAttack")
   boolean invokeDoAttack();

   @Accessor("crosshairTarget")
   void setCrosshairTarget(class_239 var1);

   @Accessor("mouse")
   class_312 getMouse();
}
