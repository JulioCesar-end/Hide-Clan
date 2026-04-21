package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.ValueComponent;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;

public class BooleanComponent
extends ValueComponent {
    private final BooleanValue value;

    public BooleanComponent(double x, double y, double width, BooleanValue value, Component parent) {
        super(x, y, width, 16.0, parent);
        this.value = value;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        int boxColor;
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        double boxSize = 8.0;
        double boxX = ax + 4.0;
        double boxY = ay + (this.height - boxSize) / 2.0;
        int n = ((Boolean)this.value.getValue()).booleanValue() ? (ClickGUI.theme.is("Catppuccin") ? -3430665 : -13726889) : (boxColor = -13553084);
        if (this.isHovered(mouseX, mouseY)) {
            boxColor = GuiRenderUtils.blendColor(boxColor, -1, 0.12f);
        }
        GuiRenderUtils.enableBlend();
        this.drawBackground(mouseX, mouseY);
        GuiRenderUtils.drawRect(boxX, boxY, boxSize, boxSize, boxColor);
        GuiRenderUtils.drawString(this.value.getName(), ax + 4.0 + boxSize + 6.0, ay + 6.0, -3287308);
        GuiRenderUtils.disableBlend();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!this.isHovered(mouseX, mouseY)) {
            return;
        }
        if (button == 0) {
            this.value.setValue((Boolean)this.value.getValue() == false);
            this.applyValue();
        }
    }

    @Override
    public void applyValue() {
    }
}
