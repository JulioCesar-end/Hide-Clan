package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD})
public @interface Overwrite {
    public String method();

    public String desc();

    public static class Helper {
        public static Overwrite fromNode(final AnnotationNode annotation) {
            return new Overwrite(){

                @Override
                public Class<? extends Annotation> annotationType() {
                    return Overwrite.class;
                }

                @Override
                public String method() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "method");
                }

                @Override
                public String desc() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "desc");
                }
            };
        }

        public static boolean isAnnotation(@NotNull AnnotationNode node) {
            return node.desc.contains(ASMUtils.slash(Overwrite.class.getName()));
        }

        public static boolean hasAnnotation(@NotNull MethodNode node) {
            return node.visibleAnnotations != null && node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        @Nullable
        public static Overwrite getAnnotation(MethodNode node) {
            if (!Helper.hasAnnotation(node)) {
                return null;
            }
            return Helper.fromNode(node.visibleAnnotations.stream().filter(Helper::isAnnotation).findFirst().orElse(null));
        }
    }
}
