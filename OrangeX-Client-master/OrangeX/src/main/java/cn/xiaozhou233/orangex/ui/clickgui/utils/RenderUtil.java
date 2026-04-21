package cn.xiaozhou233.orangex.ui.clickgui.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

import java.awt.Color;

public class RenderUtil {

    public static void drawRect(float x, float y, float width, float height, Color color) {
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);

        // Enable anti-aliasing for smooth edges
        GL11.glEnable(GL11.GL_POLYGON_SMOOTH);
        GL11.glHint(GL11.GL_POLYGON_SMOOTH_HINT, GL11.GL_NICEST);
        
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();

        GlStateManager.color(color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f, color.getAlpha() / 255f);

        worldrenderer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x, y + height, 0.0D).endVertex();
        worldrenderer.pos(x + width, y + height, 0.0D).endVertex();
        worldrenderer.pos(x + width, y, 0.0D).endVertex();
        worldrenderer.pos(x, y, 0.0D).endVertex();
        tessellator.draw();

        GL11.glDisable(GL11.GL_POLYGON_SMOOTH);
        
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static void drawRoundedRect(float x, float y, float width, float height, float radius, Color color) {
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);
        
        // Enable anti-aliasing for smooth edges
        GL11.glEnable(GL11.GL_LINE_SMOOTH);
        GL11.glEnable(GL11.GL_POLYGON_SMOOTH);
        GL11.glHint(GL11.GL_LINE_SMOOTH_HINT, GL11.GL_NICEST);
        GL11.glHint(GL11.GL_POLYGON_SMOOTH_HINT, GL11.GL_NICEST);

        GlStateManager.color(color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f, color.getAlpha() / 255f);

        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();

        // Draw center rectangle
        worldrenderer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x + radius, y + height, 0.0D).endVertex();
        worldrenderer.pos(x + width - radius, y + height, 0.0D).endVertex();
        worldrenderer.pos(x + width - radius, y, 0.0D).endVertex();
        worldrenderer.pos(x + radius, y, 0.0D).endVertex();
        tessellator.draw();

        // Draw left and right rectangles
        worldrenderer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x, y + radius, 0.0D).endVertex();
        worldrenderer.pos(x + radius, y + radius, 0.0D).endVertex();
        worldrenderer.pos(x + radius, y + height - radius, 0.0D).endVertex();
        worldrenderer.pos(x, y + height - radius, 0.0D).endVertex();
        tessellator.draw();

        worldrenderer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x + width - radius, y + radius, 0.0D).endVertex();
        worldrenderer.pos(x + width, y + radius, 0.0D).endVertex();
        worldrenderer.pos(x + width, y + height - radius, 0.0D).endVertex();
        worldrenderer.pos(x + width - radius, y + height - radius, 0.0D).endVertex();
        tessellator.draw();

        // Draw corners with more segments for smoother curves
        drawRoundedCorner(x + radius, y + radius, radius, 180, 270, color);
        drawRoundedCorner(x + width - radius, y + radius, radius, 270, 360, color);
        drawRoundedCorner(x + width - radius, y + height - radius, radius, 0, 90, color);
        drawRoundedCorner(x + radius, y + height - radius, radius, 90, 180, color);

        GL11.glDisable(GL11.GL_LINE_SMOOTH);
        GL11.glDisable(GL11.GL_POLYGON_SMOOTH);
        
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    private static void drawRoundedCorner(float x, float y, float radius, float startAngle, float endAngle, Color color) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();

        GlStateManager.color(color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f, color.getAlpha() / 255f);

        worldrenderer.begin(GL11.GL_TRIANGLE_FAN, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x, y, 0.0D).endVertex();

        // Increased segments from 10 to 20 for smoother curves
        int segments = 20;
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(startAngle + (endAngle - startAngle) * i / (double) segments);
            worldrenderer.pos(x + Math.cos(angle) * radius, y + Math.sin(angle) * radius, 0.0D).endVertex();
        }

        tessellator.draw();
    }

    public static void drawRoundedRectOutline(float x, float y, float width, float height, float radius, float lineWidth, Color color) {
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);

        // Enable anti-aliasing for smooth lines
        GL11.glEnable(GL11.GL_LINE_SMOOTH);
        GL11.glHint(GL11.GL_LINE_SMOOTH_HINT, GL11.GL_NICEST);
        
        GL11.glLineWidth(lineWidth);
        GlStateManager.color(color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f, color.getAlpha() / 255f);

        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();

        worldrenderer.begin(GL11.GL_LINE_LOOP, DefaultVertexFormats.POSITION);

        // Top line
        worldrenderer.pos(x + radius, y, 0.0D).endVertex();
        worldrenderer.pos(x + width - radius, y, 0.0D).endVertex();

        // Top-right corner (increased segments)
        int segments = 20;
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(270 + 90.0 * i / (double) segments);
            worldrenderer.pos(x + width - radius + Math.cos(angle) * radius, y + radius + Math.sin(angle) * radius, 0.0D).endVertex();
        }

        // Right line
        worldrenderer.pos(x + width, y + radius, 0.0D).endVertex();
        worldrenderer.pos(x + width, y + height - radius, 0.0D).endVertex();

        // Bottom-right corner
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(0 + 90.0 * i / (double) segments);
            worldrenderer.pos(x + width - radius + Math.cos(angle) * radius, y + height - radius + Math.sin(angle) * radius, 0.0D).endVertex();
        }

        // Bottom line
        worldrenderer.pos(x + width - radius, y + height, 0.0D).endVertex();
        worldrenderer.pos(x + radius, y + height, 0.0D).endVertex();

        // Bottom-left corner
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(90 + 90.0 * i / (double) segments);
            worldrenderer.pos(x + radius + Math.cos(angle) * radius, y + height - radius + Math.sin(angle) * radius, 0.0D).endVertex();
        }

        // Left line
        worldrenderer.pos(x, y + height - radius, 0.0D).endVertex();
        worldrenderer.pos(x, y + radius, 0.0D).endVertex();

        // Top-left corner
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(180 + 90.0 * i / (double) segments);
            worldrenderer.pos(x + radius + Math.cos(angle) * radius, y + radius + Math.sin(angle) * radius, 0.0D).endVertex();
        }

        tessellator.draw();

        GL11.glDisable(GL11.GL_LINE_SMOOTH);
        
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static void setScissor(int x, int y, int width, int height) {
        Minecraft mc = Minecraft.getMinecraft();
        ScaledResolution sr = new ScaledResolution(mc);
        int scale = sr.getScaleFactor();
        
        GL11.glScissor(
            x * scale,
            mc.displayHeight - (y + height) * scale,
            width * scale,
            height * scale
        );
    }

    public static void drawShadow(float x, float y, float width, float height, float radius, int layers) {
        for (int i = layers; i > 0; i--) {
            float t = (float) i / layers;
            int alpha = (int)(90 * (1f - t) * (1f - t));
            if (alpha <= 0) continue;
            
            float expansion = i * 1.4f;
            Color shadowColor = new Color(0, 0, 0, alpha);
            drawRoundedRect(x - expansion, y - expansion, width + expansion * 2, height + expansion * 2, radius + expansion, shadowColor);
        }
    }

    public static void drawSideShadow(float x, float y, float width, float height, float radius, int layers) {
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);

        // Only draw shadows on left and right sides
        for (int i = layers; i > 0; i--) {
            float t = (float) i / layers;
            int alpha = (int)(60 * (1f - t) * (1f - t)); // Reduced alpha for subtler shadow
            if (alpha <= 0) continue;
            
            float expansion = i * 1.2f;
            Color shadowColor = new Color(0, 0, 0, alpha);
            
            // Left shadow
            drawRect(x - expansion, y + radius, expansion, height - radius * 2, shadowColor);
            
            // Right shadow
            drawRect(x + width, y + radius, expansion, height - radius * 2, shadowColor);
        }

        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }
}
