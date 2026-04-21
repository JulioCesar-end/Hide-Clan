package cn.xiaozhou233.orangex.event;

import cn.xiaozhou233.orangex.event.Event;

public class Cancellable
extends Event {
    private boolean cancelled;

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }
}
