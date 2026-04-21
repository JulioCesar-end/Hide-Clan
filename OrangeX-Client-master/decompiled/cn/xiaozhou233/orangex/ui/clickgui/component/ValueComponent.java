package cn.xiaozhou233.orangex.ui.clickgui.component;

import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;

public abstract class ValueComponent
extends Component {
    public ValueComponent(double x, double y, double width, double height, Component parent) {
        super(x, y, width, height, parent);
    }

    public abstract void applyValue();

    protected void drawBackground(int mouseX, int mouseY) {
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        int bgColor = -15658733;
        if (this.isHovered(mouseX, mouseY)) {
            bgColor = GuiRenderUtils.blendColor(bgColor, -1, 0.05f);
        }
        GuiRenderUtils.drawRect(ax, ay, this.width, this.height, bgColor);
    }
}
