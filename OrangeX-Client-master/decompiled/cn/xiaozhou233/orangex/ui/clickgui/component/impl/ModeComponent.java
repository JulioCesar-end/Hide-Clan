package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.value.ModeValue;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.ValueComponent;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;

public class ModeComponent
extends ValueComponent {
    private final ModeValue value;

    public ModeComponent(double x, double y, double width, ModeValue value, Component parent) {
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
        String text = this.value.getName() + ": " + (String)this.value.getValue();
        GuiRenderUtils.drawString(text, ax + 6.0, ay + 4.0, -3287308);
        GuiRenderUtils.disableBlend();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!this.isHovered(mouseX, mouseY)) {
            return;
        }
        if (button == 0) {
            this.value.next();
        } else if (button == 1) {
            this.value.previous();
        }
        this.applyValue();
    }

    @Override
    public void applyValue() {
    }
}
