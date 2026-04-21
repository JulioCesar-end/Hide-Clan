package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.value.KeybindValue;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.ValueComponent;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;
import net.minecraft.client.settings.GameSettings;

public class KeybindComponent
extends ValueComponent {
    private final KeybindValue value;
    private boolean listening = false;

    public KeybindComponent(double x, double y, double width, KeybindValue value, Component parent) {
        super(x, y, width, 16.0, parent);
        this.value = value;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        int bgColor = -15658733;
        if (this.isHovered(mouseX, mouseY)) {
            bgColor = GuiRenderUtils.blendColor(bgColor, -1, 0.05f);
        }
        GuiRenderUtils.enableBlend();
        GuiRenderUtils.drawRect(ax, ay, this.width, this.height, bgColor);
        String keyName = this.listening ? "..." : ((Integer)this.value.getValue() == 0 ? "None" : GameSettings.getKeyDisplayString((int)((Integer)this.value.getValue())));
        GuiRenderUtils.drawString(this.value.getName() + ": " + keyName, ax + 6.0, ay + 4.0, -3287308);
        GuiRenderUtils.disableBlend();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!this.isHovered(mouseX, mouseY)) {
            if (this.listening) {
                this.value.setKey(button - 100);
                this.listening = false;
                this.applyValue();
            }
            return;
        }
        if (this.listening) {
            this.value.setKey(button - 100);
            this.listening = false;
            this.applyValue();
        } else if (button == 0) {
            this.listening = true;
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) {
        if (!this.listening) {
            return;
        }
        if (keyCode == 1) {
            this.listening = false;
            return;
        }
        if (keyCode == 211 || keyCode == 14) {
            this.value.setValue(0);
            this.listening = false;
            this.applyValue();
            return;
        }
        this.value.setKey(keyCode);
        this.listening = false;
        this.applyValue();
    }

    @Override
    public void applyValue() {
    }
}
