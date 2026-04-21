package cn.xiaozhou233.orangex.module.impl.combat;

import cn.xiaozhou233.orangex.OrangeX;
import cn.xiaozhou233.orangex.event.impl.EventRender3D;
import cn.xiaozhou233.orangex.module.Module;
import cn.xiaozhou233.orangex.module.ModuleCategory;
import cn.xiaozhou233.orangex.module.value.BooleanValue;
import cn.xiaozhou233.orangex.module.value.NumberValue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.MathHelper;
import org.greenrobot.eventbus.Subscribe;
import org.lwjgl.input.Mouse;

import java.util.Comparator;
import java.util.Random;

public class AimAssist extends Module {
    private final NumberValue range = new NumberValue("Range", "Aim range", 4.4, 1.0, 8.0, 0.1);
    private final NumberValue fov = new NumberValue("FOV", "Aim FOV", 180.0, 1.0, 180.0, 1.0);
    private final NumberValue smooth = new NumberValue("Smooth", "Aim smoothness", 3.0, 1.0, 30.0, 0.1);
    private final NumberValue deadzone = new NumberValue("Deadzone", "Center deadzone size", 2.0, 0.0, 10.0, 0.1);
    private final BooleanValue checkWall = new BooleanValue("Check Wall", "Check if target is behind walls", true);
    private final BooleanValue clickOnly = new BooleanValue("Click Only", "Only aim when clicking", false);
    private final BooleanValue swordOnly = new BooleanValue("Sword Only", "Only aim when holding sword and clicking", false);
    private final Random random = new Random();

    public AimAssist() {
        super("AimAssist", ModuleCategory.HIDDEN);
        this.addValues(this.range, this.fov, this.smooth, this.deadzone, this.checkWall, this.clickOnly, this.swordOnly);
    }

    @Subscribe
    public void onRender3D(EventRender3D event) {
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            return;
        }
        if (this.mc.currentScreen != null) {
            return;
        }
        
        // Se Click Only estiver ativo, só funciona quando estiver clicando (botão esquerdo do mouse)
        if (this.clickOnly.getValue() && !Mouse.isButtonDown(0)) {
            return;
        }
        
        // Se Sword Only estiver ativo, só funciona quando estiver segurando espada e clicando
        if (this.swordOnly.getValue()) {
            ItemStack heldItem = this.mc.thePlayer.getHeldItem();
            if (heldItem == null || !(heldItem.getItem() instanceof ItemSword) || !Mouse.isButtonDown(0)) {
                return;
            }
        }
        
        EntityLivingBase entity = this.getBestTarget();
        if (entity == null) {
            return;
        }
        this.findRotation(entity);
    }

    private EntityLivingBase getBestTarget() {
        return this.mc.theWorld.loadedEntityList.stream()
                .filter(e -> e instanceof EntityLivingBase && e != this.mc.thePlayer)
                .map(e -> (EntityLivingBase) e)
                .filter(e -> !e.isDead && e.getHealth() > 0.0f)
                .filter(e -> (double) this.mc.thePlayer.getDistanceToEntity((Entity) e) <= (Double) this.range.getValue())
                .filter(e -> (Boolean) this.checkWall.getValue() == false || this.mc.thePlayer.canEntityBeSeen((Entity) e))
                .filter(e -> this.getRotationDifference((EntityLivingBase) e) <= (Double) this.fov.getValue())
                .min(Comparator.comparingDouble(e -> this.mc.thePlayer.getDistanceToEntity((Entity) e)))
                .orElse(null);
    }

    private boolean isFaced(EntityLivingBase entity, double range) {
        float[] rotations = this.getRotations(entity);
        return (double) Math.abs(MathHelper.wrapAngleTo180_float((float) (rotations[0] - this.mc.thePlayer.rotationYaw))) < 3.0
                && (double) Math.abs(MathHelper.wrapAngleTo180_float((float) (rotations[1] - this.mc.thePlayer.rotationPitch))) < 3.0;
    }

    private double getRotationDifference(EntityLivingBase entity) {
        float[] rotations = this.getRotations(entity);
        float yawDiff = MathHelper.wrapAngleTo180_float((float) (rotations[0] - this.mc.thePlayer.rotationYaw));
        float pitchDiff = MathHelper.wrapAngleTo180_float((float) (rotations[1] - this.mc.thePlayer.rotationPitch));
        return Math.sqrt(yawDiff * yawDiff + pitchDiff * pitchDiff);
    }

    private void findRotation(EntityLivingBase entity) {
        float pitchDiff;
        float[] destRotations = this.getRotations(entity);
        float yawDiff = MathHelper.wrapAngleTo180_float((float) (destRotations[0] - this.mc.thePlayer.rotationYaw));
        double rotationDiff = Math.sqrt(yawDiff * yawDiff + (pitchDiff = MathHelper.wrapAngleTo180_float((float) (destRotations[1] - this.mc.thePlayer.rotationPitch))) * pitchDiff);
        
        if (rotationDiff <= (Double) this.deadzone.getValue()) {
            return;
        }
        
        double supposedTurnSpeed = 20.0;
        double realisticTurnSpeed = rotationDiff * ((supposedTurnSpeed + (this.random.nextGaussian() - 0.5)) / 180.0) / (Double) this.smooth.getValue();
        float finalYaw = this.mc.thePlayer.rotationYaw + (float) ((double) yawDiff * (realisticTurnSpeed / rotationDiff));
        float finalPitch = this.mc.thePlayer.rotationPitch + (float) ((double) pitchDiff * (realisticTurnSpeed / rotationDiff));
        
        float sensitivity = this.mc.gameSettings.mouseSensitivity * 0.6f + 0.2f;
        float multiplier = sensitivity * sensitivity * sensitivity * 1.2f;
        float yawDelta = finalYaw - this.mc.thePlayer.rotationYaw;
        float pitchDelta = finalPitch - this.mc.thePlayer.rotationPitch;
        yawDelta -= yawDelta % multiplier;
        pitchDelta -= pitchDelta % multiplier;
        finalYaw = this.mc.thePlayer.rotationYaw + yawDelta;
        finalPitch = this.mc.thePlayer.rotationPitch + pitchDelta;
        
        this.mc.thePlayer.rotationYaw = finalYaw;
        this.mc.thePlayer.rotationPitch = MathHelper.clamp_float((float) finalPitch, (float) -90.0f, (float) 90.0f);
    }

    private float[] getRotations(EntityLivingBase entity) {
        return this.getRotations(entity.posX, entity.posY + (double) entity.getEyeHeight() - 0.3, entity.posZ);
    }

    private float[] getRotations(double x, double y, double z) {
        double diffX = x - this.mc.thePlayer.posX;
        double diffZ = z - this.mc.thePlayer.posZ;
        double diffY = y - (this.mc.thePlayer.posY + (double) this.mc.thePlayer.getEyeHeight());
        double dist = MathHelper.sqrt_double((double) (diffX * diffX + diffZ * diffZ));
        float yaw = (float) (Math.atan2(diffZ, diffX) * 180.0 / Math.PI) - 90.0f;
        float pitch = (float) (-(Math.atan2(diffY, dist) * 180.0 / Math.PI));
        return new float[]{yaw, pitch};
    }
}
