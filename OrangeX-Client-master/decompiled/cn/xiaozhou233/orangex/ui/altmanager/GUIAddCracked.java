package cn.xiaozhou233.orangex.ui.altmanager;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.alts.Alt;
import cn.xiaozhou233.orangex.ui.altmanager.GUIAltManager;
import java.io.IOException;
import java.util.UUID;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;

public class GUIAddCracked
extends GuiScreen {
    private GuiTextField nameField;

    public void initGui() {
        this.buttonList.clear();
        this.nameField = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 100, this.height / 2 - 10, 200, 20);
        this.nameField.setMaxStringLength(32);
        this.buttonList.add(new GuiButton(1, this.width / 2 - 50, this.height / 2 + 20, 100, 20, "Save"));
        this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height / 2 + 45, 100, 20, "Back"));
    }

    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 1: {
                this.save();
                break;
            }
            case 0: {
                this.mc.displayGuiScreen((GuiScreen)new GUIAltManager());
            }
        }
    }

    private void save() {
        String name = this.nameField.getText().trim();
        if (!name.isEmpty()) {
            Alt alt = new Alt(name, UUID.randomUUID(), "", 0L);
            OrangeX.getInstance().getAltManager().addAlt(alt);
            this.mc.displayGuiScreen((GuiScreen)new GUIAltManager());
        }
    }

    public void updateScreen() {
        super.updateScreen();
        this.nameField.updateCursorCounter();
    }

    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        this.nameField.textboxKeyTyped(typedChar, keyCode);
        if (keyCode == 28) {
            this.save();
        }
        super.keyTyped(typedChar, keyCode);
    }

    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.nameField.mouseClicked(mouseX, mouseY, mouseButton);
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "Add Cracked", this.width / 2, this.height / 2 - 30, 0xFFFFFF);
        this.nameField.drawTextBox();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public boolean doesGuiPauseGame() {
        return false;
    }
}
