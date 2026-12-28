package cc.mochi.mixin;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_465.class)
public interface HandledScreenAccessor {
   @Invoker("getSlotAt")
   class_1735 invokeGetSlotAt(double var1, double var3);

   @Accessor("focusedSlot")
   class_1735 getFocusedSlot();

   @Accessor("focusedSlot")
   void setFocusedSlot(class_1735 var1);

   @Accessor("y")
   int getY();

   @Accessor("x")
   int getX();
}
