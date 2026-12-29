package cc.mochi.mixin;

import net.minecraft.Vec2;
import net.minecraft.ClientInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientInput.class)
public interface InputAccessor {
   @Accessor("movementVector")
   void setMovementVector(Vec2 var1);
}
