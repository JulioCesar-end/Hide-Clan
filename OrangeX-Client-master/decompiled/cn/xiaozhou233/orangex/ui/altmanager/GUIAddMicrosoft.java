package cn.xiaozhou233.orangex.ui.altmanager;

import cn.xiaozhou233.orangex.alts.AltLoginThread;
import cn.xiaozhou233.orangex.ui.altmanager.GUIAltManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GUIAddMicrosoft
extends GuiScreen {
    private AltLoginThread loginThread;

    public void initGui() {
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height / 2 + 20, 100, 20, "Start Login"));
        this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height / 2 + 45, 100, 20, "Back"));
    }

    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 1: {
                if (this.loginThread != null && this.loginThread.isAlive()) break;
                this.loginThread = new AltLoginThread(null);
                this.loginThread.start();
                break;
            }
            case 0: {
                this.mc.displayGuiScreen((GuiScreen)new GUIAltManager());
            }
        }
    }

    public void updateScreen() {
        super.updateScreen();
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "Add Microsoft", this.width / 2, this.height / 2 - 40, 0xFFFFFF);
        String status = "NONE";
        if (this.loginThread != null) {
            status = this.loginThread.getStatus();
        }
        this.drawCenteredString(this.fontRendererObj, "Status: " + status, this.width / 2, this.height / 2 - 10, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public boolean doesGuiPauseGame() {
        return false;
    }
}
