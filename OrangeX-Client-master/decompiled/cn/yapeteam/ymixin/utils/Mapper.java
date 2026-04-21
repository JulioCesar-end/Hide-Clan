package cn.yapeteam.ymixin.utils;

import cn.yapeteam.ymixin.YMixin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public class Mapper {
    private static final ArrayList<Map> mappings = new ArrayList();
    private static final java.util.Map<String, String> cache = new HashMap<String, String>();

    public static void readMapping(String content) {
        YMixin.mappingReader.readMapping(content, Mapper.getMappings());
    }

    public static String map(@Nullable String owner, String name, @Nullable String desc, Type type) {
        String identifier;
        String value;
        if (!YMixin.hasMapping) {
            return name;
        }
        if (owner != null) {
            owner = owner.replace('.', '/');
        }
        if ((value = cache.get(identifier = owner + "." + name + " " + desc)) != null) {
            return value;
        }
        String finalOwner = owner;
        Map map = mappings.stream().filter(m -> !(((Map)m).type != type || type != Type.Class && finalOwner != null && !((Map)m).owner.equals(finalOwner.replace('.', '/')) || !((Map)m).name.equals(name.replace('.', '/')) || type != Type.Class && desc != null && !((Map)m).desc.equals(desc))).findFirst().orElse(new Map(owner, name, "null", name, type));
        String result = map.obf;
        cache.put(identifier, result);
        return result;
    }

    public static String mapWithSuper(String owner, String name, String desc, Type type) {
        if (!YMixin.hasMapping) {
            return name;
        }
        String identifier = (owner = owner.replace('.', '/')) + "." + name + " " + desc;
        String value = cache.get(identifier);
        if (value != null) {
            return value;
        }
        HashMap owners = new HashMap();
        mappings.stream().filter(m -> ((Map)m).type == type && ((Map)m).name.equals(name) && (desc == null || ((Map)m).desc == null || desc.equals(((Map)m).desc))).forEach(m -> owners.put(((Map)m).owner, m));
        String mappedOwner = Mapper.map(null, owner, null, Type.Class);
        Class<?> theClass = YMixin.classProvider.get(mappedOwner);
        ArrayList classes = new ArrayList();
        for (Class<?> superClz = theClass; superClz != Object.class && superClz != null; superClz = superClz.getSuperclass()) {
            classes.add(superClz);
            classes.addAll(Arrays.asList(superClz.getInterfaces()));
        }
        for (Class clazz : classes) {
            Map.Entry entry = owners.entrySet().stream().filter(m -> Mapper.map(null, (String)m.getKey(), null, Type.Class).equals(clz.getName().replace('.', '/'))).findFirst().orElse(null);
            if (entry == null) continue;
            cache.put(identifier, ((Map)entry.getValue()).obf);
            return ((Map)entry.getValue()).obf;
        }
        return name;
    }

    public static String mapMethodWithSuper(String owner, String name, String desc) {
        return Mapper.mapWithSuper(owner, name, desc, Type.Method);
    }

    public static String mapFieldWithSuper(String owner, String name, String desc) {
        return Mapper.mapWithSuper(owner, name, desc, Type.Field);
    }

    public static String getObfClass(String name) {
        return Mapper.map(null, name, null, Type.Class);
    }

    public static ArrayList<Map> getMappings() {
        return mappings;
    }

    public static java.util.Map<String, String> getCache() {
        return cache;
    }

    public static enum Type {
        Class,
        Field,
        Method;

    }

    public static class Map {
        private final String owner;
        private final String name;
        private final String desc;
        private final String obf;
        private final Type type;

        public String getOwner() {
            return this.owner;
        }

        public String getName() {
            return this.name;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getObf() {
            return this.obf;
        }

        public Type getType() {
            return this.type;
        }

        public Map(String owner, String name, String desc, String obf, Type type) {
            this.owner = owner;
            this.name = name;
            this.desc = desc;
            this.obf = obf;
            this.type = type;
        }
    }
}
