package cn.xiaozhou233.orangex.ui.clickgui.render;

import cn.xiaozhou233.orangex.OrangeX;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class GuiRenderUtils {
    private static final Minecraft mc = Minecraft.getMinecraft();

    public static void drawRect(double x, double y, double w, double h, int color) {
        Gui.drawRect((int)((int)x), (int)((int)y), (int)((int)(x + w)), (int)((int)(y + h)), (int)color);
    }

    public static void drawString(String text, double x, double y, int color) {
        OrangeX.getInstance().getFontManager().JelloRegular16.drawString(text, (float)x, (float)y, color);
    }

    public static void drawCenteredString(String text, double x, double y, int color) {
        OrangeX.getInstance().getFontManager().MontserratRegular18.drawString(text, (float)x - (float)OrangeX.getInstance().getFontManager().MontserratLight18.getStringWidth(text) / 2.0f, (float)y, color);
    }

    public static void enableBlend() {
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
    }

    public static void disableBlend() {
        GL11.glDisable((int)3042);
    }

    public static int blendColor(int color1, int color2, float ratio) {
        if (ratio <= 0.0f) {
            return color1;
        }
        if (ratio >= 1.0f) {
            return color2;
        }
        int a1 = color1 >> 24 & 0xFF;
        int r1 = color1 >> 16 & 0xFF;
        int g1 = color1 >> 8 & 0xFF;
        int b1 = color1 & 0xFF;
        int a2 = color2 >> 24 & 0xFF;
        int r2 = color2 >> 16 & 0xFF;
        int g2 = color2 >> 8 & 0xFF;
        int b2 = color2 & 0xFF;
        int a = (int)((float)a1 + (float)(a2 - a1) * ratio);
        int r = (int)((float)r1 + (float)(r2 - r1) * ratio);
        int g = (int)((float)g1 + (float)(g2 - g1) * ratio);
        int b = (int)((float)b1 + (float)(b2 - b1) * ratio);
        return a << 24 | r << 16 | g << 8 | b;
    }
}
