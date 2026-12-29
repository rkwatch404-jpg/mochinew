package cc.mochi262.event.impl.input;

import cc.mochi262.event.types.Event;

public record KeyInputEvent(int key, int action) implements Event {
}
