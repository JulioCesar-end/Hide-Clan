package net.raphimc.minecraftauth.util.holder.listener;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.raphimc.minecraftauth.util.holder.listener.BasicChangeListener;
import net.raphimc.minecraftauth.util.holder.listener.ChangeListener;
import org.jetbrains.annotations.ApiStatus;

public class ChangeListeners {
    private final List<ChangeListener> changeListeners = new ArrayList<ChangeListener>();

    public synchronized void add(ChangeListener listener) {
        this.changeListeners.add(listener);
    }

    public synchronized void add(BasicChangeListener listener) {
        this.changeListeners.add(listener);
    }

    public synchronized boolean remove(ChangeListener listener) {
        return this.changeListeners.remove(listener);
    }

    public synchronized boolean remove(BasicChangeListener listener) {
        return this.changeListeners.remove(listener);
    }

    @ApiStatus.Internal
    public synchronized <T> void invoke(T oldValue, T newValue) {
        if (!Objects.equals(oldValue, newValue)) {
            for (ChangeListener listener : this.changeListeners) {
                listener.onChange(oldValue, newValue);
            }
        }
    }
}
