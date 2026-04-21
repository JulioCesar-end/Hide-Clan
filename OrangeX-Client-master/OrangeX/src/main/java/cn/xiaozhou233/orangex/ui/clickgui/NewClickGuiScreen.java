
package cn.xiaozhou233.orangex.ui.clickgui;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.font.FontRenderer;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.*;
import cn.xiaozhou233.orangex.ui.clickgui.utils.Animation;
import cn.xiaozhou233.orangex.ui.clickgui.utils.Easing;
import cn.xiaozhou233.orangex.ui.clickgui.utils.RenderUtil;
import cn.xiaozhou233.orangex.ui.clickgui.utils.ImageUtil;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.awt.Color;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class NewClickGuiScreen extends GuiScreen {

    // Dimensions
    private static final float GUI_SCALE = 0.58f;
    private static final int WIN_W = 820;
    private static final int WIN_H = 560;
    private static final int SIDE_W = 180;
    private static final int RADIUS = 5;
    private static final int TOPBAR_H = 46;
    private static final int CAT_H = 30;
    private static final int CAT_GAP = 2;
    private static final int MOD_H = 54;
    private static final int SET_H_BOOL = 34;
    private static final int SET_H_SLIDER = 46;
    private static final int SET_H_STR = 34;
    private static final int SET_H_LIST = 80; // Height for list management
    private static final int SCROLL_W = 4;
    private static final int PAD = 14;

    // Colors - Modern dark theme with purple accents (client theme)
    private static final Color C_WIN_BG = new Color(18, 18, 22, 255);      // Darker, more modern
    private static final Color C_SIDE_BG = new Color(22, 22, 28, 255);     // Slightly lighter sidebar
    private static final Color C_TOPBAR_BG = new Color(20, 20, 26, 255);   // Consistent with theme
    private static final Color C_BORDER = new Color(60, 60, 70, 180);      // Subtle gray border
    private static final Color C_DIVIDER = new Color(40, 40, 50, 200);     // Muted dividers

    private static final Color C_CAT_SEL_BG = new Color(45, 45, 55, 240);  // Selected category
    private static final Color C_CAT_SEL_TX = new Color(255, 255, 255, 255); // White text when selected
    private static final Color C_CAT_TEXT = new Color(160, 160, 170, 255); // Muted category text

    private static final Color C_MOD_HOVER = new Color(28, 28, 35, 255);   // Subtle hover
    private static final Color C_MOD_SEP = new Color(35, 35, 42, 255);     // Module separators
    private static final Color C_MOD_NAME = new Color(220, 220, 230, 255); // Module names
    private static final Color C_MOD_ON = new Color(255, 255, 255, 255);   // Active modules
    private static final Color C_MOD_OFF = new Color(160, 160, 170, 255);  // Inactive modules
    private static final Color C_MOD_ON_BAR = new Color(138, 43, 226, 255); // Purple accent bar (#8A2BE2)
    private static final Color C_MOD_CAT_TAG = new Color(140, 140, 160, 255); // Category tags

    private static final Color C_SEARCH_BG = new Color(25, 25, 32, 255);   // Search background
    private static final Color C_SEARCH_BDR = new Color(50, 50, 60, 255);  // Search border
    private static final Color C_SEARCH_ACT = new Color(138, 43, 226, 255); // Active search border (purple)
    private static final Color C_SEARCH_PH = new Color(120, 120, 140, 255); // Placeholder text
    private static final Color C_SEARCH_TEXT = new Color(240, 240, 250, 255); // Search text

    private static final Color C_SET_BG = new Color(22, 22, 28, 255);      // Settings background
    private static final Color C_SET_HOVER = new Color(30, 30, 38, 255);   // Settings hover
    private static final Color C_SET_TEXT = new Color(180, 180, 190, 255); // Settings labels
    private static final Color C_SET_VAL = new Color(240, 240, 250, 255);  // Settings values
    private static final Color C_SET_INDENT = new Color(138, 43, 226, 200); // Purple indent line
    private static final Color C_SET_SEP = new Color(35, 35, 42, 255);     // Settings separators
    private static final Color C_TOGGLE_ON = new Color(138, 43, 226, 255);  // Toggle on (purple)
    private static final Color C_TOGGLE_OFF = new Color(50, 50, 60, 255);  // Toggle off
    private static final Color C_TOGGLE_KNOB = new Color(255, 255, 255, 255); // Toggle knob
    private static final Color C_SLIDER_FILL = new Color(138, 43, 226, 255); // Slider fill (purple)
    private static final Color C_SLIDER_TRK = new Color(40, 40, 50, 255);  // Slider track
    private static final Color C_SCROLL_BAR = new Color(138, 43, 226, 200); // Scrollbar (purple)

    private static final Color C_LOGO_TEXT = new Color(255, 255, 255, 255); // White logo
    private static final Color C_LOGO_VER = new Color(160, 160, 170, 255);  // Version text
    private static final Color C_DIAG_STRIPE = new Color(138, 43, 226, 40);  // Subtle purple accent
    
    private static final Color C_KEYBIND_BG = new Color(35, 35, 45, 220);
    private static final Color C_KEYBIND_BG_HOVER = new Color(45, 45, 55, 240);
    private static final Color C_KEYBIND_BG_ACTIVE = new Color(138, 43, 226, 240);
    private static final Color C_KEYBIND_BORDER = new Color(60, 60, 70, 200);
    private static final Color C_KEYBIND_BORDER_ACTIVE = new Color(138, 43, 226, 255);
    private static final Color C_KEYBIND_TEXT = new Color(240, 240, 250, 255);

    // State
    private static int savedWinX = -1; // Static to persist position
    private static int savedWinY = -1; // Static to persist position
    private int winX, winY;
    private boolean dragging;
    private int dragOffX, dragOffY;

    private static ModuleCategory selectedCat = ModuleCategory.RENDER; // Static to persist
    private Module expandedMod = null;

    private String search = "";
    private boolean searchFocused = false;

    private boolean changingKeybind = false;
    private Module keybindModule = null;
    private int keybindHoverAlpha = 0;

    private float scrollOffset = 0f;
    private float scrollTarget = 0f;
    private int maxScroll = 0;

    private NumberValue activeSlider;
    private int sliderLocalX0, sliderLocalW;
    
    // StringValue editing
    private StringValue editingStringValue = null;
    private String stringValueBuffer = "";
    
    // ClanTag management system
    private List<String> savedClanTags = new ArrayList<>();
    private String activeClanTag = "";
    
    // ListValue management
    private ListValue managingListValue = null;
    private String listInputBuffer = "";
    private List<String> autoCompleteSuggestions = new ArrayList<>();
    private int selectedSuggestion = -1;
    
    // Hidden category visibility (Ctrl+P)
    private static boolean showHiddenCategory = false;

    private final Map<ModuleCategory, Animation> catHover = new HashMap<>();
    private final Map<Module, Animation> modExpand = new HashMap<>();
    private final Animation openAnim = new Animation(Easing.EASE_OUT_CUBIC, 200);
    
    // Helper method to get online players matching prefix
    private List<String> getOnlinePlayersMatching(String prefix) {
        List<String> matches = new ArrayList<>();
        if (mc.theWorld == null) return matches;
        
        String lowerPrefix = prefix.toLowerCase();
        for (Object obj : mc.theWorld.playerEntities) {
            if (obj instanceof net.minecraft.entity.player.EntityPlayer) {
                net.minecraft.entity.player.EntityPlayer player = (net.minecraft.entity.player.EntityPlayer) obj;
                String name = player.getName();
                if (name.toLowerCase().startsWith(lowerPrefix)) {
                    matches.add(name);
                }
            }
        }
        matches.sort(String.CASE_INSENSITIVE_ORDER);
        return matches;
    }

    @Override
    public void initGui() {
        // Use saved position if available, otherwise center
        if (savedWinX == -1 || savedWinY == -1) {
            winX = (int) ((width - WIN_W * GUI_SCALE) / 2);
            winY = (int) ((height - WIN_H * GUI_SCALE) / 2);
        } else {
            winX = savedWinX;
            winY = savedWinY;
        }

        for (ModuleCategory c : ModuleCategory.values()) {
            catHover.computeIfAbsent(c, k -> new Animation(Easing.EASE_OUT_QUAD, 130));
        }
        
        // Inicializar ClanTag ativo com o valor atual
        initializeClanTag();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        openAnim.run(1.0);
        float openSc = (float) openAnim.getValue();
        float sc = GUI_SCALE * openSc;

        // Smooth scrolling
        scrollOffset += (scrollTarget - scrollOffset) * 0.35f;

        // Modern dark background with subtle overlay
        drawRect(0, 0, width, height, new Color(0, 0, 0, (int) (200 * openSc)).getRGB());

        GL11.glPushMatrix();
        GL11.glTranslatef(winX, winY, 0);
        GL11.glScalef(sc, sc, 1f);

        // No shadow - clean modern look
        // Background
        RenderUtil.drawRoundedRect(0, 0, WIN_W, WIN_H, RADIUS, C_WIN_BG);

        // Diagonal stripe
        drawDiagonalStripe(0, 0, WIN_W, WIN_H, RADIUS);

        drawTopbarBg();
        drawSidebarBg();

        // Dividers
        RenderUtil.drawRect(0, TOPBAR_H, WIN_W, 1, C_DIVIDER);
        RenderUtil.drawRect(SIDE_W, TOPBAR_H, 1, WIN_H - TOPBAR_H, C_DIVIDER);

        // Border (improved alignment and sharpness)
        RenderUtil.drawRoundedRectOutline(0f, 0f, WIN_W, WIN_H, RADIUS, 1.0f, C_BORDER);

        drawTopbar(mx, my);
        drawSidebar(mx, my);
        drawContent(mx, my);

        GL11.glPopMatrix();
    }

    private void drawTopbarBg() {
        RenderUtil.drawRoundedRect(0, 0, WIN_W, TOPBAR_H, RADIUS, C_TOPBAR_BG);
        RenderUtil.drawRect(0, RADIUS, WIN_W, TOPBAR_H - RADIUS, C_TOPBAR_BG);
        // Subtle bottom accent line (purple)
        RenderUtil.drawRect(0, TOPBAR_H - 1, WIN_W, 1, new Color(138, 43, 226, 60));
    }

    private void drawSidebarBg() {
        RenderUtil.drawRoundedRect(0, TOPBAR_H, SIDE_W, WIN_H - TOPBAR_H, RADIUS, C_SIDE_BG);
        RenderUtil.drawRect(0, TOPBAR_H, SIDE_W, WIN_H - TOPBAR_H - RADIUS, C_SIDE_BG);
    }

    private void drawDiagonalStripe(int x, int y, int w, int h, int r) {
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, 1, 0);
        GlStateManager.disableTexture2D();

        float cr = C_DIAG_STRIPE.getRed() / 255f;
        float cg = C_DIAG_STRIPE.getGreen() / 255f;
        float cb = C_DIAG_STRIPE.getBlue() / 255f;
        float ca = C_DIAG_STRIPE.getAlpha() / 255f;

        // Subtle diagonal accent - more refined positioning
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glColor4f(cr, cg, cb, 0f);
        GL11.glVertex2f(w * 0.6f, 0);
        GL11.glColor4f(cr, cg, cb, ca);
        GL11.glVertex2f(w * 0.8f, 0);
        GL11.glColor4f(cr, cg, cb, ca);
        GL11.glVertex2f(w * 0.4f, h);
        GL11.glColor4f(cr, cg, cb, 0f);
        GL11.glVertex2f(w * 0.2f, h);
        GL11.glEnd();

        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    private void drawTopbar(int mx, int my) {
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratBold32;
        FontRenderer smallFont = OrangeX.getInstance().getFontManager().MontserratMedium18;
        
        String developers = "Developers";
        String client = " Client";
        String ver = "v1.0";
        float ty = (TOPBAR_H - font.getStringHeight(developers)) / 2f;
        
        // Draw "Developers" in purple (client theme color)
        font.drawString(developers, PAD, ty, new Color(138, 43, 226, 255).getRGB());
        
        // Draw "Client" in white
        font.drawString(client, PAD + font.getStringWidth(developers), ty, Color.WHITE.getRGB());
        
        // Draw version
        smallFont.drawString(ver, PAD + font.getStringWidth(developers + client) + 5,
                ty + font.getStringHeight(developers) - smallFont.getStringHeight(ver), C_LOGO_VER.getRGB());

        // Search bar
        int sw = 260, sh = TOPBAR_H - 12;
        int sx = (WIN_W - sw) / 2, sy = 6;
        int lx = toLocalX(mx), ly = toLocalY(my);
        boolean hov = lx >= sx && lx <= sx + sw && ly >= sy && ly <= sy + sh;
        Color bdr = (searchFocused || hov) ? C_SEARCH_ACT : C_SEARCH_BDR;

        RenderUtil.drawRoundedRect(sx, sy, sw, sh, 6, C_SEARCH_BG);
        RenderUtil.drawRoundedRectOutline(sx, sy, sw, sh, 6, 1f, bdr);

        String disp;
        int dc;
        if (search.isEmpty() && !searchFocused) {
            disp = "Search modules...";
            dc = C_SEARCH_PH.getRGB();
        } else {
            boolean cur = searchFocused && System.currentTimeMillis() % 900 < 450;
            disp = search + (cur ? "|" : "");
            dc = C_SEARCH_TEXT.getRGB();
        }

        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        RenderUtil.setScissor((int)(winX + (sx + 4) * GUI_SCALE), (int)(winY + (sy + 2) * GUI_SCALE), 
                             (int)((sw - 8) * GUI_SCALE), (int)((sh - 4) * GUI_SCALE)); // Better padding
        smallFont.drawString(disp, sx + 12, sy + (sh - smallFont.getStringHeight(disp)) / 2f, dc);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
    }

    private void drawSidebar(int mx, int my) {
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium20;
        int lx = toLocalX(mx), ly = toLocalY(my);
        int cy = TOPBAR_H + 8;

        for (ModuleCategory cat : ModuleCategory.values()) {
            // Skip HIDDEN category if not unlocked with Ctrl+P
            if (cat == ModuleCategory.HIDDEN && !showHiddenCategory) {
                continue;
            }
            
            boolean sel = search.isEmpty() && cat == selectedCat;
            boolean hov = lx >= PAD && lx <= SIDE_W - PAD && ly >= cy && ly <= cy + CAT_H;

            Animation anim = catHover.get(cat);
            anim.run(sel ? 1.0 : hov ? 0.5 : 0.0);
            double t = anim.getValue();

            if (t > 0.01) {
                Color bg = sel
                        ? blendColor(C_CAT_SEL_BG, new Color(0, 0, 0, 0), t)
                        : blendColor(new Color(30, 30, 34, 200), new Color(0, 0, 0, 0), t);
                RenderUtil.drawRoundedRect(PAD, cy, SIDE_W - PAD * 2, CAT_H, 6, bg);
            }

            if (sel && t > 0.01) {
                int barH = (int) (CAT_H * t);
                int barY = cy + (CAT_H - barH) / 2;
                // Modern accent bar - thinner and more refined
                RenderUtil.drawRect(PAD, barY, 3, barH, C_MOD_ON_BAR);
            }

            int tc = sel
                    ? C_CAT_SEL_TX.getRGB()
                    : blendColor(C_CAT_TEXT, C_MOD_NAME, (float) t).getRGB();
            
            String catName = capitalize(cat.name());
            // Add lock icon for HIDDEN category
            if (cat == ModuleCategory.HIDDEN) {
                catName = "🔒 " + catName;
            }
            
            font.drawString(catName, PAD + 12, cy + (CAT_H - font.getStringHeight(cat.name())) / 2f, tc);
            cy += CAT_H + CAT_GAP;
        }
    }

    private void drawContent(int mx, int my) {
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium24;
        FontRenderer smallFont = OrangeX.getInstance().getFontManager().MontserratMedium18;
        
        int lx = toLocalX(mx), ly = toLocalY(my);
        int cx = SIDE_W + 1;
        int cw = WIN_W - SIDE_W - 1 - SCROLL_W - 1; // Fixed: reduced gap for proper fill
        int listTop = TOPBAR_H;
        int listH = WIN_H - listTop;

        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        RenderUtil.setScissor((int)(winX + cx * GUI_SCALE), (int)(winY + listTop * GUI_SCALE),
                             (int)((cw + SCROLL_W + 1) * GUI_SCALE), (int)(listH * GUI_SCALE)); // Fixed: proper width for scissor

        List<Module> mods = getFiltered();
        int ry = listTop + 4 - (int) scrollOffset;
        int totalH = 0;

        for (int i = 0; i < mods.size(); i++) {
            Module m = mods.get(i);

            modExpand.computeIfAbsent(m, k -> new Animation(Easing.EASE_OUT_CUBIC, 180));
            Animation expAnim = modExpand.get(m);
            expAnim.run(m == expandedMod ? 1.0 : 0.0);
            double expT = expAnim.getValue();

            if (i > 0) RenderUtil.drawRect(cx + PAD, ry, cw - PAD * 2, 1, C_MOD_SEP);

            boolean hov = lx >= cx && lx <= cx + cw && ly >= ry && ly <= ry + MOD_H;
            
            // Background for enabled modules (purple tint)
            if (m.isEnabled()) {
                RenderUtil.drawRect(cx, ry, cw, MOD_H, new Color(60, 30, 90, 200));
            } else if (hov || m == expandedMod) {
                RenderUtil.drawRect(cx, ry, cw, MOD_H, m == expandedMod
                        ? new Color(20, 20, 24, 255) : C_MOD_HOVER);
            }

            // Side bar for enabled modules (full height for better visual)
            if (m.isEnabled())
                RenderUtil.drawRect(cx, ry, 3, MOD_H, C_MOD_ON_BAR);

            int nameCol = m.isEnabled() ? C_MOD_ON.getRGB() : C_MOD_NAME.getRGB();
            float nameY = ry + 10;
            font.drawString(m.getName(), cx + PAD + 4, nameY, nameCol);

            String tag = "(" + capitalize(m.getCategory().name()) + ")";
            float tagX = cx + PAD + 4 + font.getStringWidth(m.getName()) + 6;
            smallFont.drawString(tag, tagX,
                    nameY + (font.getStringHeight(m.getName()) - smallFont.getStringHeight(tag)) / 2f + 1,
                    C_MOD_CAT_TAG.getRGB());

            // Keybind button (dynamic width based on text)
            if (m.getKeyBind() != null) {
                FontRenderer keyFont = OrangeX.getInstance().getFontManager().MontserratMedium18;
                String keyName = changingKeybind && keybindModule == m ? "..." : 
                                (m.getKeyBind().getValue() == 0 ? "NONE" : Keyboard.getKeyName(m.getKeyBind().getValue()));
                
                // Dynamic width with minimum size
                int minWidth = 50;
                int textWidth = (int) keyFont.getStringWidth(keyName);
                int keyW = Math.max(minWidth, textWidth + 20); // 20px total padding (10px each side)
                int keyH = 20;
                int keyX = cx + cw - keyW - PAD - 25;
                int keyY = ry + (MOD_H - keyH) / 2;
                
                boolean keyHov = lx >= keyX && lx <= keyX + keyW && ly >= keyY && ly <= keyY + keyH;
                Color keyBg = changingKeybind && keybindModule == m
                        ? C_KEYBIND_BG_ACTIVE
                        : (keyHov ? C_KEYBIND_BG_HOVER : C_KEYBIND_BG);
                Color keyBorder = changingKeybind && keybindModule == m
                        ? C_KEYBIND_BORDER_ACTIVE
                        : C_KEYBIND_BORDER;
                
                // Draw background
                RenderUtil.drawRoundedRect(keyX, keyY, keyW, keyH, 4, keyBg);
                // Draw border
                RenderUtil.drawRoundedRectOutline(keyX, keyY, keyW, keyH, 4, 1.0f, keyBorder);
                
                // Center text horizontally
                float textX = keyX + (keyW - textWidth) / 2f;
                keyFont.drawString(keyName, textX, keyY + (keyH - keyFont.getStringHeight(keyName)) / 2f,
                        C_KEYBIND_TEXT.getRGB());
            }

            // Chevron (improved positioning)
            if (expT > 0.01 || m == expandedMod) {
                String chev = expT > 0.5 ? "▼" : "▶"; // Using proper Unicode arrows
                smallFont.drawString(chev, cx + cw - PAD - smallFont.getStringWidth(chev) - 5,
                        nameY + (font.getStringHeight(m.getName()) - smallFont.getStringHeight(chev)) / 2f,
                        new Color(C_MOD_CAT_TAG.getRed(), C_MOD_CAT_TAG.getGreen(),
                                C_MOD_CAT_TAG.getBlue(), (int) (255 * Math.max(expT, hov ? 0.8 : 0.4))).getRGB());
            }

            ry += MOD_H;
            totalH += MOD_H;

            // Settings
            if (expT > 0.01) {
                List<Value<?>> values = m.getValues().stream()
                        .filter(v -> !(v instanceof KeybindValue))
                        .collect(Collectors.toList());

                for (int j = 0; j < values.size(); j++) {
                    Value<?> v = values.get(j);
                    int sh = settingHeight(v);
                    int visH = (int) (sh * expT);

                    GL11.glDisable(GL11.GL_SCISSOR_TEST);
                    GL11.glEnable(GL11.GL_SCISSOR_TEST);
                    RenderUtil.setScissor((int)(winX + cx * GUI_SCALE), (int)(winY + ry * GUI_SCALE),
                                         (int)((cw + SCROLL_W + 1) * GUI_SCALE), (int)(visH * GUI_SCALE)); // Fixed: consistent width

                    boolean shov = lx >= cx && lx <= cx + cw && ly >= ry && ly <= ry + sh;
                    RenderUtil.drawRect(cx, ry, cw, sh, shov ? C_SET_HOVER : C_SET_BG);

                    RenderUtil.drawRect(cx + PAD, ry, 2, sh, C_SET_INDENT);

                    if (j > 0) RenderUtil.drawRect(cx + PAD + 8, ry, cw - PAD - 10, 1, C_SET_SEP);

                    drawSetting(v, cx + PAD + 10, ry, cw - PAD - 14, sh, lx, ly);

                    GL11.glDisable(GL11.GL_SCISSOR_TEST);
                    GL11.glEnable(GL11.GL_SCISSOR_TEST);
                    RenderUtil.setScissor((int)(winX + cx * GUI_SCALE), (int)(winY + listTop * GUI_SCALE),
                                         (int)((cw + SCROLL_W + 1) * GUI_SCALE), (int)(listH * GUI_SCALE)); // Fixed: consistent width

                    ry += sh;
                    totalH += sh;
                }
                
                // Renderizar tags salvas APÓS todos os valores, apenas para ClanHider
                if (m.getName().equalsIgnoreCase("ClanHider") && !savedClanTags.isEmpty()) {
                    // Adicionar um pequeno espaço separador
                    int separatorH = 8;
                    ry += separatorH;
                    totalH += separatorH;
                    
                    // Renderizar as tags salvas
                    int tagsHeight = drawSavedClanTagsCompact(cx + PAD + 10, ry, cw - PAD - 14, expT);
                    ry += tagsHeight;
                    totalH += tagsHeight;
                }
            }
        }

        maxScroll = Math.max(0, totalH - listH + 8);
        scrollTarget = Math.max(0, Math.min(scrollTarget, maxScroll));

        GL11.glDisable(GL11.GL_SCISSOR_TEST);

        if (totalH > listH && maxScroll > 0) {
            float barH = Math.max(24f, (float) listH / totalH * listH);
            float barY = listTop + (scrollOffset / maxScroll) * (listH - barH);
            int bx = WIN_W - SCROLL_W - 1; // Fixed: align scrollbar properly
            RenderUtil.drawRect(bx, listTop + 2, SCROLL_W, listH - 4, new Color(28, 28, 32, 160));
            RenderUtil.drawRoundedRect(bx, (int) barY, SCROLL_W, (int) barH, SCROLL_W / 2, C_SCROLL_BAR);
        }
    }

    private int settingHeight(Value<?> v) {
        if (v instanceof NumberValue) return SET_H_SLIDER;
        if (v instanceof BooleanValue) return SET_H_BOOL;
        if (v instanceof ModeValue) return SET_H_STR;
        if (v instanceof StringValue) {
            // StringValue sempre tem altura padrão - tags salvas não expandem o campo
            return SET_H_STR;
        }
        if (v instanceof ListValue) return SET_H_LIST;
        return SET_H_BOOL;
    }

    private void drawSetting(Value<?> v, int sx, int sy, int sw, int sh, int lx, int ly) {
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18;
        FontRenderer smallFont = OrangeX.getInstance().getFontManager().MontserratMedium16;

        if (v instanceof BooleanValue) {
            BooleanValue bv = (BooleanValue) v;
            boolean on = bv.getValue();
            font.drawString(v.getName(), sx, sy + (sh - font.getStringHeight(v.getName())) / 2f,
                    C_SET_TEXT.getRGB());
            
            // Modern pill-shaped toggle switch (fully rounded capsule)
            int toggleW = 44;
            int toggleH = 22;
            int px = sx + sw - toggleW;
            int py = sy + (sh - toggleH) / 2;
            
            // Fully rounded radius (perfect pill/capsule shape)
            float toggleRadius = toggleH / 2f; // This makes it a perfect capsule
            
            // Track background
            Color trackColor = on ? 
                new Color(138, 43, 226, 255) : // Purple when on
                new Color(45, 45, 55, 255);    // Dark gray when off
            
            // Draw fully rounded track (no shadows)
            RenderUtil.drawRoundedRect(px, py, toggleW, toggleH, toggleRadius, trackColor);
            
            // Knob positioning (perfectly circular)
            int knobSize = 18; // Slightly larger knob
            int knobPadding = 2;
            int knobX = on ? 
                px + toggleW - knobSize - knobPadding :  // Right side when on
                px + knobPadding;                         // Left side when off
            int knobY = py + (toggleH - knobSize) / 2; // Center vertically
            
            // Main knob (perfectly circular, white) - no shadow
            RenderUtil.drawRoundedRect(knobX, knobY, knobSize, knobSize, knobSize / 2f, 
                    new Color(255, 255, 255, 255));

        } else if (v instanceof NumberValue) {
            NumberValue nv = (NumberValue) v;
            double pct = (nv.getValue() - nv.getMin()) / (nv.getMax() - nv.getMin());
            String valStr = String.format("%.1f", nv.getValue());
            
            int topY = sy + 8;
            font.drawString(v.getName(), sx, topY, C_SET_TEXT.getRGB());
            font.drawString(valStr, sx + sw - font.getStringWidth(valStr), topY,
                    C_SET_VAL.getRGB());
            
            // Modern slider design
            int ty = sy + sh - 15, tw = sw;
            int trackH = 4;
            
            // Track background with rounded ends
            RenderUtil.drawRoundedRect(sx, ty, tw, trackH, trackH / 2f, C_SLIDER_TRK);
            
            // Filled portion with gradient effect
            if (pct > 0) {
                Color fillColor = new Color(138, 43, 226, 255); // Purple fill
                RenderUtil.drawRoundedRect(sx, ty, (int) (pct * tw), trackH, trackH / 2f, fillColor);
            }
            
            // Modern circular thumb/handle (bolinha) - no shadow
            int thumbSize = 12; // Smaller circular thumb
            int thumbX = sx + (int) (pct * tw) - thumbSize / 2;
            int thumbY = ty - (thumbSize - trackH) / 2;
            
            // Main circular thumb (perfectly round, white)
            RenderUtil.drawRoundedRect(thumbX, thumbY, thumbSize, thumbSize, thumbSize / 2f, 
                    new Color(255, 255, 255, 255));

        } else if (v instanceof StringValue) {
            StringValue sv = (StringValue) v;
            boolean isEditing = editingStringValue == sv;
            
            // Text input field - CORRIGIDO para mostrar o texto sendo digitado
            String displayText;
            if (isEditing) {
                displayText = stringValueBuffer != null ? stringValueBuffer : "";
            } else {
                displayText = sv.getValue() != null ? sv.getValue() : "";
                if (displayText.isEmpty()) {
                    displayText = "Clique para editar...";
                }
            }
            
            int fieldW = sw - (int) font.getStringWidth(v.getName()) - 20;
            int fieldH = sh - 8;
            int fieldX = sx + sw - fieldW;
            int fieldY = sy + (sh - fieldH) / 2;
            
            // Background - mais destacado quando editando
            Color bgColor = isEditing ? new Color(60, 45, 80, 255) : new Color(35, 35, 45, 255);
            RenderUtil.drawRoundedRect(fieldX, fieldY, fieldW, fieldH, 6, bgColor);
            
            // Border - muito mais visível quando editando
            Color borderColor = isEditing ? new Color(138, 43, 226, 255) : new Color(80, 40, 120, 255);
            float borderWidth = isEditing ? 3f : 1f;
            RenderUtil.drawRoundedRectOutline(fieldX, fieldY, fieldW, fieldH, 6, borderWidth, borderColor);
            
            // Glow effect quando editando - mais intenso
            if (isEditing) {
                RenderUtil.drawRoundedRectOutline(fieldX - 2, fieldY - 2, fieldW + 4, fieldH + 4, 8, 2f, 
                    new Color(138, 43, 226, 150));
                RenderUtil.drawRoundedRectOutline(fieldX - 1, fieldY - 1, fieldW + 2, fieldH + 2, 7, 1f, 
                    new Color(138, 43, 226, 100));
            }
            
            // Text with scissor - GARANTIR que o texto apareça
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
            RenderUtil.setScissor((int)((winX + fieldX + 4) * GUI_SCALE), (int)((winY + fieldY + 2) * GUI_SCALE),
                    (int)((fieldW - 8) * GUI_SCALE), (int)((fieldH - 4) * GUI_SCALE));
            
            // Cor do texto - branco quando editando para máxima visibilidade
            Color stringTextColor = isEditing ? new Color(255, 255, 255, 255) : new Color(180, 180, 180, 255);
            
            // FORÇAR renderização do texto - SIMPLIFICADO
            if (isEditing) {
                // Quando editando, sempre mostrar o buffer atual
                String textToShow = stringValueBuffer != null ? stringValueBuffer : "";
                if (textToShow.isEmpty()) {
                    textToShow = "Digite aqui";
                }
                // Adicionar cursor piscando
                if (System.currentTimeMillis() % 900 < 450) {
                    textToShow += "|";
                }
                
                // Renderizar sem scissor para garantir visibilidade
                GL11.glDisable(GL11.GL_SCISSOR_TEST);
                font.drawString(textToShow, fieldX + 6, fieldY + (fieldH - font.getStringHeight(textToShow)) / 2f, 
                        new Color(255, 255, 255, 255).getRGB());
                
            } else {
                // Quando não editando, mostrar valor atual ou placeholder
                String textToShow = sv.getValue() != null && !sv.getValue().isEmpty() ? sv.getValue() : "Clique para editar";
                
                GL11.glEnable(GL11.GL_SCISSOR_TEST);
                RenderUtil.setScissor((int)((winX + fieldX + 4) * GUI_SCALE), (int)((winY + fieldY + 2) * GUI_SCALE),
                        (int)((fieldW - 8) * GUI_SCALE), (int)((fieldH - 4) * GUI_SCALE));
                
                font.drawString(textToShow, fieldX + 6, fieldY + (fieldH - font.getStringHeight(textToShow)) / 2f, 
                        new Color(180, 180, 180, 255).getRGB());
                
                GL11.glDisable(GL11.GL_SCISSOR_TEST);
            }
            
            // Nome do campo com contador de clans
            String fieldName = v.getName();
            if (v.getName().equalsIgnoreCase("ClanTag") && !savedClanTags.isEmpty()) {
                fieldName = v.getName() + " (" + savedClanTags.size() + ")";
            }
            
            if (isEditing) {
                font.drawString(fieldName, sx, sy + (sh - font.getStringHeight(fieldName)) / 2f,
                        new Color(138, 43, 226, 255).getRGB());
            } else {
                font.drawString(fieldName, sx, sy + (sh - font.getStringHeight(fieldName)) / 2f,
                        C_SET_TEXT.getRGB());
            }
            
            // SISTEMA DE CLANTAGS SALVAS - apenas para ClanTag
            // Renderizar APÓS o campo de input, como elementos separados
            if (v.getName().equalsIgnoreCase("ClanTag")) {
                // Não expandir aqui - será renderizado separadamente após todos os valores
            }
        } else if (v instanceof cn.xiaozhou233.orangex.module.value.ListValue) {
            cn.xiaozhou233.orangex.module.value.ListValue lv = (cn.xiaozhou233.orangex.module.value.ListValue) v;
            boolean isManaging = managingListValue == lv;
            
            // Title - WHITE TEXT
            font.drawString(v.getName() + " (" + lv.getValue().size() + ")", sx, sy + 4, new Color(255, 255, 255, 255).getRGB());
            
            // Input field with auto-complete
            int inputW = sw - 120;
            int inputH = 20;
            int inputX = sx;
            int inputY = sy + 20;
            
            String displayText = isManaging ? listInputBuffer : "Type & TAB...";
            if (isManaging && System.currentTimeMillis() % 900 < 450) {
                displayText += "|";
            }
            
            // Input background
            Color inputBg = isManaging ? new Color(45, 35, 60, 255) : new Color(35, 35, 45, 255);
            RenderUtil.drawRoundedRect(inputX, inputY, inputW, inputH, 4, inputBg);
            
            // Input border
            Color inputBorder = isManaging ? new Color(138, 43, 226, 255) : new Color(80, 40, 120, 255);
            RenderUtil.drawRoundedRectOutline(inputX, inputY, inputW, inputH, 4, 1f, inputBorder);
            
            // Input text - WHITE AND VISIBLE
            Color textColor = new Color(255, 255, 255, 255);
            smallFont.drawString(displayText, inputX + 6,
                    inputY + (inputH - smallFont.getStringHeight(displayText)) / 2f,
                    textColor.getRGB());
            
            // Buttons
            int btnW = 35;
            int btnH = 18;
            int btnY = sy + 21;
            int btnGap = 4;
            
            // Add button
            int addX = sx + inputW + btnGap;
            boolean addHov = lx >= addX && lx <= addX + btnW && ly >= btnY && ly <= btnY + btnH;
            Color addBg = addHov ? new Color(60, 140, 60, 255) : new Color(40, 100, 40, 255);
            RenderUtil.drawRoundedRect(addX, btnY, btnW, btnH, 4, addBg);
            smallFont.drawString("+", addX + (btnW - smallFont.getStringWidth("+")) / 2f,
                    btnY + (btnH - smallFont.getStringHeight("+")) / 2f, new Color(255, 255, 255, 255).getRGB());
            
            // Clear button
            int clearX = addX + btnW + btnGap;
            boolean clearHov = lx >= clearX && lx <= clearX + btnW && ly >= btnY && ly <= btnY + btnH;
            Color clearBg = clearHov ? new Color(140, 40, 40, 255) : new Color(100, 30, 30, 255);
            RenderUtil.drawRoundedRect(clearX, btnY, btnW, btnH, 4, clearBg);
            smallFont.drawString("X", clearX + (btnW - smallFont.getStringWidth("X")) / 2f,
                    btnY + (btnH - smallFont.getStringHeight("X")) / 2f, new Color(255, 255, 255, 255).getRGB());
            
            // List display (scrollable with individual remove buttons)
            int listY = sy + 45;
            int listH = Math.min(120, Math.max(30, lv.getValue().size() * 25 + 10));
            
            // List background
            RenderUtil.drawRoundedRect(sx, listY, sw, listH, 4, new Color(25, 25, 30, 255));
            
            // Individual items with remove buttons
            if (!lv.getValue().isEmpty()) {
                int itemY = listY + 5;
                int itemH = 20;
                int removeW = 15;
                
                for (int i = 0; i < lv.getValue().size(); i++) {
                    String item = lv.getValue().get(i);
                    
                    // Item background
                    boolean itemHover = lx >= sx + 5 && lx <= sx + sw - removeW - 10 && 
                                       ly >= itemY && ly <= itemY + itemH;
                    Color itemBg = itemHover ? new Color(40, 40, 50, 255) : new Color(30, 30, 35, 255);
                    RenderUtil.drawRoundedRect(sx + 5, itemY, sw - removeW - 10, itemH, 3, itemBg);
                    
                    // Item text
                    Color itemColor = new Color(255, 255, 255, 255);
                    smallFont.drawString(item, sx + 10,
                            itemY + (itemH - smallFont.getStringHeight(item)) / 2f,
                            itemColor.getRGB());
                    
                    // Remove button
                    int removeX = sx + sw - removeW - 5;
                    boolean removeHover = lx >= removeX && lx <= removeX + removeW && 
                                         ly >= itemY && ly <= itemY + itemH;
                    Color removeBg = removeHover ? new Color(180, 50, 50, 255) : new Color(120, 40, 40, 255);
                    RenderUtil.drawRoundedRect(removeX, itemY, removeW, itemH, 3, removeBg);
                    
                    // X text
                    String xText = "×";
                    smallFont.drawString(xText, 
                            removeX + (removeW - smallFont.getStringWidth(xText)) / 2f,
                            itemY + (itemH - smallFont.getStringHeight(xText)) / 2f,
                            new Color(255, 255, 255, 255).getRGB());
                    
                    itemY += itemH + 2;
                }
            } else {
                // Empty message
                String emptyText = "Empty";
                Color emptyColor = new Color(128, 128, 128, 255);
                smallFont.drawString(emptyText, sx + 6,
                        listY + (listH - smallFont.getStringHeight(emptyText)) / 2f,
                        emptyColor.getRGB());
            }

        } else if (v instanceof ModeValue) {
            ModeValue mv = (ModeValue) v;
            font.drawString(v.getName(), sx, sy + (sh - font.getStringHeight(v.getName())) / 2f,
                    C_SET_TEXT.getRGB());
            String val = mv.getValue();
            
            // Modern dropdown style
            String displayText = val;
            int pillW = (int) smallFont.getStringWidth(displayText) + 24;
            int pillH = sh - 8;
            int pillX = sx + sw - pillW;
            int pillY = sy + (sh - pillH) / 2;
            
            // Background with subtle gradient
            Color bgColor = new Color(35, 35, 45, 255);
            RenderUtil.drawRoundedRect(pillX, pillY, pillW, pillH, 6, bgColor);
            
            // Border with accent color
            Color borderColor = new Color(80, 40, 120, 255);
            RenderUtil.drawRoundedRectOutline(pillX, pillY, pillW, pillH, 6, 1f, borderColor);
            
            // Text
            smallFont.drawString(displayText, pillX + 8, 
                    pillY + (pillH - smallFont.getStringHeight(displayText)) / 2f,
                    C_SET_VAL.getRGB());
            
            // Modern dropdown arrow
            String arrow = "▼";
            smallFont.drawString(arrow, pillX + pillW - smallFont.getStringWidth(arrow) - 6,
                    pillY + (pillH - smallFont.getStringHeight(arrow)) / 2f,
                    new Color(120, 80, 160, 255).getRGB());
        }
    }

    @Override
    protected void mouseClicked(int mx, int my, int btn) throws IOException {
        int lx = toLocalX(mx), ly = toLocalY(my);

        if (lx < 0 || lx > WIN_W || ly < 0 || ly > WIN_H) {
            if (btn == 0) mc.displayGuiScreen(null);
            return;
        }

        // Search
        int sw = 260, sh = TOPBAR_H - 12, sx = (WIN_W - sw) / 2, sy = 6;
        if (lx >= sx && lx <= sx + sw && ly >= sy && ly <= sy + sh) {
            searchFocused = true;
            return;
        }
        searchFocused = false;

        // Drag topbar
        if (btn == 0 && ly <= TOPBAR_H) {
            dragging = true;
            dragOffX = mx - winX;
            dragOffY = my - winY;
            return;
        }

        // Categories
        if (lx >= PAD && lx <= SIDE_W - PAD) {
            int cy = TOPBAR_H + 8;
            for (ModuleCategory cat : ModuleCategory.values()) {
                if (ly >= cy && ly <= cy + CAT_H) {
                    selectedCat = cat;
                    expandedMod = null;
                    scrollTarget = 0;
                    search = "";
                    searchFocused = false;
                    return;
                }
                cy += CAT_H + CAT_GAP;
            }
        }

        // Modules + Settings
        int cx = SIDE_W + 1, cw = WIN_W - SIDE_W - 1 - SCROLL_W - 1; // Fixed: consistent with drawContent
        if (lx >= cx && lx <= cx + cw && ly >= TOPBAR_H) {
            int ry = TOPBAR_H + 4 - (int) scrollOffset;
            for (Module m : getFiltered()) {
                // Keybind button (dynamic width)
                if (m.getKeyBind() != null) {
                    FontRenderer keyFont = OrangeX.getInstance().getFontManager().MontserratMedium18;
                    String keyName = changingKeybind && keybindModule == m ? "..." : 
                                    (m.getKeyBind().getValue() == 0 ? "NONE" : Keyboard.getKeyName(m.getKeyBind().getValue()));
                    
                    int minWidth = 50;
                    int textWidth = (int) keyFont.getStringWidth(keyName);
                    int keyW = Math.max(minWidth, textWidth + 20);
                    int keyH = 20;
                    int keyX = cx + cw - keyW - PAD - 25;
                    int keyY = ry + (MOD_H - keyH) / 2;
                    
                    if (lx >= keyX && lx <= keyX + keyW && ly >= keyY && ly <= keyY + keyH) {
                        changingKeybind = !changingKeybind;
                        keybindModule = changingKeybind ? m : null;
                        return;
                    }
                }
                
                if (ly >= ry && ly <= ry + MOD_H) {
                    if (btn == 0) m.toggle();
                    else if (btn == 1) expandedMod = (expandedMod == m) ? null : m;
                    return;
                }
                ry += MOD_H;

                if (m == expandedMod) {
                    for (Value<?> v : m.getValues()) {
                        if (v instanceof KeybindValue) continue;
                        int sh2 = settingHeight(v);
                        if (ly >= ry && ly <= ry + sh2) {
                            handleSettingClick(v, lx, ly - ry, cx + PAD + 10, cw - PAD - 14);
                            return;
                        }
                        ry += sh2;
                    }
                    
                    // Tratar cliques nas tags salvas do ClanHider
                    if (m.getName().equalsIgnoreCase("ClanHider") && !savedClanTags.isEmpty()) {
                        int separatorH = 8;
                        ry += separatorH;
                        
                        // Verificar se clicou na área das tags salvas
                        int tagsHeight = calculateTagsHeight();
                        if (ly >= ry && ly <= ry + tagsHeight) {
                            if (handleClanTagsClick(lx, ly - ry, cx + PAD + 10, cw - PAD - 14)) {
                                return;
                            }
                        }
                        ry += tagsHeight;
                    }
                }
            }
        }
    }

    @Override
    protected void mouseClickMove(int mx, int my, int btn, long dt) {
        if (dragging) {
            // Smooth dragging
            winX = mx - dragOffX;
            winY = my - dragOffY;
            
            // Update saved position in real-time
            savedWinX = winX;
            savedWinY = winY;
        }
        if (activeSlider != null) {
            int lx = toLocalX(mx);
            double pct = Math.max(0, Math.min(1,
                    (double) (lx - sliderLocalX0) / sliderLocalW));
            activeSlider.setValue(activeSlider.getMin()
                    + pct * (activeSlider.getMax() - activeSlider.getMin()));
        }
    }

    @Override
    protected void mouseReleased(int mx, int my, int btn) {
        dragging = false;
        activeSlider = null;
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0)
            scrollTarget = Math.max(0, Math.min(maxScroll,
                    scrollTarget - (wheel > 0 ? 24 : -24)));
    }

    @Override
    protected void keyTyped(char c, int key) throws IOException {
        // Ctrl+P to toggle hidden category
        if (key == Keyboard.KEY_P && (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL) || Keyboard.isKeyDown(Keyboard.KEY_RCONTROL))) {
            showHiddenCategory = !showHiddenCategory;
            return;
        }
        
        // StringValue editing - PRIORIDADE ALTA
        if (editingStringValue != null) {
            // GARANTIR que o buffer nunca seja nulo
            if (stringValueBuffer == null) {
                stringValueBuffer = "";
            }
            
            if (key == Keyboard.KEY_ESCAPE) {
                // Cancel editing
                editingStringValue = null;
                stringValueBuffer = "";
                return;
            } else if (key == Keyboard.KEY_RETURN) {
                // Finish editing
                editingStringValue.setValue(stringValueBuffer);
                
                // Se for ClanTag e não estiver vazio, salvar na lista
                if (editingStringValue.getName().equalsIgnoreCase("ClanTag") && !stringValueBuffer.trim().isEmpty()) {
                    saveClanTag(stringValueBuffer.trim());
                }
                
                editingStringValue = null;
                stringValueBuffer = "";
                return;
            } else if (key == Keyboard.KEY_BACK) {
                // Backspace
                if (stringValueBuffer.length() > 0) {
                    stringValueBuffer = stringValueBuffer.substring(0, stringValueBuffer.length() - 1);
                }
                return;
            } else if (c >= 32 && c != 127) {
                // Add character
                stringValueBuffer += c;
                return;
            }
            return;
        }
        
        // ListValue management with TAB auto-complete
        if (managingListValue != null) {
            if (key == Keyboard.KEY_ESCAPE) {
                // Cancel managing
                managingListValue = null;
                listInputBuffer = "";
                autoCompleteSuggestions.clear();
                selectedSuggestion = -1;
                return;
            } else if (key == Keyboard.KEY_RETURN) {
                // Add item
                if (!listInputBuffer.trim().isEmpty()) {
                    managingListValue.add(listInputBuffer.trim());
                    listInputBuffer = "";
                    autoCompleteSuggestions.clear();
                    selectedSuggestion = -1;
                }
                return;
            } else if (key == Keyboard.KEY_TAB) {
                // TAB auto-complete
                if (managingListValue.getItemType().equals("Player")) {
                    // Get suggestions if not already loaded or input changed
                    if (autoCompleteSuggestions.isEmpty() || selectedSuggestion == -1) {
                        autoCompleteSuggestions = getOnlinePlayersMatching(listInputBuffer);
                        selectedSuggestion = 0;
                    } else {
                        // Cycle to next suggestion
                        selectedSuggestion = (selectedSuggestion + 1) % autoCompleteSuggestions.size();
                    }
                    
                    // Apply suggestion
                    if (!autoCompleteSuggestions.isEmpty() && selectedSuggestion < autoCompleteSuggestions.size()) {
                        listInputBuffer = autoCompleteSuggestions.get(selectedSuggestion);
                    }
                }
                return;
            } else if (key == Keyboard.KEY_BACK) {
                // Backspace
                if (!listInputBuffer.isEmpty()) {
                    listInputBuffer = listInputBuffer.substring(0, listInputBuffer.length() - 1);
                    // Reset auto-complete when input changes
                    autoCompleteSuggestions.clear();
                    selectedSuggestion = -1;
                }
                return;
            } else if (c >= 32 && c != 127) {
                // Add character
                listInputBuffer += c;
                // Reset auto-complete when input changes
                autoCompleteSuggestions.clear();
                selectedSuggestion = -1;
                return;
            }
            return;
        }
        
        if (changingKeybind && keybindModule != null) {
            if (key == Keyboard.KEY_ESCAPE || key == Keyboard.KEY_BACK || key == Keyboard.KEY_DELETE) {
                // Unbind key
                keybindModule.getKeyBind().setKey(0);
                changingKeybind = false;
                keybindModule = null;
                return;
            }
            if (key != Keyboard.KEY_RETURN && key != Keyboard.KEY_TAB && key > 0) {
                keybindModule.getKeyBind().setKey(key);
            }
            changingKeybind = false;
            keybindModule = null;
            return;
        }

        if (key == Keyboard.KEY_ESCAPE) {
            if (searchFocused) {
                searchFocused = false;
                return;
            }
            if (expandedMod != null) {
                expandedMod = null;
                return;
            }
            mc.displayGuiScreen(null);
            return;
        }
        
        if (searchFocused) {
            if (key == Keyboard.KEY_BACK) {
                if (!search.isEmpty()) search = search.substring(0, search.length() - 1);
            } else if (c >= 32 && c != 127) {
                search += c;
            }
            expandedMod = null;
            scrollTarget = 0;
        }
    }

    @Override
    public void onGuiClosed() {
        // Save position when closing
        savedWinX = winX;
        savedWinY = winY;
        super.onGuiClosed();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private void handleSettingClick(Value<?> v, int lx, int ly, int sx, int sw) {
        if (v instanceof BooleanValue) {
            ((BooleanValue) v).setValue(!((BooleanValue) v).getValue());
        } else if (v instanceof NumberValue) {
            NumberValue nv = (NumberValue) v;
            activeSlider = nv;
            sliderLocalX0 = sx;
            sliderLocalW = sw;
            double pct = Math.max(0, Math.min(1, (double) (lx - sx) / sw));
            nv.setValue(nv.getMin() + pct * (nv.getMax() - nv.getMin()));
        } else if (v instanceof StringValue) {
            StringValue sv = (StringValue) v;
            
            // Verificar se é ClanTag e se clicou nas tags salvas
            if (sv.getName().equalsIgnoreCase("ClanTag") && ly > SET_H_STR) {
                if (handleClanTagClick(lx, ly - SET_H_STR, sx, sw, sv)) {
                    return; // Clique foi tratado pelas tags salvas
                }
            }
            
            if (editingStringValue == sv) {
                // Finish editing
                sv.setValue(stringValueBuffer);
                
                // Se for ClanTag e não estiver vazio, salvar na lista
                if (sv.getName().equalsIgnoreCase("ClanTag") && !stringValueBuffer.trim().isEmpty()) {
                    saveClanTag(stringValueBuffer.trim());
                }
                
                editingStringValue = null;
                stringValueBuffer = "";
            } else {
                // Start editing - LIMPAR buffer para começar do zero
                editingStringValue = sv;
                stringValueBuffer = ""; // Sempre começar vazio
            }
        } else if (v instanceof cn.xiaozhou233.orangex.module.value.ListValue) {
            cn.xiaozhou233.orangex.module.value.ListValue lv = (cn.xiaozhou233.orangex.module.value.ListValue) v;
            
            // Check button clicks (relative to setting position)
            int inputW = sw - 120;
            int btnW = 35;
            int btnH = 18;
            int btnGap = 4;
            int btnY = 21; // Relative Y
            
            // Add button
            int addX = sx + inputW + btnGap;
            if (lx >= addX && lx <= addX + btnW) {
                // Add current input
                if (!listInputBuffer.trim().isEmpty()) {
                    lv.add(listInputBuffer.trim());
                    listInputBuffer = "";
                    autoCompleteSuggestions.clear();
                    selectedSuggestion = -1;
                }
                return;
            }
            
            // Clear button
            int clearX = addX + btnW + btnGap;
            if (lx >= clearX && lx <= clearX + btnW) {
                lv.clear();
                return;
            }
            
            // Individual remove buttons
            if (!lv.getValue().isEmpty()) {
                int listY = 45; // Relative Y
                int itemY = listY + 5;
                int itemH = 20;
                int removeW = 15;
                
                for (int i = 0; i < lv.getValue().size(); i++) {
                    String item = lv.getValue().get(i);
                    int removeX = sx + sw - removeW - 5;
                    
                    // Check if clicked on remove button
                    if (lx >= removeX && lx <= removeX + removeW && 
                        ly >= itemY && ly <= itemY + itemH) {
                        lv.remove(item);
                        return;
                    }
                    
                    itemY += itemH + 2;
                }
            }
            
            // Input field click - start managing
            int inputX = sx;
            int inputY = 20; // Relative Y
            int inputH = 20;
            if (lx >= inputX && lx <= inputX + inputW) {
                if (managingListValue == lv) {
                    // Already managing, do nothing
                } else {
                    // Start managing
                    managingListValue = lv;
                    listInputBuffer = "";
                    autoCompleteSuggestions.clear();
                    selectedSuggestion = -1;
                }
                return;
            }
        } else if (v instanceof ModeValue) {
            ModeValue mv = (ModeValue) v;
            mv.next();
        }
    }

    private int toLocalX(int screenX) {
        return (int) ((screenX - winX) / GUI_SCALE);
    }

    private int toLocalY(int screenY) {
        return (int) ((screenY - winY) / GUI_SCALE);
    }

    private List<Module> getFiltered() {
        List<Module> all = OrangeX.getInstance().getModuleManager().getAllModules();
        List<Module> out = new ArrayList<>();
        if (search.isEmpty()) {
            for (Module m : all) {
                if (m.getCategory() == selectedCat) {
                    out.add(m);
                }
            }
        } else {
            String q = search.toLowerCase();
            for (Module m : all) {
                // SKIP módulos da categoria HIDDEN se não estiver desbloqueada
                if (m.getCategory() == ModuleCategory.HIDDEN && !showHiddenCategory) {
                    continue; // Pular este módulo
                }
                
                if (m.getName().toLowerCase().contains(q)
                        || m.getCategory().name().toLowerCase().contains(q)) {
                    out.add(m);
                }
            }
        }
        return out;
    }

    private void saveClanTag(String tag) {
        if (!savedClanTags.contains(tag)) {
            savedClanTags.add(tag);
        }
        activeClanTag = tag;
    }

    private boolean handleClanTagClick(int lx, int ly, int sx, int sw, StringValue sv) {
        if (savedClanTags.isEmpty()) return false;
        
        int tagY = 10; // Começar logo após o campo
        
        for (int i = 0; i < savedClanTags.size(); i++) {
            String tag = savedClanTags.get(i);
            int tagH = 24;
            int tagW = sw - 30;
            
            if (ly >= tagY && ly <= tagY + tagH) {
                // Verificar se clicou no botão X (no final da barra)
                int removeW = 18;
                int removeX = sx + tagW - removeW - 3;
                
                if (lx >= removeX && lx <= removeX + removeW) {
                    // Remover tag
                    savedClanTags.remove(i);
                    if (tag.equals(activeClanTag)) {
                        activeClanTag = "";
                        sv.setValue("");
                    }
                    
                    if (net.minecraft.client.Minecraft.getMinecraft().thePlayer != null) {
                        net.minecraft.client.Minecraft.getMinecraft().thePlayer.addChatMessage(
                            new net.minecraft.util.ChatComponentText("§f[§bClanTag§f] Tag §c'" + tag + "'§f removida!")
                        );
                    }
                    return true;
                } else if (lx >= sx && lx <= sx + tagW - 25) {
                    // Ativar tag (clique na área da tag, não no botão X)
                    activeClanTag = tag;
                    sv.setValue(tag);
                    
                    if (net.minecraft.client.Minecraft.getMinecraft().thePlayer != null) {
                        net.minecraft.client.Minecraft.getMinecraft().thePlayer.addChatMessage(
                            new net.minecraft.util.ChatComponentText("§f[§bClanTag§f] Tag §a'" + tag + "'§f ativada!")
                        );
                    }
                    return true;
                }
            }
            
            tagY += tagH + 5; // Espaçamento entre tags
        }
        
        return false;
    }

    private int calculateTagsHeight() {
        if (savedClanTags.isEmpty()) return 0;
        
        int titleH = 24; // Altura do título "Tags Salvas"
        int tagsH = savedClanTags.size() * 24; // 22px altura + 2px espaçamento por tag
        return titleH + 2 + tagsH;
    }

    private boolean handleClanTagsClick(int lx, int ly, int sx, int sw) {
        if (savedClanTags.isEmpty()) return false;
        
        int currentY = 0;
        
        // Título da seção
        int titleH = 24;
        currentY += titleH + 2;
        
        // Verificar cliques nas tags
        for (int i = 0; i < savedClanTags.size(); i++) {
            String tag = savedClanTags.get(i);
            int tagH = 22;
            
            if (ly >= currentY && ly <= currentY + tagH) {
                // Verificar se clicou no botão X
                int removeW = 16;
                int removeX = sx + sw - removeW - 12;
                
                if (lx >= removeX && lx <= removeX + removeW) {
                    // Remover tag
                    savedClanTags.remove(i);
                    if (tag.equals(activeClanTag)) {
                        activeClanTag = "";
                        updateClanTagValue("");
                    }
                    return true;
                } else if (lx >= sx + 8 && lx <= removeX - 5) {
                    // Ativar tag
                    activeClanTag = tag;
                    updateClanTagValue(tag);
                    return true;
                }
            }
            
            currentY += tagH + 2;
        }
        
        return false;
    }

    private void updateClanTagValue(String value) {
        try {
            cn.xiaozhou233.orangex.module.impl.render.ClanHider clanHider = 
                (cn.xiaozhou233.orangex.module.impl.render.ClanHider) cn.xiaozhou233.orangex.OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            
            if (clanHider != null) {
                cn.xiaozhou233.orangex.module.value.StringValue clanTag = 
                    (cn.xiaozhou233.orangex.module.value.StringValue) clanHider.getValues().stream()
                        .filter(v -> v.getName().equalsIgnoreCase("ClanTag"))
                        .findFirst()
                        .orElse(null);
                
                if (clanTag != null) {
                    clanTag.setValue(value);
                }
            }
        } catch (Exception e) {
            System.out.println("[ClanTag] Erro ao atualizar valor: " + e.getMessage());
        }
    }

    private void initializeClanTag() {
        // NÃO limpar tags antigas - manter as tags salvas entre aberturas
        // savedClanTags.clear(); // REMOVIDO para persistir tags
        
        // Buscar o módulo ClanHider e sincronizar o valor atual
        try {
            cn.xiaozhou233.orangex.module.impl.render.ClanHider clanHider = 
                (cn.xiaozhou233.orangex.module.impl.render.ClanHider) cn.xiaozhou233.orangex.OrangeX.getInstance().getModuleManager().getModule("ClanHider");
            
            if (clanHider != null) {
                cn.xiaozhou233.orangex.module.value.StringValue clanTag = 
                    (cn.xiaozhou233.orangex.module.value.StringValue) clanHider.getValues().stream()
                        .filter(v -> v.getName().equalsIgnoreCase("ClanTag"))
                        .findFirst()
                        .orElse(null);
                
                if (clanTag != null && clanTag.getValue() != null && !clanTag.getValue().isEmpty()) {
                    String currentTag = clanTag.getValue();
                    activeClanTag = currentTag;
                    if (!savedClanTags.contains(currentTag)) {
                        savedClanTags.add(currentTag);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("[ClanTag] Erro ao inicializar: " + e.getMessage());
        }
    }

    private void drawSavedClanTags(int sx, int sy, int sw) {
        if (savedClanTags.isEmpty()) {
            return;
        }
        
        FontRenderer smallFont = OrangeX.getInstance().getFontManager().MontserratMedium16;
        
        int tagY = sy;
        
        for (int i = 0; i < savedClanTags.size(); i++) {
            String tag = savedClanTags.get(i);
            boolean isActive = tag.equals(activeClanTag);
            
            int tagH = 22;
            int tagW = sw - 25;
            
            Color bgColor = isActive ? new Color(70, 45, 100, 180) : new Color(45, 45, 55, 180);
            RenderUtil.drawRoundedRect(sx, tagY, tagW, tagH, 4, bgColor);
            
            if (isActive) {
                Color borderColor = new Color(138, 43, 226, 200);
                RenderUtil.drawRoundedRectOutline(sx, tagY, tagW, tagH, 4, 1.5f, borderColor);
            }
            
            smallFont.drawString(tag, sx + 8, tagY + (tagH - smallFont.getStringHeight(tag)) / 2f, 
                    new Color(255, 255, 255, 255).getRGB());
            
            int removeW = 16;
            int removeH = tagH - 4;
            int removeX = sx + tagW - removeW - 2;
            int removeY = tagY + 2;
            
            // Background vermelho do botão X
            RenderUtil.drawRoundedRect(removeX, removeY, removeW, removeH, 2, new Color(160, 40, 40, 200));
            
            // Texto X branco
            String xText = "×"; // Usar símbolo × ao invés de X para ficar mais elegante
            int textX = removeX + (removeW - smallFont.getStringWidth(xText)) / 2;
            int textY = removeY + (removeH - smallFont.getStringHeight(xText)) / 2;
            smallFont.drawString(xText, textX, textY, new Color(255, 255, 255, 255).getRGB());
            
            tagY += tagH + 3; // Espaçamento menor entre tags
        }
    }

    private int drawSavedClanTagsCompact(int sx, int sy, int sw, double expT) {
        if (savedClanTags.isEmpty()) {
            return 0;
        }
        
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18;
        FontRenderer smallFont = OrangeX.getInstance().getFontManager().MontserratMedium16;
        
        int currentY = sy;
        int totalHeight = 0;
        
        // TÍTULO DA SEÇÃO - "Tags Salvas" ou "Lista"
        String sectionTitle = "Tags Salvas (" + savedClanTags.size() + ")";
        int titleH = 24;
        int visibleTitleH = (int) (titleH * expT);
        
        if (visibleTitleH > titleH * 0.3) {
            // Background sutil para o título
            RenderUtil.drawRoundedRect(sx, currentY, sw, visibleTitleH, 4, new Color(35, 35, 45, 150));
            
            // Linha roxa à esquerda para conectar com ClanTag
            RenderUtil.drawRect(sx, currentY, 3, visibleTitleH, new Color(138, 43, 226, 200));
            
            if (visibleTitleH > titleH * 0.6) {
                // Texto do título
                font.drawString(sectionTitle, sx + 10, currentY + (visibleTitleH - font.getStringHeight(sectionTitle)) / 2f, 
                        new Color(180, 180, 190, 255).getRGB());
            }
        }
        
        currentY += visibleTitleH + 2;
        totalHeight += visibleTitleH + 2;
        
        // LISTA DAS TAGS
        for (int i = 0; i < savedClanTags.size(); i++) {
            String tag = savedClanTags.get(i);
            boolean isActive = tag.equals(activeClanTag);
            
            int tagH = 22; // Altura das tags
            int visH = (int) (tagH * expT);
            
            if (visH > tagH * 0.3) {
                // Background da tag - estilo lista limpa
                Color bgColor = isActive ? 
                    new Color(70, 45, 100, 180) : 
                    new Color(45, 45, 55, 120);
                
                RenderUtil.drawRoundedRect(sx + 8, currentY, sw - 16, visH, 3, bgColor);
                
                // Border roxa quando ativa
                if (isActive && visH > tagH * 0.5) {
                    RenderUtil.drawRoundedRectOutline(sx + 8, currentY, sw - 16, visH, 3, 1.5f, 
                        new Color(138, 43, 226, 200));
                }
                
                if (visH > tagH * 0.6) {
                    // Nome da tag
                    smallFont.drawString(tag, sx + 16, currentY + (visH - smallFont.getStringHeight(tag)) / 2f, 
                            new Color(255, 255, 255, 255).getRGB());
                    
                    // Botão X para remover
                    int removeW = 16;
                    int removeH = visH - 4;
                    int removeX = sx + sw - removeW - 12;
                    int removeY = currentY + 2;
                    
                    if (removeH > 8) {
                        RenderUtil.drawRoundedRect(removeX, removeY, removeW, removeH, 2, new Color(160, 40, 40, 180));
                        
                        String xText = "×";
                        int textX = removeX + (removeW - smallFont.getStringWidth(xText)) / 2;
                        int textY = removeY + (removeH - smallFont.getStringHeight(xText)) / 2;
                        smallFont.drawString(xText, textX, textY, new Color(255, 255, 255, 200).getRGB());
                    }
                }
            }
            
            currentY += visH + 2;
            totalHeight += visH + 2;
        }
        
        return totalHeight;
    }

    private static Color blendColor(Color a, Color b, double t) {
        t = Math.max(0, Math.min(1, t));
        return new Color(
                (int) (a.getRed() * t + b.getRed() * (1 - t)),
                (int) (a.getGreen() * t + b.getGreen() * (1 - t)),
                (int) (a.getBlue() * t + b.getBlue() * (1 - t)),
                (int) (a.getAlpha() * t + b.getAlpha() * (1 - t))
        );
    }

    private static String capitalize(String s) {
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
}
