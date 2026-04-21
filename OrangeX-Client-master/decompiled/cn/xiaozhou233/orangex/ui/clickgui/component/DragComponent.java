package cn.xiaozhou233.orangex.ui.clickgui.component;

import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.ValueComponent;
import org.lwjgl.input.Mouse;

public abstract class DragComponent
extends ValueComponent {
    protected boolean dragging = false;

    public DragComponent(double x, double y, double width, double height, Component parent) {
        super(x, y, width, height, parent);
    }

    protected void onDragStart(int mouseX, int mouseY) {
    }

    protected abstract void onDrag(int var1, int var2);

    protected void onDragEnd(int mouseX, int mouseY) {
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (button != 0) {
            return;
        }
        if (!this.isHovered(mouseX, mouseY)) {
            return;
        }
        this.dragging = true;
        this.onDragStart(mouseX, mouseY);
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int button) {
        if (button == 0 && this.dragging) {
            this.dragging = false;
            this.onDragEnd(mouseX, mouseY);
        }
    }

    @Override
    public void update(int mouseX, int mouseY) {
        if (this.dragging && !Mouse.isButtonDown((int)0)) {
            this.dragging = false;
            this.onDragEnd(mouseX, mouseY);
            return;
        }
        if (this.dragging) {
            this.onDrag(mouseX, mouseY);
        }
    }
}
