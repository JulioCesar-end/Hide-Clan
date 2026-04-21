package net.raphimc.minecraftauth.util.holder.listener;

@FunctionalInterface
public interface ChangeListener {
    public <T> void onChange(T var1, T var2);
}
