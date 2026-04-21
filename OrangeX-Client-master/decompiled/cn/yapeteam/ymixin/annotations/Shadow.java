package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.Type;
import cn.xiaozhou233.asm9.tree.AbstractInsnNode;
import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.xiaozhou233.asm9.tree.FieldInsnNode;
import cn.xiaozhou233.asm9.tree.FieldNode;
import cn.xiaozhou233.asm9.tree.MethodInsnNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.yapeteam.ymixin.annotations.Mixin;
import cn.yapeteam.ymixin.utils.ASMUtils;
import cn.yapeteam.ymixin.utils.StringPair;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.FIELD, ElementType.METHOD})
public @interface Shadow {

    public static class Helper {
        public static boolean isAnnotation(@NotNull AnnotationNode node) {
            return node.desc.substring(1, node.desc.length() - 1).equals(ASMUtils.slash(Shadow.class.getName()));
        }

        public static boolean hasAnnotation(@NotNull MethodNode node) {
            return node.visibleAnnotations != null && node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        public static boolean hasAnnotation(@NotNull FieldNode node) {
            return node.visibleAnnotations != null && node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        public static void processShadow(ClassNode node) {
            ArrayList<StringPair> methodShadows = new ArrayList<StringPair>();
            ArrayList<StringPair> fieldShadows = new ArrayList<StringPair>();
            String targetName = null;
            if (node.visibleAnnotations != null) {
                Type type = (Type)ASMUtils.getAnnotationValue(node.visibleAnnotations.stream().filter(a -> a.desc.contains(ASMUtils.slash(Mixin.class.getName()))).findFirst().orElse(null), "value");
                if (type != null) {
                    targetName = type.getClassName();
                }
                if (targetName != null) {
                    for (MethodNode method : node.methods) {
                        if (!Helper.hasAnnotation(method)) continue;
                        methodShadows.add(new StringPair(method.name, method.desc));
                    }
                    for (FieldNode field : node.fields) {
                        if (!Helper.hasAnnotation(field)) continue;
                        fieldShadows.add(new StringPair(node.name, field.name));
                    }
                    targetName = targetName.replace('.', '/');
                }
            }
            for (MethodNode method : node.methods) {
                for (AbstractInsnNode instruction : method.instructions) {
                    if (instruction instanceof MethodInsnNode) {
                        MethodInsnNode methodInsnNode = (MethodInsnNode)instruction;
                        if (!methodShadows.stream().anyMatch(m -> m.a.equals(methodInsnNode.name) && m.b.equals(methodInsnNode.desc))) continue;
                        methodInsnNode.owner = targetName;
                        continue;
                    }
                    if (!(instruction instanceof FieldInsnNode)) continue;
                    FieldInsnNode fieldInsnNode = (FieldInsnNode)instruction;
                    if (!fieldShadows.stream().anyMatch(f -> f.a.equals(fieldInsnNode.owner) && f.b.equals(fieldInsnNode.name))) continue;
                    fieldInsnNode.owner = targetName;
                }
            }
        }
    }
}
