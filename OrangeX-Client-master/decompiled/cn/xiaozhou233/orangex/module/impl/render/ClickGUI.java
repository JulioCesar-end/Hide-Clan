package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.ModeValue;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import cn.xiaozhou233.orangex.ui.clickgui.ClickGuiScreen;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;

public class ClickGUI
extends Module {
    public static final ModeValue theme = new ModeValue("Theme", "Appearance theme", "Catppuccin", "Old", "Catppuccin", "Custom");
    public static final NumberValue red = new NumberValue("Red", "Custom red color", 216.0, 0.0, 255.0, 1.0);
    public static final NumberValue green = new NumberValue("Green", "Custom green color", 180.0, 0.0, 255.0, 1.0);
    public static final NumberValue blue = new NumberValue("Blue", "Custom blue color", 254.0, 0.0, 255.0, 1.0);

    public ClickGUI() {
        super("GUI", ModuleCategory.RENDER);
        this.keyBind.setKey(54);
        this.addValues(theme, red, green, blue);
    }

    public static int getColor() {
        return new Color(((Double)red.getValue()).intValue(), ((Double)green.getValue()).intValue(), ((Double)blue.getValue()).intValue()).getRGB();
    }

    @Override
    protected void onEnable() {
        super.onEnable();
        this.mc.displayGuiScreen((GuiScreen)new ClickGuiScreen());
        this.setEnabled(false);
    }
}
