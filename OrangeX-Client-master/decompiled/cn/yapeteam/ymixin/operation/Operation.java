package cn.yapeteam.ymixin.operation;

import cn.xiaozhou233.asm9.Opcodes;
import cn.xiaozhou233.asm9.tree.LabelNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.yapeteam.ymixin.Mixin;
import cn.yapeteam.ymixin.utils.DescParser;
import cn.yapeteam.ymixin.utils.Mapper;
import java.lang.reflect.Field;
import java.util.List;

public interface Operation {
    public static final int ASM_API = 589824;

    public void dispose(Mixin var1);

    public static boolean isLoadOpe(int opcode) {
        for (Field field : Opcodes.class.getFields()) {
            if (!field.getName().endsWith("LOAD")) continue;
            try {
                if ((Integer)field.get(null) != opcode) continue;
                return true;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return false;
    }

    public static boolean isStoreOpe(int opcode) {
        for (Field field : Opcodes.class.getFields()) {
            if (!field.getName().endsWith("STORE")) continue;
            try {
                if ((Integer)field.get(null) != opcode) continue;
                return true;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        LabelNode node = new LabelNode();
        return false;
    }

    public static MethodNode findTargetMethod(List<MethodNode> list, String owner, String name, String desc) {
        name = Mapper.mapWithSuper(owner, name, desc, Mapper.Type.Method);
        desc = DescParser.mapDesc(desc);
        String finalName = name;
        String finalDesc = desc;
        return list.stream().filter(m -> m != null && m.name.equals(finalName) && m.desc.equals(finalDesc)).findFirst().orElse(null);
    }
}
