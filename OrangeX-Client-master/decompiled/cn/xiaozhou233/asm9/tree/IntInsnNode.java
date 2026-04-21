package cn.xiaozhou233.asm9.tree;

import cn.xiaozhou233.asm9.MethodVisitor;
import cn.xiaozhou233.asm9.tree.AbstractInsnNode;
import cn.xiaozhou233.asm9.tree.LabelNode;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class IntInsnNode
extends AbstractInsnNode {
    public int operand;

    public IntInsnNode(int opcode, int operand) {
        super(opcode);
        this.operand = operand;
    }

    public void setOpcode(int opcode) {
        this.opcode = opcode;
    }

    @Override
    public int getType() {
        return 1;
    }

    @Override
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitIntInsn(this.opcode, this.operand);
        this.acceptAnnotations(methodVisitor);
    }

    @Override
    public AbstractInsnNode clone(Map<LabelNode, LabelNode> clonedLabels) {
        return new IntInsnNode(this.opcode, this.operand).cloneAnnotations(this);
    }
}
