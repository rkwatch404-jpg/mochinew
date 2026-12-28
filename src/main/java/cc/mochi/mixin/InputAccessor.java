package cc.mochi.mixin;

import net.minecraft.class_241;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_744.class)
public interface InputAccessor {
   @Accessor("movementVector")
   void setMovementVector(class_241 var1);
}
