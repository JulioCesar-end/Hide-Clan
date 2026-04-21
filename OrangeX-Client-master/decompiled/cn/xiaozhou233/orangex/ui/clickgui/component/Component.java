package cn.xiaozhou233.orangex.ui.clickgui.component;

import cn.xiaozhou233.orangex.ui.clickgui.panel.Panel;
import lombok.Generated;

public abstract class Component {
    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected Component parent;
    protected boolean visible = true;

    public Component(double x, double y, double width, double height, Component parent) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.parent = parent;
    }

    public abstract void render(int var1, int var2, float var3);

    public void update(int mouseX, int mouseY) {
    }

    public void mouseClicked(int mouseX, int mouseY, int button) {
    }

    public void mouseReleased(int mouseX, int mouseY, int button) {
    }

    public void keyTyped(char typedChar, int keyCode) {
    }

    public boolean isHovered(int mouseX, int mouseY) {
        double px = this.getAbsoluteX();
        double py = this.getAbsoluteY();
        return (double)mouseX >= px && (double)mouseX <= px + this.width && (double)mouseY >= py && (double)mouseY <= py + this.height;
    }

    public double getAbsoluteX() {
        return this.parent == null ? this.x : this.parent.getAbsoluteX() + this.x;
    }

    public double getAbsoluteY() {
        return this.parent == null ? this.y : this.parent.getAbsoluteY() + this.y;
    }

    protected void setParent(Panel panel) {
        this.parent = this.parent;
    }

    public void setParent(Component parent) {
        this.parent = parent;
    }

    @Generated
    public void setX(double x) {
        this.x = x;
    }

    @Generated
    public void setY(double y) {
        this.y = y;
    }

    @Generated
    public double getWidth() {
        return this.width;
    }

    @Generated
    public double getHeight() {
        return this.height;
    }

    @Generated
    public void setWidth(double width) {
        this.width = width;
    }

    @Generated
    public void setHeight(double height) {
        this.height = height;
    }

    @Generated
    public boolean isVisible() {
        return this.visible;
    }

    @Generated
    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}
