package cn.xiaozhou233.orangex.manager;

import cn.xiaozhou233.orangex.OrangeX;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class TargetManager {
    private String targetName = null;

    public void clear() {
        this.targetName = null;
    }

    public boolean hasTarget() {
        return this.targetName != null;
    }

    public boolean isTarget(String name) {
        if (OrangeX.getInstance().getFriendManager().isFriend(name)) {
            return false;
        }
        return this.hasTarget() && this.targetName.equalsIgnoreCase(name);
    }

    public EntityLivingBase getTargetEntity(double range) {
        if (!this.hasTarget()) {
            return null;
        }
        Minecraft mc = Minecraft.getMinecraft();
        Entity renderViewEntity = mc.getRenderViewEntity();
        if (renderViewEntity == null || mc.theWorld == null) {
            return null;
        }
        Vec3 eyePos = renderViewEntity.getPositionEyes(1.0f);
        Vec3 lookVec = renderViewEntity.getLook(1.0f);
        Vec3 reachVec = eyePos.addVector(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range);
        List entityList = mc.theWorld.getEntitiesWithinAABBExcludingEntity(renderViewEntity, renderViewEntity.getEntityBoundingBox().addCoord(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range).expand(1.0, 1.0, 1.0));
        for (Entity entity : entityList) {
            if (!(entity instanceof EntityLivingBase) || !this.isTarget(entity.getName())) continue;
            float collisionSize = entity.getCollisionBorderSize();
            AxisAlignedBB axisalignedbb = entity.getEntityBoundingBox().expand((double)collisionSize, (double)collisionSize, (double)collisionSize);
            MovingObjectPosition movingobjectposition = axisalignedbb.calculateIntercept(eyePos, reachVec);
            if (axisalignedbb.isVecInside(eyePos)) {
                return (EntityLivingBase)entity;
            }
            if (movingobjectposition == null) continue;
            return (EntityLivingBase)entity;
        }
        return null;
    }

    @Generated
    public String getTargetName() {
        return this.targetName;
    }

    @Generated
    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }
}
