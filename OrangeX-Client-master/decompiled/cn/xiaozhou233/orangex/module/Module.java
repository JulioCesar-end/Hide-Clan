package cn.xiaozhou233.orangex.module;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.KeybindValue;
import cn.xiaozhou233.orangex.module.value.Value;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public abstract class Module {
    protected final Minecraft mc = Minecraft.getMinecraft();
    protected final FontRenderer fr;
    protected final String name;
    protected KeybindValue keyBind;
    protected BooleanValue hide;
    protected final ModuleCategory category;
    protected boolean enabled;
    protected final List<Value<?>> values;

    public Module(String name, ModuleCategory category) {
        this.fr = this.mc.fontRendererObj;
        this.keyBind = new KeybindValue("Bind", "KeyBinding", 0);
        this.hide = new BooleanValue("HIDE", "Hide module in ArrayList", false);
        this.enabled = false;
        this.values = new ArrayList();
        this.name = name;
        this.category = category;
        this.addValues(this.keyBind, this.hide);
    }

    public Module(String name, ModuleCategory category, int defaultKey) {
        this(name, category);
        this.keyBind.setKey(defaultKey);
    }

    protected void onEnable() {
        System.out.println("[OrangeX] Enable " + this.name);
    }

    protected void onDisable() {
        System.out.println("[OrangeX] Disable " + this.name);
    }

    public void setEnabled(boolean setEnabled) {
        if (this.enabled == setEnabled) {
            return;
        }
        this.enabled = setEnabled;
        if (this.enabled) {
            if (OrangeX.getInstance().getEventBus().isRegistered(this)) {
                return;
            }
            try {
                OrangeX.getInstance().getEventBus().register(this);
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.onEnable();
        } else {
            if (!OrangeX.getInstance().getEventBus().isRegistered(this)) {
                return;
            }
            try {
                OrangeX.getInstance().getEventBus().unregister(this);
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.onDisable();
        }
    }

    public void toggle() {
        this.setEnabled(!this.enabled);
    }

    protected void addValue(Value<?> value) {
        this.values.add(value);
    }

    protected void addValues(Value<?> ... values) {
        for (Value<?> value : values) {
            this.addValue(value);
        }
    }

    public <T> Optional<Value<T>> getValue(String name, Class<T> type) {
        for (Value<?> v : this.values) {
            if (!v.getName().equalsIgnoreCase(name) || !type.isInstance(v.getValue())) continue;
            return Optional.of(v);
        }
        return Optional.empty();
    }

    @Generated
    public Minecraft getMc() {
        return this.mc;
    }

    @Generated
    public FontRenderer getFr() {
        return this.fr;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public ModuleCategory getCategory() {
        return this.category;
    }

    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }

    @Generated
    public KeybindValue getKeyBind() {
        return this.keyBind;
    }

    @Generated
    public void setKeyBind(KeybindValue keyBind) {
        this.keyBind = keyBind;
    }

    @Generated
    public BooleanValue getHide() {
        return this.hide;
    }

    @Generated
    public List<Value<?>> getValues() {
        return this.values;
    }
}
