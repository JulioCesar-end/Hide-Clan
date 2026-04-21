package cn.xiaozhou233.orangex.module.impl.render;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender2D;
import cn.xiaozhou233.orangex.event.impl.EventRender3D;
import cn.xiaozhou233.orangex.font.FontRenderer;
import cn.xiaozhou233.orangex.manager.TargetManager;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StringUtils;
import org.greenrobot.eventbus.Subscribe;
import org.lwjgl.opengl.GL11;

public class TargetHUD
extends Module {
    private final NumberValue posX = new NumberValue("PosX", "X Position %", 50.0, 0.0, 100.0, 1.0);
    private final NumberValue posY = new NumberValue("PosY", "Y Position %", 50.0, 0.0, 100.0, 1.0);
    private final NumberValue distance = new NumberValue("Distance", "Max Distance", 15.0, 1.0, 100.0, 1.0);
    private final BooleanValue mirror = new BooleanValue("Mirror", "Mirror display", false);
    private final BooleanValue showName = new BooleanValue("Show Name", "Display target name", true);
    private final BooleanValue showHealth = new BooleanValue("Show Health", "Display target health", true);
    private final BooleanValue showArmor = new BooleanValue("Show Armor", "Display target armor", true);
    private final BooleanValue showMarker = new BooleanValue("Show Marker", "Display diamond above head", true);
    private final BooleanValue onlyTarget = new BooleanValue("Only Target", "Only show for current target", false);
    private EntityLivingBase currentTarget = null;

    public TargetHUD() {
        super("THUD", ModuleCategory.RENDER);
        this.addValues(this.posX, this.posY, this.distance, this.mirror, this.showName, this.showHealth, this.showArmor, this.showMarker, this.onlyTarget);
    }

    @Subscribe
    public void onRender2D(EventRender2D event) {
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            this.currentTarget = null;
            return;
        }
        if (((Boolean)this.onlyTarget.getValue()).booleanValue()) {
            TargetManager targetManager = OrangeX.getInstance().getTargetManager();
            String targetName = targetManager.getTargetName();
            if (targetName == null) {
                this.currentTarget = null;
                return;
            }
            EntityPlayer target = null;
            for (Object o : this.mc.theWorld.loadedEntityList) {
                EntityPlayer p;
                if (!(o instanceof EntityPlayer) || !targetManager.isTarget((p = (EntityPlayer)o).getName()) || p.isDead || !((double)this.mc.thePlayer.getDistanceToEntity((Entity)p) <= (Double)this.distance.getValue())) continue;
                target = p;
                break;
            }
            if (target != null) {
                this.currentTarget = target;
                this.renderTargetHUD((EntityLivingBase)target);
            } else {
                this.currentTarget = null;
            }
        } else {
            EntityLivingBase target = null;
            if (this.mc.pointedEntity instanceof EntityLivingBase) {
                target = (EntityLivingBase)this.mc.pointedEntity;
            }
            if (target != null && !target.isDead && (double)this.mc.thePlayer.getDistanceToEntity((Entity)target) <= (Double)this.distance.getValue()) {
                this.currentTarget = target;
                this.renderTargetHUD(target);
            } else if (this.currentTarget != null && (this.currentTarget.isDead || (double)this.mc.thePlayer.getDistanceToEntity((Entity)this.currentTarget) > (Double)this.distance.getValue())) {
                this.currentTarget = null;
            } else if (this.currentTarget != null) {
                this.renderTargetHUD(this.currentTarget);
            }
        }
    }

    @Subscribe
    public void onRender3D(EventRender3D event) {
        if (!((Boolean)this.showMarker.getValue()).booleanValue()) {
            return;
        }
        TargetManager targetManager = OrangeX.getInstance().getTargetManager();
        String targetName = targetManager.getTargetName();
        if (targetName == null) {
            return;
        }
        for (Object o : this.mc.theWorld.loadedEntityList) {
            EntityPlayer p;
            if (!(o instanceof EntityPlayer) || !targetManager.isTarget((p = (EntityPlayer)o).getName()) || p.isDead || !((double)this.mc.thePlayer.getDistanceToEntity((Entity)p) <= 15.0)) continue;
            this.renderDiamondMarker((EntityLivingBase)p, event.getPartialTicks());
            break;
        }
    }

    private void renderDiamondMarker(EntityLivingBase target, float partialTicks) {
        double x = target.lastTickPosX + (target.posX - target.lastTickPosX) * (double)partialTicks - this.mc.getRenderManager().viewerPosX;
        double y = target.lastTickPosY + (target.posY - target.lastTickPosY) * (double)partialTicks - this.mc.getRenderManager().viewerPosY;
        double z = target.lastTickPosZ + (target.posZ - target.lastTickPosZ) * (double)partialTicks - this.mc.getRenderManager().viewerPosZ;
        double height = (double)target.height + 0.6;
        GlStateManager.pushMatrix();
        GlStateManager.translate((double)x, (double)(y + height), (double)z);
        float rotation = (float)((double)(System.currentTimeMillis() % 2000L) / 2000.0 * 360.0);
        GlStateManager.rotate((float)rotation, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.scale((double)0.15, (double)0.15, (double)0.15);
        Color color = Color.GREEN;
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)2884);
        GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), (float)0.7f);
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)0.0, (double)1.5, (double)0.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)0.0, (double)1.5, (double)0.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)0.0, (double)1.5, (double)0.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)0.0, (double)1.5, (double)0.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)0.0, (double)-1.5, (double)0.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)0.0, (double)-1.5, (double)0.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)0.0, (double)-1.5, (double)0.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)0.0, (double)-1.5, (double)0.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glEnd();
        GL11.glColor4f((float)0.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glLineWidth((float)1.0f);
        GL11.glBegin((int)1);
        this.drawDiamondEdges(0.0, 1.5, 0.0, -1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 1.0, 0.0, -1.0, -1.0, 0.0, -1.0);
        this.drawDiamondEdges(0.0, -1.5, 0.0, -1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 1.0, 0.0, -1.0, -1.0, 0.0, -1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)-1.0);
        GL11.glVertex3d((double)-1.0, (double)0.0, (double)1.0);
        GL11.glEnd();
        GL11.glEnable((int)2884);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GlStateManager.popMatrix();
    }

    private void drawDiamondEdges(double tx, double ty, double tz, double x1, double y1, double z1, double x2, double y2, double z2, double x3, double y3, double z3, double x4, double y4, double z4) {
        GL11.glVertex3d((double)tx, (double)ty, (double)tz);
        GL11.glVertex3d((double)x1, (double)y1, (double)z1);
        GL11.glVertex3d((double)tx, (double)ty, (double)tz);
        GL11.glVertex3d((double)x2, (double)y2, (double)z2);
        GL11.glVertex3d((double)tx, (double)ty, (double)tz);
        GL11.glVertex3d((double)x3, (double)y3, (double)z3);
        GL11.glVertex3d((double)tx, (double)ty, (double)tz);
        GL11.glVertex3d((double)x4, (double)y4, (double)z4);
    }

    private void renderTargetHUD(EntityLivingBase target) {
        String fullDisplayName;
        FontRenderer font = OrangeX.getInstance().getFontManager().MontserratMedium18;
        ScaledResolution sr = new ScaledResolution(this.mc);
        int screenW = sr.getScaledWidth();
        int screenH = sr.getScaledHeight();
        int startX = (int)((double)screenW * (Double)this.posX.getValue() / 100.0);
        int startY = (int)((double)screenH * (Double)this.posY.getValue() / 100.0);
        String rawName = target.getName();
        String clanTag = "";
        if (target instanceof EntityPlayer && (fullDisplayName = StringUtils.stripControlCodes((String)target.getDisplayName().getUnformattedText())).contains("[") && fullDisplayName.contains("]")) {
            int start = fullDisplayName.indexOf("[") + 1;
            int end = fullDisplayName.indexOf("]");
            if (end > start) {
                clanTag = fullDisplayName.substring(start, end);
            }
        }
        String displayName = "[" + rawName + "]";
        if (!clanTag.isEmpty()) {
            displayName = displayName + " [" + clanTag + "]";
        }
        int contentW = 0;
        if (((Boolean)this.showName.getValue()).booleanValue()) {
            contentW = Math.max(contentW, font.getStringWidth(displayName));
        }
        if (((Boolean)this.showHealth.getValue()).booleanValue()) {
            String healthStr = String.format("\u2764 %.1f", Float.valueOf(target.getHealth()));
            contentW = Math.max(contentW, font.getStringWidth(healthStr));
        }
        if (((Boolean)this.mirror.getValue()).booleanValue()) {
            startX -= contentW;
        }
        int currentY = startY;
        if (((Boolean)this.showName.getValue()).booleanValue()) {
            font.drawStringWithShadow(displayName, startX, currentY, -1);
            currentY += font.getStringHeight(displayName) + 2;
        }
        if (((Boolean)this.showHealth.getValue()).booleanValue()) {
            String healthStr = String.format("\u2764 %.1f", Float.valueOf(target.getHealth()));
            font.drawStringWithShadow(healthStr, startX, currentY, Color.RED.getRGB());
            currentY += font.getStringHeight(healthStr) + 2;
        }
        if (((Boolean)this.showArmor.getValue()).booleanValue() && target instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)target;
            RenderHelper.enableGUIStandardItemLighting();
            for (int i = 3; i >= 0; --i) {
                ItemStack stack = player.inventory.armorInventory[i];
                if (stack == null) continue;
                this.mc.getRenderItem().renderItemAndEffectIntoGUI(stack, startX, currentY);
                if (stack.isItemStackDamageable()) {
                    int max = stack.getMaxDamage();
                    int current = max - stack.getItemDamage();
                    int percent = (int)((float)current / (float)max * 100.0f);
                    int color = -1;
                    color = percent > 75 ? Color.GREEN.getRGB() : (percent > 50 ? Color.YELLOW.getRGB() : (percent > 25 ? Color.ORANGE.getRGB() : Color.RED.getRGB()));
                    font.drawStringWithShadow(percent + "%", startX + 20, currentY + 4, color);
                }
                currentY += 16;
            }
            RenderHelper.disableStandardItemLighting();
        }
    }
}
