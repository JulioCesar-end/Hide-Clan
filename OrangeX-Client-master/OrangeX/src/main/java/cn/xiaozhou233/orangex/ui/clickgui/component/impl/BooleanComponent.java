package cn.xiaozhou233.orangex.ui.clickgui.component.impl;

import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.ui.clickgui.component.Component;
import cn.xiaozhou233.orangex.ui.clickgui.component.ValueComponent;
import cn.xiaozhou233.orangex.ui.clickgui.render.GuiRenderUtils;

public class BooleanComponent extends ValueComponent {

    private final BooleanValue value;
    
    // Animação suave
    private double animationProgress = 0.0;
    private long lastUpdateTime = System.currentTimeMillis();

    public BooleanComponent(double x, double y, double width, BooleanValue value, Component parent) {
        super(x, y, width, 16, parent);
        this.value = value;
        // Inicializa a animação com o valor atual
        this.animationProgress = value.getValue() ? 1.0 : 0.0;
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        double ax = getAbsoluteX();
        double ay = getAbsoluteY();

        // Atualiza a animação
        long currentTime = System.currentTimeMillis();
        double deltaTime = (currentTime - lastUpdateTime) / 1000.0;
        lastUpdateTime = currentTime;
        
        double targetProgress = value.getValue() ? 1.0 : 0.0;
        animationProgress = GuiRenderUtils.smoothLerp(animationProgress, targetProgress, 0.15);
        
        // Dimensões do toggle (estilo iOS/moderno)
        double toggleWidth = 32;
        double toggleHeight = 16;
        double toggleX = ax + width - toggleWidth - 8;
        double toggleY = ay + (height - toggleHeight) / 2;
        
        // Raio do círculo interno
        double circleRadius = (toggleHeight - 4) / 2;
        
        // Posição do círculo (animada)
        double circleStartX = toggleX + circleRadius + 2;
        double circleEndX = toggleX + toggleWidth - circleRadius - 2;
        double circleX = circleStartX + (circleEndX - circleStartX) * animationProgress;
        double circleY = toggleY + toggleHeight / 2;
        
        // Cores
        int offColor = 0xFF3A3A3A;  // Cinza escuro quando desligado
        int onColor = 0xFF4CAF50;   // Verde quando ligado
        int backgroundColor = GuiRenderUtils.blendColor(offColor, onColor, (float) animationProgress);
        
        // Cor do círculo (sempre branco)
        int circleColor = 0xFFFFFFFF;
        
        // Efeito hover
        if (isHovered(mouseX, mouseY)) {
            backgroundColor = GuiRenderUtils.blendColor(backgroundColor, 0xFFFFFFFF, 0.1f);
        }

        GuiRenderUtils.enableBlend();

        // Desenha o fundo do componente
        drawBackground(mouseX, mouseY);
        
        // Desenha o toggle arredondado
        GuiRenderUtils.drawRoundedRect(toggleX, toggleY, toggleWidth, toggleHeight, toggleHeight / 2, backgroundColor);
        
        // Desenha o círculo interno
        GuiRenderUtils.drawCircle(circleX, circleY, circleRadius, circleColor);
        
        // Desenha o texto do valor
        GuiRenderUtils.drawString(value.getName(), ax + 8, ay + 6, 0xFFFFFFFF);

        GuiRenderUtils.disableBlend();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!isHovered(mouseX, mouseY)) return;
        if (button == 0) {
            value.setValue(!value.getValue());
            applyValue();
        }
    }

    @Override
    public void applyValue() {
    }
}
