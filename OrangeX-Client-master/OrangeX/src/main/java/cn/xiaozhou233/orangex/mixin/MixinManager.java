package cn.xiaozhou233.orangex.mixin;

import cn.xiaozhou233.orangex.mixin.impl.MixinEntityRenderer;
import cn.xiaozhou233.orangex.mixin.impl.MixinGuiIngame;
import cn.xiaozhou233.orangex.mixin.impl.MixinLayerBipedArmor;
import cn.xiaozhou233.orangex.mixin.impl.MixinLayerHeldItem;
import cn.xiaozhou233.orangex.mixin.impl.MixinMinecraft;
import cn.xiaozhou233.orangex.mixin.impl.MixinNetHandlerPlayClient;
import cn.xiaozhou233.orangex.mixin.impl.MixinPlayerControllerMP;
import cn.xiaozhou233.orangex.mixin.impl.MixinRender;
import cn.xiaozhou233.orangex.mixin.impl.MixinRenderManager;
import cn.xiaozhou233.orangex.mixin.impl.MixinRendererLivingEntity;
import cn.xiaozhou233.orangex.utils.JuiceAgentFacade;
import cn.yapeteam.ymixin.Transformer;
import cn.yapeteam.ymixin.YMixin;

public final class MixinManager {

    public void start() {

        ClassLoader cl = MixinManager.class.getClassLoader();

        YMixin.init(
                className -> {
                    try {
                        return Class.forName(
                                className.replace("/", "."),
                                false,
                                cl
                        );
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                },
                clazz -> {
                    byte[] classBytes = JuiceAgentFacade.getClassBytes(clazz);
                    if (classBytes == null) {
                        throw new RuntimeException(
                                "ClassBytes null: " + clazz.getName()
                        );
                    }
                    return classBytes;
                },
                null,
                null,
                null
        );

        Transformer transformer = new Transformer();
        try {
            transformer.addMixin(MixinGuiIngame.class);
            transformer.addMixin(MixinMinecraft.class);
            transformer.addMixin(MixinEntityRenderer.class);
            transformer.addMixin(MixinNetHandlerPlayClient.class);
            
            // ClanHider mixins
            transformer.addMixin(MixinPlayerControllerMP.class);
            transformer.addMixin(MixinRender.class);
            transformer.addMixin(MixinRendererLivingEntity.class);
            transformer.addMixin(MixinLayerHeldItem.class);
            transformer.addMixin(MixinLayerBipedArmor.class);
            transformer.addMixin(MixinRenderManager.class);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to add mixin", e);
        }

        transformer.transform().forEach((name, bytes) -> {
            try {
                Class<?> targetClass = Class.forName(name, false, cl);
                boolean ok = JuiceAgentFacade.redefineClass(targetClass, bytes);
                if (!ok) {
                    throw new RuntimeException("Redefine failed: " + name);
                }
                System.out.println("[OrangeX] Redefined class: " + name);
            } catch (Throwable e) {
                throw new RuntimeException(
                        "Failed to redefine class: " + name,
                        e
                );
            }
        });
    }
}
