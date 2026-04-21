package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.DragComponent;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;

public class NumberComponent
extends DragComponent {
    private final NumberValue value;

    public NumberComponent(double x, double y, double width, NumberValue value, Component parent) {
        super(x, y, width, 14.0, parent);
        this.value = value;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        int fillColor;
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        double min = this.value.getMin();
        double max = this.value.getMax();
        double cur = (Double)this.value.getValue();
        double ratio = (cur - min) / (max - min);
        ratio = Math.max(0.0, Math.min(1.0, ratio));
        double fillWidth = ratio * (this.width - 10.0);
        int bgColor = -15658733;
        int n = fillColor = ClickGUI.theme.is("Catppuccin") ? -3430665 : -13726889;
        if (this.isHovered(mouseX, mouseY) || this.dragging) {
            bgColor = GuiRenderUtils.blendColor(bgColor, -1, 0.05f);
        }
        GuiRenderUtils.enableBlend();
        GuiRenderUtils.drawRect(ax, ay, this.width, this.height, bgColor);
        GuiRenderUtils.drawRect(ax + 5.0, ay + 9.0, fillWidth, 2.0, fillColor);
        String text = this.value.getName() + ": " + String.format("%.2f", cur);
        GuiRenderUtils.drawString(text, ax + 6.0, ay + 3.0, -3287308);
        GuiRenderUtils.disableBlend();
    }

    @Override
    protected void onDrag(int mouseX, int mouseY) {
        double ax = this.getAbsoluteX();
        double rel = (double)mouseX - ax - 5.0;
        double ratio = rel / (this.width - 10.0);
        ratio = Math.max(0.0, Math.min(1.0, ratio));
        double newVal = this.value.getMin() + ratio * (this.value.getMax() - this.value.getMin());
        this.value.setValue(newVal);
        this.applyValue();
    }

    @Override
    public void applyValue() {
    }
}
