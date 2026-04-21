package cn.xiaozhou233.orangex.ui.clickgui;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.config.ConfigManager;
import cn.xiaozhou233.orangex.config.PanelPosition;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.KeybindValue;
import cn.xiaozhou233.orangex.module.value.ModeValue;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import cn.xiaozhou233.orangex.module.value.Value;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.impl.BooleanComponent;
import cn.xiaozhou233.orangex.ui.clickgui.component.impl.KeybindComponent;
import cn.xiaozhou233.orangex.ui.clickgui.component.impl.ModeComponent;
import cn.xiaozhou233.orangex.ui.clickgui.component.impl.ModuleButton;
import cn.xiaozhou233.orangex.ui.clickgui.component.impl.NumberComponent;
import cn.xiaozhou233.orangex.ui.clickgui.panel.Panel;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class ClickGuiScreen
extends GuiScreen {
    private final List<Panel> panels = new ArrayList<Panel>();
    private Panel draggingPanel = null;

    public void initGui() {
        double margin;
        this.panels.clear();
        ScaledResolution sr = new ScaledResolution(this.mc);
        double screenWidth = sr.getScaledWidth_double();
        double screenHeight = sr.getScaledHeight_double();
        double startX = margin = 20.0;
        double startY = margin;
        double panelWidth = 120.0;
        double panelHeaderHeight = 20.0;
        double gap = 10.0;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (startX + panelWidth > screenWidth - margin) {
                startX = margin;
                startY += panelHeaderHeight + gap;
            }
            PanelPosition position = OrangeX.getInstance().getConfigManager().getPanelPosition(category.name());
            double x = startX;
            double y = startY;
            if (position != null) {
                x = Math.max(0.0, Math.min(position.getX(), screenWidth - panelWidth));
                y = Math.max(0.0, Math.min(position.getY(), screenHeight - panelHeaderHeight));
            }
            Panel panel = new Panel(category.name(), x, y, panelWidth);
            for (Module module : OrangeX.getInstance().getModuleManager().getModulesByCategory(category)) {
                ModuleButton button = new ModuleButton(0.0, 0.0, panelWidth, module, (Component)panel);
                KeybindValue toggleKeybinding = null;
                for (Value<?> value : module.getValues()) {
                    if (value instanceof BooleanValue) {
                        button.addComponent(new BooleanComponent(0.0, 0.0, panelWidth, (BooleanValue)value, (Component)button));
                        continue;
                    }
                    if (value instanceof NumberValue) {
                        button.addComponent(new NumberComponent(0.0, 0.0, panelWidth, (NumberValue)value, (Component)button));
                        continue;
                    }
                    if (value instanceof ModeValue) {
                        button.addComponent(new ModeComponent(0.0, 0.0, panelWidth, (ModeValue)value, (Component)button));
                        continue;
                    }
                    if (!(value instanceof KeybindValue)) continue;
                    if (value.getName().equals("Bind")) {
                        toggleKeybinding = (KeybindValue)value;
                        continue;
                    }
                    button.addComponent(new KeybindComponent(0.0, 0.0, panelWidth, (KeybindValue)value, (Component)button));
                }
                if (toggleKeybinding != null) {
                    button.addComponent(new KeybindComponent(0.0, 0.0, panelWidth, toggleKeybinding, (Component)button));
                }
                panel.addComponent(button);
            }
            this.panels.add(panel);
            startX += panelWidth + gap;
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        Gui.drawRect((int)0, (int)0, (int)this.width, (int)this.height, (int)new Color(50, 50, 50, 100).getRGB());
        for (Panel panel : this.panels) {
            panel.update(mouseX, mouseY);
            panel.render(mouseX, mouseY, partialTicks);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        for (int i = this.panels.size() - 1; i >= 0; --i) {
            Panel panel = this.panels.get(i);
            if (!panel.isHovered(mouseX, mouseY) && !panel.isHeaderHovered(mouseX, mouseY)) continue;
            this.panels.remove(panel);
            this.panels.add(panel);
            panel.mouseClicked(mouseX, mouseY, mouseButton);
            if (mouseButton == 0 && panel.isHeaderHovered(mouseX, mouseY)) {
                this.draggingPanel = panel;
            }
            return;
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    protected void mouseReleased(int mouseX, int mouseY, int state) {
        if (this.draggingPanel != null) {
            this.draggingPanel.mouseReleased(mouseX, mouseY, state);
            ConfigManager configManager = OrangeX.getInstance().getConfigManager();
            configManager.setPanelPosition(this.draggingPanel.getTitle(), new PanelPosition(this.draggingPanel.getAbsoluteX(), this.draggingPanel.getAbsoluteY()));
            this.draggingPanel = null;
        }
        super.mouseReleased(mouseX, mouseY, state);
    }

    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        for (Panel panel : this.panels) {
            panel.keyTyped(typedChar, keyCode);
        }
        if (keyCode == 1) {
            this.mc.displayGuiScreen(null);
        }
        super.keyTyped(typedChar, keyCode);
    }

    public boolean doesGuiPauseGame() {
        return false;
    }

    public void onGuiClosed() {
        super.onGuiClosed();
        OrangeX.getInstance().getConfigManager().saveConfig();
    }
}
