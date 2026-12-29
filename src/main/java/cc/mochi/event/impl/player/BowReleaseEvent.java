package cc.mochi.event.impl.player;

import cc.mochi.event.types.Event;
import net.minecraft.world.entity.player.Player;

public record BowReleaseEvent(Player player) implements Event {
}
