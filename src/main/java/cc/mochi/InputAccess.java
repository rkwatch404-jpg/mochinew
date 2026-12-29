package cc.mochi;

import n;
import net.minecraft.client.player.ClientInput;

public class InputAccess {
   public static void setPlayerInput(ClientInput input, Input playerInput) {
      input.keyPresses = playerInput;
   }
}
