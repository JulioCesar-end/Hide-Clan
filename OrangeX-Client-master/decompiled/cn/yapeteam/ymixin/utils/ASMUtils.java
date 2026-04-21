package cn.yapeteam.ymixin.utils;

import cn.xiaozhou233.asm9.ClassReader;
import cn.xiaozhou233.asm9.ClassWriter;
import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.yapeteam.ymixin.YMixin;
import java.util.ArrayList;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class ASMUtils {
    @Contract(pure=true)
    @NotNull
    public static String slash(@NotNull String s) {
        return s.replace('.', '/');
    }

    public static ClassNode node(byte[] bytes) {
        if (bytes != null && bytes.length != 0) {
            ClassReader reader = new ClassReader(bytes);
            ClassNode node = new ClassNode();
            reader.accept(node, 0);
            return node;
        }
        return null;
    }

    public static byte[] rewriteClass(@NotNull ClassNode node) {
        ClassWriter writer = new ClassWriter(3){

            @Override
            @NotNull
            protected String getCommonSuperClass(@NotNull String type1, @NotNull String type2) {
                try {
                    Class<?> class1 = YMixin.classProvider.get(type1);
                    Class<?> class2 = YMixin.classProvider.get(type2);
                    if (class1 != null && class2 != null) {
                        if (class1.isAssignableFrom(class2)) {
                            return type1;
                        }
                        if (class2.isAssignableFrom(class1)) {
                            return type2;
                        }
                        if (!class1.isInterface() && !class2.isInterface()) {
                            while (!(class1 = class1.getSuperclass()).isAssignableFrom(class2)) {
                            }
                            return class1.getName().replace('.', '/');
                        }
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return "java/lang/Object";
            }
        };
        node.accept(writer);
        return writer.toByteArray();
    }

    public static <T> T getAnnotationValue(AnnotationNode node, String name) {
        if (node != null) {
            for (int i = 0; i < node.values.size(); i += 2) {
                if (!node.values.get(i).equals(name)) continue;
                Object obj = node.values.get(i + 1);
                return (T)obj;
            }
        }
        return null;
    }

    @NotNull
    public static @NotNull String @NotNull [] split(@NotNull String str, String splitter) {
        if (!str.contains(splitter)) {
            return new String[0];
        }
        ArrayList<String> result = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder passed = new StringBuilder();
        for (int i = 0; i < str.length() - (splitter.length() - 1); ++i) {
            StringBuilder sb = new StringBuilder();
            for (int j = i; j < i + splitter.length(); ++j) {
                sb.append(str.charAt(j));
            }
            if (sb.toString().equals(splitter)) {
                result.add(stringBuilder.toString());
                passed.append((CharSequence)stringBuilder);
                passed.append(splitter);
                stringBuilder = new StringBuilder();
                i += splitter.length();
            }
            if (i >= str.length() - 1) continue;
            stringBuilder.append(str.charAt(i));
        }
        String last = str.replace(passed.toString(), "");
        if (!last.isEmpty()) {
            result.add(last);
        }
        return result.toArray(new String[0]);
    }
}
