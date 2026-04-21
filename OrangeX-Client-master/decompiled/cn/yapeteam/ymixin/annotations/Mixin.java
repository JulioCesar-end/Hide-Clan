package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.Type;
import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.yapeteam.ymixin.YMixin;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE})
public @interface Mixin {
    public Class<?> value();

    public static class Helper {
        public static Mixin fromNode(final AnnotationNode annotation) {
            return new Mixin(){

                @Override
                public Class<? extends Annotation> annotationType() {
                    return Mixin.class;
                }

                @Override
                public Class<?> value() {
                    String className = ((Type)ASMUtils.getAnnotationValue(annotation, "value")).getClassName();
                    return YMixin.classProvider.get(className);
                }
            };
        }

        public static boolean isAnnotation(@NotNull AnnotationNode node) {
            return node.desc.contains(ASMUtils.slash(Mixin.class.getName()));
        }

        public static boolean hasAnnotation(@NotNull ClassNode node) {
            return node.visibleAnnotations != null && node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        @Nullable
        public static Mixin getAnnotation(ClassNode node) {
            if (!Helper.hasAnnotation(node)) {
                return null;
            }
            return Helper.fromNode(node.visibleAnnotations.stream().filter(Helper::isAnnotation).findFirst().orElse(null));
        }
    }
}
