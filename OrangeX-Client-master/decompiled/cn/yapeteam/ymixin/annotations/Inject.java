package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.yapeteam.ymixin.annotations.Target;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Retention(value=RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value={ElementType.METHOD})
public @interface Inject {
    public String method();

    public String desc();

    public Target target();

    public static class Helper {
        public static Inject fromNode(final AnnotationNode annotation) {
            return new Inject(){

                @Override
                public Class<? extends Annotation> annotationType() {
                    return Inject.class;
                }

                @Override
                public String method() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "method");
                }

                @Override
                public String desc() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "desc");
                }

                @Override
                public Target target() {
                    AnnotationNode annotationNode = (AnnotationNode)ASMUtils.getAnnotationValue(annotation, "target");
                    if (annotationNode == null) {
                        return null;
                    }
                    return Target.Helper.fromNode(annotationNode);
                }
            };
        }

        public static boolean isAnnotation(@NotNull AnnotationNode node) {
            return node.desc.contains(ASMUtils.slash(Inject.class.getName()));
        }

        public static boolean hasAnnotation(@NotNull MethodNode node) {
            return node.visibleAnnotations != null && node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        @Nullable
        public static Inject getAnnotation(MethodNode node) {
            if (!Helper.hasAnnotation(node)) {
                return null;
            }
            return Helper.fromNode(node.visibleAnnotations.stream().filter(Helper::isAnnotation).findFirst().orElse(null));
        }
    }
}
