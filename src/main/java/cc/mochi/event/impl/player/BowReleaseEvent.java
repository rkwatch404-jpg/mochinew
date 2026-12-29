package cc.mochi.event.impl.player;

import cc.mochi.event.types.Event;
import net.minecraft.Player;

public record BowReleaseEvent(Player player) implements Event {
}
