package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.impl.render.ClickGUI;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class ModuleButton
extends Component {
    private final Module module;
    private final List<Component> components = new ArrayList<Component>();
    private boolean expanded = false;
    private final double baseHeight = 16.0;

    public ModuleButton(double x, double y, double width, Module module, Component parent) {
        super(x, y, width, 16.0, parent);
        this.module = module;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        int bgColor;
        double ax = this.getAbsoluteX();
        double ay = this.getAbsoluteY();
        boolean isCatppuccin = ClickGUI.theme.is("Catppuccin");
        if (isCatppuccin) {
            bgColor = this.module.isEnabled() ? -3430665 : 0;
        } else {
            int n = this.module.isEnabled() ? (ClickGUI.theme.is("Custom") ? ClickGUI.getColor() : -13726889) : (bgColor = Integer.MIN_VALUE);
        }
        if (this.isHovered(mouseX, mouseY)) {
            bgColor = GuiRenderUtils.blendColor(bgColor, -1, 0.15f);
        }
        GuiRenderUtils.enableBlend();
        GuiRenderUtils.drawRect(ax, ay, this.width, 16.0, bgColor);
        if (!isCatppuccin) {
            int statusColor = this.module.isEnabled() ? (ClickGUI.theme.is("Custom") ? ClickGUI.getColor() : -16711936) : -7829368;
            GuiRenderUtils.drawRect(ax, ay, 2.0, 16.0, statusColor);
        }
        int textColor = isCatppuccin && this.module.isEnabled() ? -1 : -1;
        GuiRenderUtils.drawString(this.module.getName(), ax + 6.0, ay + 6.0, textColor);
        if (isCatppuccin) {
            GuiRenderUtils.drawString(this.expanded ? "-" : ">", ax + this.width - 12.0, ay + 6.0, -7829368);
        }
        GuiRenderUtils.disableBlend();
        if (!this.expanded) {
            this.height = 16.0;
            return;
        }
        double offsetY = 16.0;
        for (Component component : this.components) {
            component.setY(offsetY);
            component.setWidth(this.width);
            component.render(mouseX, mouseY, partialTicks);
            offsetY += component.getHeight();
        }
        this.height = offsetY;
    }

    @Override
    public void update(int mouseX, int mouseY) {
        if (!this.expanded) {
            return;
        }
        for (Component component : this.components) {
            component.update(mouseX, mouseY);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (this.expanded) {
            for (Component component : this.components) {
                if (!component.isHovered(mouseX, mouseY)) continue;
                component.mouseClicked(mouseX, mouseY, button);
                return;
            }
        }
        if (!this.isHovered(mouseX, mouseY)) {
            return;
        }
        if (button == 0) {
            this.module.toggle();
        } else if (button == 1) {
            this.expanded = !this.expanded;
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int button) {
        for (Component component : this.components) {
            component.mouseReleased(mouseX, mouseY, button);
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) {
        if (!this.expanded) {
            return;
        }
        for (Component component : this.components) {
            component.keyTyped(typedChar, keyCode);
        }
    }

    public void addComponent(Component component) {
        component.setParent(this);
        this.components.add(component);
    }

    @Generated
    public boolean isExpanded() {
        return this.expanded;
    }
}
