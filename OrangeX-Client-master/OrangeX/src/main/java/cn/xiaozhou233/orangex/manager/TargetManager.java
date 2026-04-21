package cn.xiaozhou233.orangex.manager;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

import java.util.ArrayList;
import java.util.List;

public class TargetManager {
    @Getter
    private final List<String> targets = new ArrayList<>();
    
    @Getter
    @Setter
    private String targetName = null;

    public void addTarget(String name) {
        if (!targets.contains(name.toLowerCase())) {
            targets.add(name.toLowerCase());
        }
    }

    public void removeTarget(String name) {
        targets.removeIf(target -> target.equalsIgnoreCase(name));
    }

    public void clearTargets() {
        targets.clear();
    }

    public boolean hasTargets() {
        return !targets.isEmpty();
    }

    public boolean isTarget(String name) {
        return targets.stream().anyMatch(target -> target.equalsIgnoreCase(name));
    }

    public void clear() {
        this.targetName = null;
        this.targets.clear();
    }

    public boolean hasTarget() {
        return this.targetName != null || !targets.isEmpty();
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
        for (Object obj : entityList) {
            Entity entity = (Entity) obj;
            if (!(entity instanceof EntityLivingBase) || !this.isTarget(entity.getName())) continue;
            float collisionSize = entity.getCollisionBorderSize();
            AxisAlignedBB axisalignedbb = entity.getEntityBoundingBox().expand((double) collisionSize, (double) collisionSize, (double) collisionSize);
            MovingObjectPosition movingobjectposition = axisalignedbb.calculateIntercept(eyePos, reachVec);
            if (axisalignedbb.isVecInside(eyePos)) {
                return (EntityLivingBase) entity;
            }
            if (movingobjectposition == null) continue;
            return (EntityLivingBase) entity;
        }
        return null;
    }
}
