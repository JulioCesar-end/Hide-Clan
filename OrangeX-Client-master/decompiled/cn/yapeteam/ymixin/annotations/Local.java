package cn.yapeteam.ymixin.annotations;

import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.yapeteam.ymixin.utils.ASMUtils;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.PARAMETER})
public @interface Local {
    public String source();

    public String target() default "";

    public int index() default -1;

    public static class Builder {
        public static Local fromAnnotation(final AnnotationNode annotation) {
            return new Local(){

                @Override
                public Class<? extends Annotation> annotationType() {
                    return Local.class;
                }

                @Override
                public String source() {
                    return (String)ASMUtils.getAnnotationValue(annotation, "source");
                }

                @Override
                public String target() {
                    Object object = ASMUtils.getAnnotationValue(annotation, "target");
                    if (object != null) {
                        return (String)object;
                    }
                    return "";
                }

                @Override
                public int index() {
                    Object object = ASMUtils.getAnnotationValue(annotation, "index");
                    if (object != null) {
                        return (Integer)object;
                    }
                    return -1;
                }
            };
        }
    }
}
