package cn.xiaozhou233.orangex.ui.component;

import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;

/**
 * Botão arredondado com animação suave
 */
public class RoundedButton extends GuiButton {
    
    private double hoverAnimation = 0.0;
    private long lastUpdateTime = System.currentTimeMillis();
    
    // Cores customizáveis
    private int normalColor = 0xFF2C2C2C;
    private int hoverColor = 0xFF3A3A3A;
    private int textColor = 0xFFFFFFFF;
    private double cornerRadius = 4.0;

    public RoundedButton(int buttonId, int x, int y, String buttonText) {
        super(buttonId, x, y, buttonText);
    }

    public RoundedButton(int buttonId, int x, int y, int widthIn, int heightIn, String buttonText) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
    }

    /**
     * Define a cor normal do botão
     */
    public RoundedButton setNormalColor(int color) {
        this.normalColor = color;
        return this;
    }

    /**
     * Define a cor do botão quando hover
     */
    public RoundedButton setHoverColor(int color) {
        this.hoverColor = color;
        return this;
    }

    /**
     * Define a cor do texto
     */
    public RoundedButton setTextColor(int color) {
        this.textColor = color;
        return this;
    }

    /**
     * Define o raio dos cantos arredondados
     */
    public RoundedButton setCornerRadius(double radius) {
        this.cornerRadius = radius;
        return this;
    }

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY) {
        if (!this.visible) {
            return;
        }

        // Atualiza a animação de hover
        long currentTime = System.currentTimeMillis();
        double deltaTime = (currentTime - lastUpdateTime) / 1000.0;
        lastUpdateTime = currentTime;
        
        this.hovered = mouseX >= this.xPosition && mouseY >= this.yPosition && 
                       mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
        
        double targetAnimation = this.hovered ? 1.0 : 0.0;
        hoverAnimation = GuiRenderUtils.smoothLerp(hoverAnimation, targetAnimation, 0.15);

        // Calcula a cor com base na animação
        int backgroundColor = GuiRenderUtils.blendColor(normalColor, hoverColor, (float) hoverAnimation);
        
        // Se o botão estiver desabilitado, escurece a cor
        if (!this.enabled) {
            backgroundColor = GuiRenderUtils.blendColor(backgroundColor, 0xFF000000, 0.5f);
        }

        // Desenha o botão arredondado
        GuiRenderUtils.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.blendFunc(770, 771);
        
        GuiRenderUtils.drawRoundedRect(
            this.xPosition, 
            this.yPosition, 
            this.width, 
            this.height, 
            cornerRadius, 
            backgroundColor
        );

        // Desenha o texto centralizado
        int textColorFinal = this.enabled ? textColor : GuiRenderUtils.blendColor(textColor, 0xFF000000, 0.5f);
        
        GuiRenderUtils.drawCenteredString(
            this.displayString,
            this.xPosition + this.width / 2.0,
            this.yPosition + (this.height - 8) / 2.0,
            textColorFinal
        );

        GuiRenderUtils.disableBlend();
    }
}
