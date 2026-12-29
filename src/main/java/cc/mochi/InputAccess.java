package cc.mochi262;

import net.minecraft.world.entity.player.Input;
import net.minecraft.client.player.ClientInput;

public class InputAccess {
   public static void setPlayerInput(ClientInput input, Input playerInput) {
      input.keyPresses = playerInput;
   }
}
