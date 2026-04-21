package cn.xiaozhou233.orangex.module.value;

import cn.xiaozhou233.orangex.module.value.Value;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;

public class ModeValue
extends Value<String> {
    private final List<String> modes;

    public ModeValue(String name, String description, String defaultValue, String ... modes) {
        super(name, description, defaultValue);
        this.modes = Arrays.asList(modes);
    }

    public boolean is(String mode) {
        return ((String)this.getValue()).equalsIgnoreCase(mode);
    }

    public int getIndex() {
        return this.modes.indexOf(this.getValue());
    }

    public void setIndex(int index) {
        if (index < 0 || index >= this.modes.size()) {
            return;
        }
        this.setValue(this.modes.get(index));
    }

    public void next() {
        int index = this.getIndex();
        if (index < 0) {
            index = 0;
        }
        if (++index >= this.modes.size()) {
            index = 0;
        }
        this.setIndex(index);
    }

    public void previous() {
        int index = this.getIndex();
        if (index < 0) {
            index = 0;
        }
        if (--index < 0) {
            index = this.modes.size() - 1;
        }
        this.setIndex(index);
    }

    public String getCurrentMode() {
        return (String)this.getValue();
    }

    public boolean isValidMode(String mode) {
        return this.modes.contains(mode);
    }

    @Override
    public Class<String> getValueClass() {
        return String.class;
    }

    @Generated
    public List<String> getModes() {
        return this.modes;
    }
}
