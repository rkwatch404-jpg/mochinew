package cc.mochi.mixin;

import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface HandledScreenAccessor {
   @Invoker("getSlotAt")
   Slot invokeGetSlotAt(double var1, double var3);

   @Accessor("focusedSlot")
   Slot getFocusedSlot();

   @Accessor("focusedSlot")
   void setFocusedSlot(Slot var1);

   @Accessor("y")
   int getY();

   @Accessor("x")
   int getX();
}
