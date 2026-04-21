package cn.xiaozhou233.orangex.module.value;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Value type for managing lists with add/remove/clear operations
 */
public class ListValue extends Value<List<String>> {
    private final Consumer<String> onAdd;
    private final Consumer<String> onRemove;
    private final Runnable onClear;
    private final String itemType; // "Player", "Clan", etc.

    public ListValue(String name, String description, String itemType,
                     Consumer<String> onAdd, Consumer<String> onRemove, Runnable onClear) {
        super(name, description, new ArrayList<>());
        this.itemType = itemType;
        this.onAdd = onAdd;
        this.onRemove = onRemove;
        this.onClear = onClear;
    }

    public void add(String item) {
        if (onAdd != null) {
            onAdd.accept(item);
        }
        if (!getValue().contains(item)) {
            getValue().add(item);
        }
    }

    public void remove(String item) {
        if (onRemove != null) {
            onRemove.accept(item);
        }
        getValue().remove(item);
    }

    public void clear() {
        if (onClear != null) {
            onClear.run();
        }
        getValue().clear();
    }

    public String getItemType() {
        return itemType;
    }

    @Override
    public Class<List<String>> getValueClass() {
        return (Class<List<String>>) (Class<?>) List.class;
    }
}
