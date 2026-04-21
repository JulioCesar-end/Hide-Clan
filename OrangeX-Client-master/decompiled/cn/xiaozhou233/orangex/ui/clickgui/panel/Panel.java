package cn.xiaozhou233.orangex.ui.clickgui.panel;

import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class Panel
extends Component {
    private final String title;
    private final List<Component> components = new ArrayList<Component>();
    private boolean dragging;
    private double dragX;
    private double dragY;
    private boolean open = true;
    private final double headerHeight = 18.0;

    public Panel(String title, double x, double y, double width) {
        super(x, y, width, 0.0, null);
        this.title = title;
        this.height = 18.0;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        GuiRenderUtils.enableBlend();
        boolean isCatppuccin = ClickGUI.theme.is("Catppuccin");
        boolean isCustom = ClickGUI.theme.is("Custom");
        if (isCatppuccin || isCustom) {
            int headerColor = isCustom ? ClickGUI.getColor() : -15658733;
            GuiRenderUtils.drawRect(ax, ay, this.width, 18.0, headerColor);
            GuiRenderUtils.drawString(this.title, ax + 18.0, ay + 6.0, -1);
            GuiRenderUtils.drawString(this.open ? "-" : "+", ax + this.width - 15.0, ay + 6.0, -1);
            String icon = this.getCategoryIcon(this.title);
            GuiRenderUtils.drawString(icon, ax + 5.0, ay + 6.0, -1);
        } else {
            GuiRenderUtils.drawRect(ax, ay, this.width, 18.0, new Color(32, 32, 32, 255).getRGB());
            GuiRenderUtils.drawCenteredString(this.title, ax + this.width / 2.0, ay + 5.0, new Color(255, 255, 255, 255).getRGB());
        }
        if (!this.open) {
            GuiRenderUtils.disableBlend();
            return;
        }
        if (isCatppuccin || isCustom) {
            GuiRenderUtils.drawRect(ax, ay + 18.0, this.width, this.height - 18.0, -15658733);
        } else {
            GuiRenderUtils.drawRect(ax, ay + 18.0, this.width, this.height - 18.0, new Color(22, 22, 22, 230).getRGB());
        }
        double offsetY = 18.0;
        for (Component component : this.components) {
            if (!component.isVisible()) continue;
            component.setY(offsetY);
            component.render(mouseX, mouseY, partialTicks);
            offsetY += component.getHeight();
        }
        this.height = offsetY;
        GuiRenderUtils.disableBlend();
    }

    @Override
    public void update(int mouseX, int mouseY) {
        if (this.dragging) {
            this.x = (double)mouseX - this.dragX;
            this.y = (double)mouseY - this.dragY;
        }
        if (!this.open) {
            return;
        }
        for (Component component : this.components) {
            component.update(mouseX, mouseY);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (this.isHeaderHovered(mouseX, mouseY)) {
            if (button == 0) {
                this.dragging = true;
                this.dragX = (double)mouseX - this.x;
                this.dragY = (double)mouseY - this.y;
            }
            if (button == 1) {
                this.open = !this.open;
            }
            return;
        }
        if (!this.open) {
            return;
        }
        for (Component component : this.components) {
            component.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int button) {
        this.dragging = false;
        if (!this.open) {
            return;
        }
        for (Component component : this.components) {
            component.mouseReleased(mouseX, mouseY, button);
        }
    }

    public boolean isHeaderHovered(int mouseX, int mouseY) {
        double px = this.getAbsoluteX();
        double py = this.getAbsoluteY();
        return (double)mouseX >= px && (double)mouseX <= px + this.width && (double)mouseY >= py && (double)mouseY <= py + 18.0;
    }

    @Override
    public boolean isHovered(int mouseX, int mouseY) {
        double px = this.getAbsoluteX();
        double py = this.getAbsoluteY();
        return (double)mouseX >= px && (double)mouseX <= px + this.width && (double)mouseY >= py && (double)mouseY <= py + this.height;
    }

    public void addComponent(Component component) {
        component.setParent((Component)this);
        this.components.add(component);
    }

    private String getCategoryIcon(String title) {
        switch (title.toLowerCase()) {
            case "movement": {
                return "M";
            }
            case "misc": {
                return "?";
            }
            case "combat": {
                return "\u2694";
            }
            case "exploit": {
                return "E";
            }
            case "world": {
                return "W";
            }
            case "player": {
                return "\ud83d\udc64";
            }
            case "render": {
                return "\ud83d\udc41\ufe0f";
            }
            case "fun": {
                return "F";
            }
        }
        return "#";
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) {
        super.keyTyped(typedChar, keyCode);
        for (Component c : this.components) {
            c.keyTyped(typedChar, keyCode);
        }
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public List<Component> getComponents() {
        return this.components;
    }

    @Generated
    public boolean isOpen() {
        return this.open;
    }
}
