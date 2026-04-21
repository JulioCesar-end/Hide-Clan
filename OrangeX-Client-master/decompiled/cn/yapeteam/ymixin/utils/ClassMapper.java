package cn.yapeteam.ymixin.utils;

import cn.xiaozhou233.asm9.Handle;
import cn.xiaozhou233.asm9.Type;
import cn.xiaozhou233.asm9.tree.AbstractInsnNode;
import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.xiaozhou233.asm9.tree.FieldInsnNode;
import cn.xiaozhou233.asm9.tree.FieldNode;
import cn.xiaozhou233.asm9.tree.InvokeDynamicInsnNode;
import cn.xiaozhou233.asm9.tree.LdcInsnNode;
import cn.xiaozhou233.asm9.tree.MethodInsnNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.xiaozhou233.asm9.tree.TypeInsnNode;
import cn.yapeteam.ymixin.YMixin;
import cn.yapeteam.ymixin.annotations.DontMap;
import cn.yapeteam.ymixin.utils.DescParser;
import cn.yapeteam.ymixin.utils.Mapper;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassMapper {
    public static void map(ClassNode node, MapMode mode) throws Throwable {
        if (!YMixin.hasMapping || DontMap.Helper.hasAnnotation(node)) {
            return;
        }
        YMixin.Logger.info("Mapping class {}", node.name);
        if (mode == MapMode.Super || mode == MapMode.Mixed) {
            node.superName = Mapper.getObfClass(node.superName);
        }
        if (mode == MapMode.Interface || mode == MapMode.Mixed) {
            ArrayList<String> interfaces = new ArrayList<String>();
            for (String anInterface : node.interfaces) {
                interfaces.add(Mapper.getObfClass(anInterface));
            }
            node.interfaces = interfaces;
        }
        if ((mode == MapMode.Annotation || mode == MapMode.Mixed) && node.visibleAnnotations != null) {
            for (AnnotationNode visibleAnnotation : node.visibleAnnotations) {
                if (visibleAnnotation.values == null) continue;
                ArrayList<Object> values = new ArrayList<Object>();
                for (int i = 0; i < visibleAnnotation.values.size(); ++i) {
                    Object aValue = visibleAnnotation.values.get(i);
                    if (aValue instanceof Type) {
                        Type type = (Type)aValue;
                        String name = type.getClassName();
                        int count = 0;
                        if (name.contains("[]")) {
                            while (name.contains("[]")) {
                                name = ClassMapper.replaceFirst(name, "[]", "");
                                ++count;
                            }
                        }
                        StringBuilder builder = new StringBuilder();
                        for (int j = 0; j < count; ++j) {
                            builder.append("[");
                        }
                        aValue = Type.getType(builder + "L" + name.replace(name, Mapper.getObfClass(name)).replace('.', '/') + ";");
                    }
                    values.add(aValue);
                }
                visibleAnnotation.values = values;
            }
        }
        if (mode == MapMode.Method || mode == MapMode.Mixed) {
            for (MethodNode method : node.methods) {
                ClassMapper.method(method);
            }
        }
        if (mode == MapMode.Field || mode == MapMode.Mixed) {
            for (FieldNode field : node.fields) {
                ClassMapper.field(field);
            }
        }
    }

    private static String splitDesc(String desc) {
        char[] chars = desc.toCharArray();
        ArrayList<String> types = new ArrayList<String>();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (c != 'L') continue;
            ++i;
            while (chars[i] != ';') {
                builder.append(chars[i]);
                ++i;
            }
            types.add(builder.toString());
            builder = new StringBuilder();
        }
        for (String type : types) {
            builder.append(type).append(';');
        }
        String result = builder.toString();
        result = types.size() == 1 ? result.replace(";", "") : result;
        return result;
    }

    public static String replaceFirst(String string, CharSequence target, CharSequence replacement) {
        return Pattern.compile(target.toString(), 16).matcher(string).replaceFirst(Matcher.quoteReplacement(replacement.toString()));
    }

    private static boolean hasType(String type) {
        return Mapper.getMappings().stream().anyMatch(m -> m.getType() == Mapper.Type.Class && m.getName().equals(type));
    }

    public static void method(MethodNode source) throws Throwable {
        if (source.visibleAnnotations != null) {
            for (AnnotationNode visibleAnnotation : source.visibleAnnotations) {
                if (!DontMap.Helper.isAnnotation(visibleAnnotation)) continue;
                return;
            }
        }
        for (String name : ClassMapper.splitDesc(source.desc).split(";")) {
            source.desc = ClassMapper.replaceFirst(source.desc, name, Mapper.getObfClass(name));
        }
        for (AbstractInsnNode instruction : source.instructions) {
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode methodInsnNode = (MethodInsnNode)instruction;
                if (ClassMapper.hasType(methodInsnNode.owner)) {
                    methodInsnNode.name = Mapper.mapMethodWithSuper(methodInsnNode.owner, methodInsnNode.name, methodInsnNode.desc);
                    methodInsnNode.owner = Mapper.getObfClass(methodInsnNode.owner);
                }
                if (ClassMapper.hasType(ClassMapper.splitDesc(methodInsnNode.desc))) {
                    methodInsnNode.desc = ClassMapper.desc(methodInsnNode.desc);
                }
                for (String name : ClassMapper.splitDesc(methodInsnNode.desc).split(";")) {
                    methodInsnNode.desc = ClassMapper.replaceFirst(methodInsnNode.desc, name, Mapper.getObfClass(name));
                }
                continue;
            }
            if (instruction instanceof TypeInsnNode) {
                TypeInsnNode typeInsnNode = (TypeInsnNode)instruction;
                typeInsnNode.desc = Mapper.map(null, typeInsnNode.desc, null, Mapper.Type.Class);
                continue;
            }
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode fieldInsnNode = (FieldInsnNode)instruction;
                if (ClassMapper.hasType(fieldInsnNode.owner)) {
                    fieldInsnNode.name = Mapper.mapFieldWithSuper(fieldInsnNode.owner, fieldInsnNode.name, fieldInsnNode.desc);
                    fieldInsnNode.owner = Mapper.map(null, fieldInsnNode.owner, null, Mapper.Type.Class);
                }
                if (!ClassMapper.hasType(ClassMapper.splitDesc(fieldInsnNode.desc))) continue;
                fieldInsnNode.desc = ClassMapper.desc(fieldInsnNode.desc);
                continue;
            }
            if (instruction instanceof LdcInsnNode) {
                LdcInsnNode ldcInsnNode = (LdcInsnNode)instruction;
                if (!(ldcInsnNode.cst instanceof Type)) continue;
                Type type = (Type)ldcInsnNode.cst;
                String name = type.getClassName();
                int count = 0;
                if (name.contains("[]")) {
                    while (name.contains("[]")) {
                        name = ClassMapper.replaceFirst(name, "[]", "");
                        ++count;
                    }
                }
                StringBuilder builder = new StringBuilder();
                for (int i = 0; i < count; ++i) {
                    builder.append("[");
                }
                ldcInsnNode.cst = Type.getType(builder + "L" + name.replace(name, Mapper.getObfClass(name)).replace('.', '/') + ";");
                continue;
            }
            if (!(instruction instanceof InvokeDynamicInsnNode)) continue;
            InvokeDynamicInsnNode invokeDynamicInsnNode = (InvokeDynamicInsnNode)instruction;
            invokeDynamicInsnNode.desc = DescParser.mapDesc(invokeDynamicInsnNode.desc);
            for (int i = 0; i < invokeDynamicInsnNode.bsmArgs.length; ++i) {
                Object bsmArg = invokeDynamicInsnNode.bsmArgs[i];
                if (bsmArg instanceof Handle) {
                    Handle handle = (Handle)bsmArg;
                    invokeDynamicInsnNode.bsmArgs[i] = new Handle(handle.getTag(), Mapper.getObfClass(handle.getOwner()), Mapper.map(handle.getOwner(), handle.getName(), handle.getDesc(), Mapper.Type.Method), DescParser.mapDesc(handle.getDesc()), handle.isInterface());
                    continue;
                }
                if (!(bsmArg instanceof Type)) continue;
                Type type = (Type)bsmArg;
                String desc = type.toString();
                invokeDynamicInsnNode.bsmArgs[i] = Type.getType(DescParser.mapDesc(desc));
            }
        }
    }

    public static void field(FieldNode node) {
        for (String name : ClassMapper.splitDesc(node.desc).split(";")) {
            node.desc = ClassMapper.replaceFirst(node.desc, name, Mapper.getObfClass(name));
        }
    }

    private static String desc(String desc) {
        for (String name : ClassMapper.splitDesc(desc).split(";")) {
            desc = ClassMapper.replaceFirst(desc, name, Mapper.getObfClass(name));
        }
        return desc;
    }

    public static enum MapMode {
        Super,
        Interface,
        Annotation,
        Method,
        Field,
        Mixed;

    }
}
