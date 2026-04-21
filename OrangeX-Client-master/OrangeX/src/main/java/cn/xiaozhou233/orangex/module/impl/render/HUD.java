package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender2D;
import cn.xiaozhou233.orangex.font.FontRenderer;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.ui.clickgui.utils.RenderUtil;
import net.minecraft.client.gui.ScaledResolution;
import org.greenrobot.eventbus.Subscribe;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class HUD extends Module {

    private float rainbowTick = 0f;

    // Modern theme colors (purple accent)
    private static final Color PURPLE_ACCENT = new Color(138, 43, 226, 255); // #8A2BE2
    private static final Color WATERMARK_BG = new Color(22, 22, 28, 200);
    private static final Color WATERMARK_BORDER = new Color(60, 60, 70, 180);
    private static final Color WATERMARK_TOP_BAR = new Color(138, 43, 226, 255);
    
    private static final int MARGIN = 6;
    private static final int MODULE_SPACING = 2;
    
    // Configurações de animação - PERFEIÇÃO ABSOLUTA
    private static final long ANIMATION_DURATION = 450; // 450ms - mais rápido e responsivo
    private static final float MAX_X_OFFSET = 80f; // Slide amplo e visível
    
    // Velocidades de interpolação - BALANCEADAS para fluidez + responsividade
    private static final float Y_LERP_SPEED = 0.18f; // Y fluido mas responsivo
    private static final float ALPHA_LERP_SPEED = 0.16f; // Alpha suave e rápido
    private static final float SLIDE_LERP_SPEED = 0.15f; // Slide fluido
    
    // Configurações de fade out
    private static final float FADE_OUT_Y_OFFSET = 15f; // Módulos sobem ao desativar
    private static final float FADE_OUT_EXTRA_SLIDE = 30f; // Slide extra no fade out
    
    // Threshold para considerar animação completa (elimina snap)
    private static final float SNAP_THRESHOLD = 0.5f; // Pixels para considerar "chegou"
    
    private final BooleanValue showWatermark = new BooleanValue("Watermark", "Show watermark", true);
    private final BooleanValue glowEffect = new BooleanValue("Glow", "Glow effect on text", false);
    
    // Sistema de animação baseado em tempo real - NÍVEL AAA
    private static class ModuleAnimation {
        long lastUpdateTime;
        float animationProgress; // 0.0 = desativado, 1.0 = ativado
        
        // Posições e valores interpolados independentes
        float targetY;
        float currentY;
        float initialY; // Y inicial para fade in suave
        
        // Valores interpolados para fluidez MÁXIMA
        float currentAlpha;
        float targetAlpha;
        
        float currentSlide;
        float targetSlide;
        
        // Estado para fade out
        boolean fadingOut;
        float fadeOutStartY;
        
        ModuleAnimation() {
            this.lastUpdateTime = System.currentTimeMillis();
            this.animationProgress = 0f;
            this.targetY = 0f;
            this.currentY = 0f;
            this.initialY = 0f;
            this.currentAlpha = 0f;
            this.targetAlpha = 0f;
            this.currentSlide = MAX_X_OFFSET;
            this.targetSlide = MAX_X_OFFSET;
            this.fadingOut = false;
            this.fadeOutStartY = 0f;
        }
    }
    
    private final Map<Module, ModuleAnimation> moduleAnimations = new HashMap<>();

    public HUD() {
        super("HUD", ModuleCategory.RENDER);
        
        addValue(showWatermark);
        addValue(glowEffect);

        // TODO: Remove this when config is implemented
        setEnabled(true);
    }

    @Subscribe
    public void onRender2D(EventRender2D event) {
        ScaledResolution sr = new ScaledResolution(mc);
        rainbowTick += event.getPartialTicks();

        if (showWatermark.getValue()) {
            renderModernWatermark();
        }
        renderModernArraylist(sr);
    }

    private void renderModernWatermark() {
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18; // Smaller font
        FontRenderer versionFont = OrangeX.getInstance().getFontManager().MontserratMedium16; // Using existing font
        
        String developers = "Developers";
        String client = " Client";
        String version = " v1.0";
        
        int developersWidth = font.getStringWidth(developers);
        int clientWidth = font.getStringWidth(client);
        int versionWidth = versionFont.getStringWidth(version);
        int totalWidth = developersWidth + clientWidth + versionWidth;
        
        int height = 20; // Compact height
        int x = 6;
        int y = 6;
        
        // Simple rectangle background (no rounded corners)
        RenderUtil.drawRect(x, y, totalWidth + 10, height, WATERMARK_BG);
        
        // Top accent bar (purple)
        RenderUtil.drawRect(x, y, totalWidth + 10, 2, WATERMARK_TOP_BAR);
        
        // Border
        RenderUtil.drawRect(x, y, 1, height, WATERMARK_BORDER); // Left
        RenderUtil.drawRect(x + totalWidth + 10 - 1, y, 1, height, WATERMARK_BORDER); // Right
        RenderUtil.drawRect(x, y + height - 1, totalWidth + 10, 1, WATERMARK_BORDER); // Bottom
        
        // Text rendering
        float textY = y + (height - font.getStringHeight(developers)) / 2f;
        float currentX = x + 5;
        
        // "Developers" in purple
        font.drawString(developers, currentX, textY, PURPLE_ACCENT.getRGB());
        currentX += developersWidth;
        
        // "Client" in white
        font.drawString(client, currentX, textY, new Color(255, 255, 255, 255).getRGB());
        currentX += clientWidth;
        
        // "v1.0" in gray (smaller font)
        versionFont.drawString(version, currentX, textY + 1, new Color(160, 160, 170, 255).getRGB());
    }

    private void renderModernArraylist(ScaledResolution sr) {
        // Obter módulos habilitados e ordenar por largura (maior para menor)
        List<Module> enabledModules = OrangeX.getInstance().getModuleManager()
                .getAllModules()
                .stream()
                .filter(Module::isEnabled)
                .filter(m -> !m.isHidden())
                .sorted(Comparator.comparingInt((Module m) ->
                        OrangeX.getInstance().getFontManager().MontserratMedium18.getStringWidth(m.getName().toLowerCase())).reversed())
                .collect(Collectors.toList());

        int screenWidth = sr.getScaledWidth();
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18;
        long currentTime = System.currentTimeMillis();

        // Calcular posições Y alvo para cada módulo
        float targetY = MARGIN;
        Map<Module, Float> targetPositions = new HashMap<>();
        
        for (Module module : enabledModules) {
            targetPositions.put(module, targetY);
            int textHeight = font.getStringHeight(module.getName().toLowerCase());
            targetY += textHeight + MODULE_SPACING;
        }

        // Coletar TODOS os módulos (ativos + em animação de saída)
        Set<Module> allModules = new HashSet<>(enabledModules);
        allModules.addAll(moduleAnimations.keySet());
        
        // Limpar módulos completamente invisíveis (animação finalizada)
        List<Module> toRemove = new ArrayList<>();
        for (Module module : moduleAnimations.keySet()) {
            if (!module.isEnabled()) {
                ModuleAnimation anim = moduleAnimations.get(module);
                // Remover apenas quando COMPLETAMENTE invisível
                if (anim.currentAlpha <= 0.005f && anim.animationProgress <= 0.0f) {
                    toRemove.add(module);
                }
            }
        }
        toRemove.forEach(moduleAnimations::remove);
        allModules.removeAll(toRemove);

        // Atualizar animações baseadas em TEMPO REAL - ULTRA FLUIDO
        for (Module module : allModules) {
            boolean isEnabled = module.isEnabled();
            
            // Obter ou criar animação
            ModuleAnimation anim = moduleAnimations.computeIfAbsent(module, k -> new ModuleAnimation());
            
            // Calcular delta time (tempo desde última atualização)
            long deltaTime = currentTime - anim.lastUpdateTime;
            anim.lastUpdateTime = currentTime;
            
            // Limitar delta time para evitar saltos em lag spikes
            deltaTime = Math.min(deltaTime, 50); // Max 50ms por frame
            
            // Calcular progresso da animação baseado no tempo
            float progressDelta = (float) deltaTime / ANIMATION_DURATION;
            
            // Detectar mudança de estado (fade in/out)
            if (!isEnabled && !anim.fadingOut && anim.animationProgress > 0) {
                // Começou fade out - salvar posição inicial
                anim.fadingOut = true;
                anim.fadeOutStartY = anim.currentY;
            } else if (isEnabled && anim.fadingOut) {
                // Voltou a ativar - resetar fade out
                anim.fadingOut = false;
            }
            
            if (isEnabled) {
                // ===== FADE IN (ENTRADA) - Mais rápido =====
                anim.animationProgress = Math.min(1.0f, anim.animationProgress + progressDelta);
                
                // Aplicar easing suave mas responsivo
                float easedProgress = easeOutCubic(anim.animationProgress);
                
                // Calcular targets com easing
                anim.targetAlpha = easedProgress;
                anim.targetSlide = (1.0f - easedProgress) * MAX_X_OFFSET;
                
            } else {
                // ===== FADE OUT (SAÍDA) - Mais rápido =====
                anim.animationProgress = Math.max(0.0f, anim.animationProgress - progressDelta * 1.1f); // 10% mais rápido
                
                // Aplicar easing suave para fade out
                float easedProgress = easeOutCubic(anim.animationProgress);
                
                // Fade out com movimento para cima e direita
                anim.targetAlpha = easedProgress;
                anim.targetSlide = (1.0f - easedProgress) * MAX_X_OFFSET + 
                                   (1.0f - easedProgress) * FADE_OUT_EXTRA_SLIDE;
            }
            
            // ===== INTERPOLAÇÃO ULTRA SUAVE (independente) =====
            
            // Alpha - fade extremamente suave
            float alphaDelta = anim.targetAlpha - anim.currentAlpha;
            float alphaSpeed = ALPHA_LERP_SPEED;
            
            // Desaceleração progressiva (quanto mais perto, mais lento)
            float alphaDistance = Math.abs(alphaDelta);
            if (alphaDistance < 0.1f) {
                // Nos últimos 10%, desacelerar progressivamente
                alphaSpeed *= (alphaDistance / 0.1f); // 0% a 100% da velocidade
                alphaSpeed = Math.max(alphaSpeed, 0.02f); // Mínimo de 2% da velocidade
            }
            
            anim.currentAlpha += alphaDelta * alphaSpeed;
            
            // Snap suave quando MUITO próximo (elimina tremor)
            if (Math.abs(alphaDelta) < 0.001f) {
                anim.currentAlpha = anim.targetAlpha;
            }
            
            // Slide - movimento horizontal ultra fluido
            float slideDelta = anim.targetSlide - anim.currentSlide;
            float slideSpeed = SLIDE_LERP_SPEED;
            
            // Desaceleração progressiva para slide
            float slideDistance = Math.abs(slideDelta);
            if (slideDistance < SNAP_THRESHOLD) {
                // Nos últimos 0.5px, desacelerar progressivamente
                slideSpeed *= (slideDistance / SNAP_THRESHOLD);
                slideSpeed = Math.max(slideSpeed, 0.03f);
            }
            
            anim.currentSlide += slideDelta * slideSpeed;
            
            // Snap suave quando MUITO próximo
            if (Math.abs(slideDelta) < 0.05f) {
                anim.currentSlide = anim.targetSlide;
            }
            
            // ===== POSIÇÃO Y (vertical) =====
            Float targetYPos = targetPositions.getOrDefault(module, -50f);
            
            // Inicialização na primeira vez
            if (anim.initialY == 0f && anim.currentY == 0f) {
                anim.initialY = targetYPos - 10f;
                anim.currentY = anim.initialY;
            }
            
            if (anim.fadingOut) {
                // Fade out - mover para cima suavemente
                anim.targetY = anim.fadeOutStartY - FADE_OUT_Y_OFFSET;
            } else {
                // Fade in ou movimento normal
                anim.targetY = targetYPos;
            }
            
            // Interpolação Y ultra suave com desaceleração progressiva
            float yDelta = anim.targetY - anim.currentY;
            float ySpeed = Y_LERP_SPEED;
            
            // Desaceleração progressiva para Y
            float yDistance = Math.abs(yDelta);
            if (yDistance < SNAP_THRESHOLD) {
                // Nos últimos 0.5px, desacelerar progressivamente
                ySpeed *= (yDistance / SNAP_THRESHOLD);
                ySpeed = Math.max(ySpeed, 0.04f);
            }
            
            anim.currentY += yDelta * ySpeed;
            
            // Snap suave quando MUITO próximo
            if (Math.abs(yDelta) < 0.05f) {
                anim.currentY = anim.targetY;
            }
        }

        // Renderizar TODOS os módulos visíveis (apenas com alpha > 0)
        for (Module module : allModules) {
            ModuleAnimation anim = moduleAnimations.get(module);
            if (anim == null || anim.currentAlpha <= 0.005f) continue;

            String moduleName = module.getName().toLowerCase();
            int textWidth = font.getStringWidth(moduleName);

            // Usar valores interpolados independentes (ZERO travamento)
            float alpha = Math.max(0f, Math.min(1f, anim.currentAlpha)); // Clamp
            float xOffset = anim.currentSlide;
            float yPos = anim.currentY;

            // Calcular posição final
            int x = (int) (screenWidth - textWidth - MARGIN + xOffset);
            int y = (int) yPos;

            // Aplicar alpha ao cor
            int colorWithAlpha = applyAlpha(PURPLE_ACCENT.getRGB(), alpha);

            // Renderizar com ou sem glow
            if (glowEffect.getValue() && alpha > 0.3f) { // Glow apenas quando bem visível
                // Glow effect - renderizar múltiplas vezes com blur
                for (int i = 1; i <= 3; i++) {
                    float glowAlpha = alpha * 0.25f * (4 - i) / 3f;
                    int glowColor = applyAlpha(PURPLE_ACCENT.getRGB(), glowAlpha);
                    
                    // Glow em múltiplas direções para efeito mais suave
                    font.drawString(moduleName, x + i * 0.5f, y, glowColor);
                    font.drawString(moduleName, x - i * 0.5f, y, glowColor);
                    font.drawString(moduleName, x, y + i * 0.5f, glowColor);
                    font.drawString(moduleName, x, y - i * 0.5f, glowColor);
                }
            }
            
            // Renderizar texto principal com sombra
            font.drawStringWithShadow(moduleName, x, y, colorWithAlpha);
        }
    }
    
    // Função de easing CUBIC para animação suave e responsiva (3º grau)
    private float easeOutCubic(float t) {
        float f = t - 1.0f;
        return f * f * f + 1.0f;
    }
    
    // Função de easing EXPO para animação extremamente suave (exponencial)
    private float easeOutExpo(float t) {
        if (t >= 0.999f) return 1.0f;
        return 1.0f - (float) Math.pow(2, -10 * t);
    }
    
    // Função de easing QUINT para animação ULTRA suave (5º grau)
    private float easeOutQuint(float t) {
        float f = t - 1.0f;
        return f * f * f * f * f + 1.0f;
    }

    private int applyAlpha(int color, float alpha) {
        int a = (int) (((color >> 24) & 0xFF) * alpha);
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
