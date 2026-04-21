package cn.xiaozhou233.orangex.ui.altmanager;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.alts.Alt;
import cn.xiaozhou233.orangex.ui.altmanager.GUIAddCracked;
import cn.xiaozhou233.orangex.ui.altmanager.GUIAddMicrosoft;
import java.awt.Color;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;

public class GUIAltManager
extends GuiScreen {
    private int selectedIndex = -1;
    private int scroll = 0;
    private int lastClickIndex = -1;
    private long lastClickTime = 0L;
    private static final long DOUBLE_CLICK_DELAY = 250L;

    public void initGui() {
        this.buttonList.clear();
        this.selectedIndex = -1;
        this.lastClickIndex = -1;
        this.lastClickTime = 0L;
        this.buttonList.add(new GuiButton(1, this.width - 110, 10, 100, 20, "Add Cracked"));
        this.buttonList.add(new GuiButton(2, this.width - 110, 35, 100, 20, "Add Microsoft"));
        this.buttonList.add(new GuiButton(3, 10, this.height - 30, 60, 20, "Back"));
        this.buttonList.add(new GuiButton(5, 80, this.height - 30, 60, 20, "Delete"));
        this.buttonList.add(new GuiButton(4, this.width - 70, this.height - 30, 60, 20, "Login"));
    }

    protected void actionPerformed(GuiButton button) throws IOException {
        List<Alt> alts = OrangeX.getInstance().getAltManager().getAlts();
        switch (button.id) {
            case 1: {
                this.mc.displayGuiScreen((GuiScreen)new GUIAddCracked());
                break;
            }
            case 2: {
                this.mc.displayGuiScreen((GuiScreen)new GUIAddMicrosoft());
                break;
            }
            case 3: {
                this.mc.displayGuiScreen((GuiScreen)new GuiMultiplayer(null));
                break;
            }
            case 4: {
                if (this.selectedIndex < 0 || this.selectedIndex >= alts.size()) break;
                Alt alt = alts.get(this.selectedIndex);
                OrangeX.getInstance().getAltManager().login(alt);
                break;
            }
            case 5: {
                if (this.selectedIndex < 0 || this.selectedIndex >= alts.size()) break;
                Alt alt = alts.get(this.selectedIndex);
                OrangeX.getInstance().getAltManager().removeAlt(alt);
                this.selectedIndex = -1;
                this.lastClickIndex = -1;
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "Alt Manager", this.width / 2, 10, Color.WHITE.getRGB());
        this.mc.fontRendererObj.drawString("Current Account: \u00a7a" + Minecraft.getMinecraft().getSession().getUsername(), 10, 30, Color.WHITE.getRGB());
        List<Alt> alts = OrangeX.getInstance().getAltManager().getAlts();
        int startX = 10;
        int startY = 60;
        int listWidth = this.width - 20;
        int listHeight = this.height - 110;
        int lineHeight = 20;
        GUIAltManager.drawRect((int)(startX - 2), (int)(startY - 2), (int)(startX + listWidth + 2), (int)(startY + listHeight + 2), (int)0x55000000);
        int wheel = Mouse.getDWheel();
        if (wheel != 0) {
            this.scroll += wheel > 0 ? -20 : 20;
        }
        int maxScroll = Math.max(0, alts.size() * lineHeight - listHeight);
        if (this.scroll < 0) {
            this.scroll = 0;
        }
        if (this.scroll > maxScroll) {
            this.scroll = maxScroll;
        }
        for (int i = 0; i < alts.size(); ++i) {
            int y = startY + i * lineHeight - this.scroll;
            if (y < startY - lineHeight || y > startY + listHeight) continue;
            if (i == this.selectedIndex) {
                GUIAltManager.drawRect((int)startX, (int)y, (int)(startX + listWidth), (int)(y + lineHeight), (int)0x55FFFFFF);
            }
            this.mc.fontRendererObj.drawString(alts.get(i).getName(), startX + 5, y + 6, Color.WHITE.getRGB());
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton != 0) {
            return;
        }
        List<Alt> alts = OrangeX.getInstance().getAltManager().getAlts();
        int startX = 10;
        int startY = 60;
        int listWidth = this.width - 20;
        int listHeight = this.height - 110;
        int lineHeight = 20;
        for (int i = 0; i < alts.size(); ++i) {
            int y = startY + i * lineHeight - this.scroll;
            if (y < startY - lineHeight || y > startY + listHeight || mouseX < startX || mouseX > startX + listWidth || mouseY < y || mouseY > y + lineHeight) continue;
            long now = System.currentTimeMillis();
            if (this.lastClickIndex == i && now - this.lastClickTime <= 250L) {
                OrangeX.getInstance().getAltManager().login(alts.get(i));
                return;
            }
            this.selectedIndex = i;
            this.lastClickIndex = i;
            this.lastClickTime = now;
            break;
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        super.keyTyped(typedChar, keyCode);
        if (keyCode == 1) {
            this.mc.displayGuiScreen((GuiScreen)new GuiMultiplayer(null));
        }
    }

    public boolean doesGuiPauseGame() {
        return false;
    }
}
