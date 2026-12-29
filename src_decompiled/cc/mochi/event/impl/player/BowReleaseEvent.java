package cc.mochi.event.impl.player;

import cc.mochi.event.types.Event;
import net.minecraft.class_1657;

public record BowReleaseEvent(class_1657 player) implements Event {
}
