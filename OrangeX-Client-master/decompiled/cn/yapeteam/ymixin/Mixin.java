package cn.yapeteam.ymixin;

import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.yapeteam.ymixin.ClassBytesProvider;
import cn.yapeteam.ymixin.YMixin;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.util.Objects;

public class Mixin {
    private byte[] targetOldBytes = null;
    private final ClassNode source;
    private ClassNode target;
    private final String targetName;

    public Mixin(ClassNode source, ClassBytesProvider provider) {
        this.source = source;
        Class<?> targetClass = Objects.requireNonNull(Mixin.Helper.getAnnotation(source)).value();
        this.targetName = targetClass.getName().replace('.', '/');
        YMixin.Logger.info("Loading mixin {} target class {}", source.name, this.targetName);
        int try_count = 0;
        while (this.target == null && try_count < 10) {
            try {
                this.targetOldBytes = provider.getClassBytes(targetClass);
                this.target = ASMUtils.node(this.targetOldBytes);
            }
            catch (Throwable ignored) {
                ++try_count;
                try {
                    Thread.sleep(500L);
                }
                catch (InterruptedException interruptedException) {}
            }
        }
        if (this.target == null) {
            YMixin.Logger.error("Failed to load target class {} for mixin {}", targetClass.getName(), source.name);
        } else {
            YMixin.Logger.info("Loaded target class {} for mixin {}, tries: {}", targetClass.getName(), source.name, try_count);
        }
    }

    public byte[] getTargetOldBytes() {
        return this.targetOldBytes;
    }

    public ClassNode getSource() {
        return this.source;
    }

    public ClassNode getTarget() {
        return this.target;
    }

    public String getTargetName() {
        return this.targetName;
    }
}
