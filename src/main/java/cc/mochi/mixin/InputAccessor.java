package cc.mochi262.mixin;

import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.ClientInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ClientInput.class, remap = false)
public interface InputAccessor {
   @Accessor("moveVector:Lnet/minecraft/world/phys/Vec2;")
   void setMovementVector(Vec2 var1);
}
