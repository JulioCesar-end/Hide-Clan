package cn.yapeteam.ymixin.operation.impl;

import cn.xiaozhou233.asm9.Label;
import cn.xiaozhou233.asm9.MethodVisitor;
import cn.xiaozhou233.asm9.Opcodes;
import cn.xiaozhou233.asm9.tree.AbstractInsnNode;
import cn.xiaozhou233.asm9.tree.AnnotationNode;
import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.xiaozhou233.asm9.tree.IincInsnNode;
import cn.xiaozhou233.asm9.tree.InsnList;
import cn.xiaozhou233.asm9.tree.JumpInsnNode;
import cn.xiaozhou233.asm9.tree.LabelNode;
import cn.xiaozhou233.asm9.tree.LineNumberNode;
import cn.xiaozhou233.asm9.tree.MethodNode;
import cn.xiaozhou233.asm9.tree.VarInsnNode;
import cn.yapeteam.ymixin.Mixin;
import cn.yapeteam.ymixin.YMixin;
import cn.yapeteam.ymixin.annotations.Inject;
import cn.yapeteam.ymixin.annotations.Local;
import cn.yapeteam.ymixin.annotations.Target;
import cn.yapeteam.ymixin.operation.Operation;
import cn.yapeteam.ymixin.utils.ASMUtils;
import cn.yapeteam.ymixin.utils.DescParser;
import cn.yapeteam.ymixin.utils.Mapper;
import cn.yapeteam.ymixin.utils.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;

public class InjectOperation
implements Operation {
    private static LabelNode[] getBlock(AbstractInsnNode node, InsnList list) {
        LabelNode first = null;
        LabelNode last = null;
        for (int i = 0; i < list.size(); ++i) {
            AbstractInsnNode abstractInsnNode = list.get(i);
            if (abstractInsnNode instanceof LabelNode) {
                first = (LabelNode)abstractInsnNode;
            }
            if (abstractInsnNode == node) break;
        }
        boolean passed = false;
        for (AbstractInsnNode abstractInsnNode : list) {
            if (abstractInsnNode == node) {
                passed = true;
            }
            if (!passed || !(abstractInsnNode instanceof LabelNode)) continue;
            last = (LabelNode)abstractInsnNode;
            break;
        }
        return new LabelNode[]{first, last};
    }

    private static void processReturnLabel(MethodNode source) {
        if (source.desc.endsWith("V")) {
            if (source.instructions.get(source.instructions.size() - 1) instanceof LabelNode) {
                source.instructions.remove(source.instructions.get(source.instructions.size() - 1));
            }
            while (!(source.instructions.get(source.instructions.size() - 1) instanceof LabelNode)) {
                source.instructions.remove(source.instructions.get(source.instructions.size() - 1));
            }
        }
    }

    private static int getLocalVarIndex(MethodNode node, final String name) {
        try {
            return Integer.parseInt(name);
        }
        catch (Exception exception) {
            final int[] varIndex = new int[]{-1};
            node.accept(new MethodVisitor(589824){

                @Override
                public void visitLocalVariable(String varName, String descriptor, String signature, Label start, Label end, int index) {
                    if (name.equals(varName)) {
                        varIndex[0] = index;
                    }
                    super.visitLocalVariable(varName, descriptor, signature, start, end, index);
                }
            });
            return varIndex[0];
        }
    }

    private static ArrayList<String[]> getLocalParameters(MethodNode node) {
        ArrayList<String[]> parameters = new ArrayList<String[]>();
        if (node.visibleParameterAnnotations == null) {
            return parameters;
        }
        for (List<AnnotationNode> visibleParameterAnnotation : node.visibleParameterAnnotations) {
            for (AnnotationNode annotationNode : visibleParameterAnnotation) {
                if (!annotationNode.desc.contains(ASMUtils.slash(Local.class.getName()))) continue;
                Local local = Local.Builder.fromAnnotation(annotationNode);
                parameters.add(new String[]{local.source(), local.index() != -1 ? String.valueOf(local.index()) : local.target()});
            }
        }
        return parameters;
    }

    private static void processLocalValues(MethodNode source, MethodNode target) {
        VarInsnNode varInsnNode;
        AbstractInsnNode instruction;
        int max_index = 0;
        for (AbstractInsnNode instruction2 : target.instructions) {
            if (!(instruction2 instanceof VarInsnNode) || !Operation.isLoadOpe(instruction2.getOpcode()) && !Operation.isStoreOpe(instruction2.getOpcode())) continue;
            VarInsnNode varInsnNode2 = (VarInsnNode)instruction2;
            max_index = Math.max(max_index, varInsnNode2.var);
        }
        HashMap<Integer, Integer> varMap = new HashMap<Integer, Integer>();
        ArrayList<String[]> sourceParameters = InjectOperation.getLocalParameters(source);
        for (int i = 0; i < source.instructions.size(); ++i) {
            instruction = source.instructions.get(i);
            if (!(instruction instanceof VarInsnNode) || !Operation.isStoreOpe(instruction.getOpcode())) continue;
            varInsnNode = (VarInsnNode)instruction;
            boolean canChange = true;
            for (String[] sourceParameter : sourceParameters) {
                if (InjectOperation.getLocalVarIndex(source, sourceParameter[0]) != varInsnNode.var) continue;
                canChange = false;
            }
            if (!canChange) continue;
            varMap.put(varInsnNode.var, varInsnNode.var + max_index);
        }
        for (String[] sourceParameter : sourceParameters) {
            varMap.put(InjectOperation.getLocalVarIndex(source, sourceParameter[0]), InjectOperation.getLocalVarIndex(target, sourceParameter[1]));
        }
        for (int i = 0; i < source.instructions.size(); ++i) {
            Integer index;
            instruction = source.instructions.get(i);
            if (instruction instanceof VarInsnNode && (Operation.isLoadOpe(instruction.getOpcode()) || Operation.isStoreOpe(instruction.getOpcode()))) {
                varInsnNode = (VarInsnNode)instruction;
                index = (Integer)varMap.get(varInsnNode.var);
                if (index == null) continue;
                varInsnNode.var = index;
                continue;
            }
            if (!(instruction instanceof IincInsnNode)) continue;
            IincInsnNode iincInsnNode = (IincInsnNode)instruction;
            index = (Integer)varMap.get(iincInsnNode.var);
            if (index == null) continue;
            iincInsnNode.var = index;
        }
    }

    private static void insert(MethodNode source, MethodNode target, Inject info) {
        AbstractInsnNode targetNode = InjectOperation.findTargetInsnNode(target, info);
        if (targetNode == null) {
            YMixin.Logger.error("No target found: {} in {}", info.target().value() + " " + info.target().target(), target.name);
            return;
        }
        LabelNode[] block = InjectOperation.getBlock(targetNode, target.instructions);
        Target.Shift shift = info.target().shift();
        InsnList list = new InsnList();
        if (info.target().value().equals("HEAD")) {
            boolean added = false;
            for (int i = 0; i < target.instructions.size(); ++i) {
                AbstractInsnNode instruction = target.instructions.get(i);
                if (instruction instanceof LineNumberNode && !added) {
                    added = true;
                    list.add(source.instructions);
                }
                list.add(instruction);
            }
            target.instructions = list;
            return;
        }
        source.instructions.remove(source.instructions.get(0));
        LabelNode back = new LabelNode();
        source.instructions.add(new JumpInsnNode(167, shift == Target.Shift.BEFORE ? back : block[1]));
        for (int i = 0; i < target.instructions.size(); ++i) {
            AbstractInsnNode instruction = target.instructions.get(i);
            if (shift == Target.Shift.BEFORE && instruction == block[0]) {
                list.add(instruction);
                list.add(new JumpInsnNode(167, (LabelNode)target.instructions.get(target.instructions.size() - 1)));
                list.add(back);
                continue;
            }
            if (shift == Target.Shift.AFTER && instruction.getNext() == block[1]) {
                list.add(instruction);
                list.add(new JumpInsnNode(167, (LabelNode)target.instructions.get(target.instructions.size() - 1)));
                continue;
            }
            list.add(instruction);
        }
        list.add(source.instructions);
        list.add(new LabelNode());
        target.instructions = list;
    }

    @Override
    public void dispose(Mixin mixin) {
        ClassNode source = mixin.getSource();
        ClassNode target = mixin.getTarget();
        List injections = source.methods.stream().filter(Inject.Helper::hasAnnotation).collect(Collectors.toList());
        for (MethodNode injection : injections) {
            Inject info = Inject.Helper.getAnnotation(injection);
            if (info == null) continue;
            MethodNode targetMethod = Operation.findTargetMethod(target.methods, mixin.getTargetName(), info.method(), info.desc());
            if (targetMethod == null) {
                YMixin.Logger.error("No method found: {} in {}", Mapper.mapWithSuper(mixin.getTargetName(), info.method(), info.desc(), Mapper.Type.Method) + DescParser.mapDesc(info.desc()), target.name);
                return;
            }
            InjectOperation.processReturnLabel(injection);
            InjectOperation.processLocalValues(injection, targetMethod);
            try {
                InjectOperation.insert(injection, targetMethod, info);
            }
            catch (Throwable e) {
                YMixin.Logger.exception(e);
            }
        }
    }

    private static int getOperationCode(String ope) {
        int opcode = -1;
        try {
            opcode = (Integer)Opcodes.class.getField(ope).get(null);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            // empty catch block
        }
        return opcode;
    }

    private static String getMethodInsnNodeOperation(@NotNull AbstractInsnNode node) {
        final String[] target = new String[]{null};
        node.accept(new MethodVisitor(589824){

            @Override
            public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {
                target[0] = owner + "." + name + descriptor;
            }
        });
        return target[0];
    }

    private static String getFieldInsnNodeOperation(@NotNull AbstractInsnNode node) {
        final String[] target = new String[]{null};
        node.accept(new MethodVisitor(589824){

            @Override
            public void visitFieldInsn(int opcode, String owner, String name, String descriptor) {
                target[0] = owner + "." + name + " " + descriptor;
            }
        });
        return target[0];
    }

    private static String[] parseOpe(String ope) {
        String[] owner_name$desc = StringUtil.split(ope, ".");
        String owner = owner_name$desc[0];
        String name = ope.contains(" ") ? StringUtil.split(owner_name$desc[1], " ")[0] : StringUtil.split(owner_name$desc[1], "(")[0];
        String desc = owner_name$desc[1].replace(name, "").replace(" ", "");
        return new String[]{owner, name, desc};
    }

    private static String mapOperation(String ope) {
        boolean isMethod = !ope.contains(" ");
        String[] values = InjectOperation.parseOpe(ope);
        String[] res = new String[]{Mapper.map(null, values[0], null, Mapper.Type.Class), isMethod ? Mapper.mapMethodWithSuper(values[0], values[1], values[2]) : Mapper.mapFieldWithSuper(values[0], values[1], values[2]), DescParser.mapDesc(values[2])};
        return res[0] + "." + res[1] + (isMethod ? "" : " ") + res[2];
    }

    private static AbstractInsnNode findTargetInsnNode(MethodNode target, Inject info) {
        Target targetInfo = info.target();
        String targetOpe = targetInfo.target().isEmpty() ? "" : InjectOperation.mapOperation(targetInfo.target());
        int opcode = InjectOperation.getOperationCode(targetInfo.value());
        int index = 0;
        for (AbstractInsnNode instruction : target.instructions) {
            if (instruction.getOpcode() != opcode || !targetOpe.isEmpty() && !(targetOpe.contains(" ") ? InjectOperation.getFieldInsnNodeOperation(instruction) : InjectOperation.getMethodInsnNodeOperation(instruction)).equals(targetOpe)) continue;
            if (index == targetInfo.ordinal()) {
                return instruction;
            }
            ++index;
        }
        return null;
    }
}
