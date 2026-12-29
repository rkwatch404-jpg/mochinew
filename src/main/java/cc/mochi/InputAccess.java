package cc.mochi;

import net.minecraft.Input;
import net.minecraft.ClientInput;

public class InputAccess {
   public static void setPlayerInput(ClientInput input, Input playerInput) {
      input.keyPresses = playerInput;
   }
}
