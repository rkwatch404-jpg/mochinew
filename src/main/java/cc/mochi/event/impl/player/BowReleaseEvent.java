package cc.mochi262.event.impl.player;

import cc.mochi262.event.types.Event;
import net.minecraft.world.entity.player.Player;

public record BowReleaseEvent(Player player) implements Event {
}
