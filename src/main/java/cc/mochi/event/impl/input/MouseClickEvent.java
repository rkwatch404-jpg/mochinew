package cc.mochi262.event.impl.input;

import cc.mochi262.event.types.Event;

public record MouseClickEvent(int button, int action, int mods) implements Event {
}
