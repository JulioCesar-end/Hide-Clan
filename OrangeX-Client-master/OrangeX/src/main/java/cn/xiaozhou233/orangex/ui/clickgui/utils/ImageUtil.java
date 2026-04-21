package cn.xiaozhou233.orangex.ui.clickgui.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageUtil {
    private static final Map<String, ResourceLocation> imageCache = new HashMap<>();
    private static final Minecraft mc = Minecraft.getMinecraft();

    /**
     * Load an image from resources and cache it
     * @param path Path to image in resources (e.g., "textures/gui/logo.png")
     * @return ResourceLocation of the loaded image
     */
    public static ResourceLocation loadImage(String path) {
        if (imageCache.containsKey(path)) {
            return imageCache.get(path);
        }

        try {
            InputStream inputStream = ImageUtil.class.getClassLoader().getResourceAsStream(path);
            if (inputStream == null) {
                System.err.println("[ImageUtil] Failed to load image: " + path);
                return null;
            }

            BufferedImage image = ImageIO.read(inputStream);
            DynamicTexture texture = new DynamicTexture(image);
            ResourceLocation location = mc.getTextureManager().getDynamicTextureLocation("clickgui/" + path, texture);
            
            imageCache.put(path, location);
            inputStream.close();
            
            return location;
        } catch (IOException e) {
            System.err.println("[ImageUtil] Error loading image: " + path);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Draw an image at specified position with specified size
     * @param location ResourceLocation of the image
     * @param x X position
     * @param y Y position
     * @param width Width to draw
     * @param height Height to draw
     */
    public static void drawImage(ResourceLocation location, float x, float y, float width, float height) {
        if (location == null) return;

        GlStateManager.enableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);
        
        mc.getTextureManager().bindTexture(location);
        
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2f(0, 0);
        GL11.glVertex2f(x, y);
        GL11.glTexCoord2f(0, 1);
        GL11.glVertex2f(x, y + height);
        GL11.glTexCoord2f(1, 1);
        GL11.glVertex2f(x + width, y + height);
        GL11.glTexCoord2f(1, 0);
        GL11.glVertex2f(x + width, y);
        GL11.glEnd();
        
        GlStateManager.disableBlend();
    }

    /**
     * Draw an image with custom color tint
     * @param location ResourceLocation of the image
     * @param x X position
     * @param y Y position
     * @param width Width to draw
     * @param height Height to draw
     * @param color Color to tint (ARGB format)
     */
    public static void drawImageWithColor(ResourceLocation location, float x, float y, float width, float height, int color) {
        if (location == null) return;

        float alpha = (color >> 24 & 0xFF) / 255.0f;
        float red = (color >> 16 & 0xFF) / 255.0f;
        float green = (color >> 8 & 0xFF) / 255.0f;
        float blue = (color & 0xFF) / 255.0f;

        GlStateManager.enableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);
        
        mc.getTextureManager().bindTexture(location);
        
        GlStateManager.color(red, green, blue, alpha);
        
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2f(0, 0);
        GL11.glVertex2f(x, y);
        GL11.glTexCoord2f(0, 1);
        GL11.glVertex2f(x, y + height);
        GL11.glTexCoord2f(1, 1);
        GL11.glVertex2f(x + width, y + height);
        GL11.glTexCoord2f(1, 0);
        GL11.glVertex2f(x + width, y);
        GL11.glEnd();
        
        GlStateManager.disableBlend();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    /**
     * Clear the image cache
     */
    public static void clearCache() {
        imageCache.clear();
    }
}
