package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(value=RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value={ElementType.PARAMETER})
public @interface Target {
    public String value();

    public String target() default "";

    public Shift shift() default Shift.BEFORE;

    public int ordinal() default 0;

    public static class Helper {
        public static Target fromNode(final AnnotationNode annotation) {
            return new Target(){

                @Override
                public Class<? extends Annotation> annotationType() {
                    return Target.class;
                }

                @Override
                public String value() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "value");
                }

                @Override
                public String target() {
                    Object value = ASMUtils.getAnnotationValue(annotation, "target");
                    if (value == null) {
                        return "";
                    }
                    return (String)value;
                }

                @Override
                public Shift shift() {
                    Object value = ASMUtils.getAnnotationValue(annotation, "shift");
                    if (value == null) {
                        return Shift.BEFORE;
                    }
                    return Shift.valueOf(((String[])value)[1]);
                }

                @Override
                public int ordinal() {
                    Object value = ASMUtils.getAnnotationValue(annotation, "ordinal");
                    if (value == null) {
                        return 0;
                    }
                    return (Integer)value;
                }
            };
        }

        public static boolean isAnnotation(AnnotationNode node) {
            return node.desc.contains(ASMUtils.slash(Target.class.getName()));
        }

        public static boolean hasAnnotation(MethodNode node) {
            return node.visibleAnnotations.stream().anyMatch(Helper::isAnnotation);
        }

        public static Target getAnnotation(MethodNode node) {
            if (!Helper.hasAnnotation(node)) {
                return null;
            }
            return Helper.fromNode(node.visibleAnnotations.stream().filter(Helper::isAnnotation).findFirst().orElse(null));
        }
    }

    public static enum Shift {
        AFTER,
        BEFORE;

    }
}
