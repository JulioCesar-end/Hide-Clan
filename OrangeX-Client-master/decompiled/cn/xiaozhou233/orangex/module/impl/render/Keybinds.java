package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender2D;
import cn.xiaozhou233.orangex.font.FontRenderer;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import org.greenrobot.eventbus.Subscribe;
import org.lwjgl.input.Keyboard;

public class Keybinds
extends Module {
    private final NumberValue posX = new NumberValue("PosX", "X Position %", 50.0, 0.0, 100.0, 1.0);
    private final NumberValue posY = new NumberValue("PosY", "Y Position %", 50.0, 0.0, 100.0, 1.0);
    private final NumberValue red = new NumberValue("Red", "Indicator Red", 0.0, 0.0, 255.0, 1.0);
    private final NumberValue green = new NumberValue("Green", "Indicator Green", 140.0, 0.0, 255.0, 1.0);
    private final NumberValue blue = new NumberValue("Blue", "Indicator Blue", 255.0, 0.0, 255.0, 1.0);

    public Keybinds() {
        super("KB", ModuleCategory.RENDER);
        this.addValues(this.posX, this.posY, this.red, this.green, this.blue);
    }

    @Subscribe
    public void onRender2D(EventRender2D event) {
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            return;
        }
        List bindedModules = OrangeX.getInstance().getModuleManager().getAllModules().stream().filter(m -> (Integer)m.getKeyBind().getValue() != 0).collect(Collectors.toList());
        if (bindedModules.isEmpty()) {
            return;
        }
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18;
        ScaledResolution sr = new ScaledResolution(this.mc);
        int screenW = sr.getScaledWidth();
        int screenH = sr.getScaledHeight();
        float width = 100.0f;
        for (Module m2 : bindedModules) {
            String keyName = Keyboard.getKeyName((int)((Integer)m2.getKeyBind().getValue()));
            float mWidth = font.getStringWidth(m2.getName()) + font.getStringWidth(keyName) + 30;
            if (!(mWidth > width)) continue;
            width = mWidth;
        }
        float headerHeight = 18.0f;
        float itemHeight = 14.0f;
        float padding = 5.0f;
        float height = headerHeight + (float)bindedModules.size() * itemHeight + padding;
        float x = (float)((double)screenW * (Double)this.posX.getValue() / 100.0);
        float y = (float)((double)screenH * (Double)this.posY.getValue() / 100.0);
        if (x + width > (float)screenW) {
            x = (float)screenW - width;
        }
        if (y + height > (float)screenH) {
            y = (float)screenH - height;
        }
        Gui.drawRect((int)((int)x), (int)((int)y), (int)((int)(x + width)), (int)((int)(y + height)), (int)new Color(0, 0, 0, 160).getRGB());
        Gui.drawRect((int)((int)x), (int)((int)y), (int)((int)(x + width)), (int)((int)(y + headerHeight)), (int)new Color(20, 20, 20, 180).getRGB());
        Gui.drawRect((int)((int)x), (int)((int)y), (int)((int)(x + 2.0f)), (int)((int)(y + headerHeight)), (int)new Color(((Double)this.red.getValue()).intValue(), ((Double)this.green.getValue()).intValue(), ((Double)this.blue.getValue()).intValue()).getRGB());
        font.drawStringWithShadow("\u2328 Keybinds", x + 6.0f, y + 4.0f, -1);
        float currentY = y + headerHeight + 2.0f;
        for (Module m3 : bindedModules) {
            String keyName = Keyboard.getKeyName((int)((Integer)m3.getKeyBind().getValue()));
            String formattedKey = keyName;
            if (formattedKey.equalsIgnoreCase("CAPITAL")) {
                formattedKey = "Caps-Lock";
            } else if (formattedKey.equalsIgnoreCase("LSHIFT")) {
                formattedKey = "L-Shift";
            } else if (formattedKey.equalsIgnoreCase("RSHIFT")) {
                formattedKey = "R-Shift";
            } else if (formattedKey.equalsIgnoreCase("LMENU")) {
                formattedKey = "L-Alt";
            } else if (formattedKey.equalsIgnoreCase("RMENU")) {
                formattedKey = "R-Alt";
            }
            font.drawStringWithShadow(m3.getName(), x + 6.0f, currentY, new Color(220, 220, 220).getRGB());
            font.drawStringWithShadow(formattedKey, x + width - (float)font.getStringWidth(formattedKey) - 6.0f, currentY, new Color(180, 180, 180).getRGB());
            currentY += itemHeight;
        }
    }
}
