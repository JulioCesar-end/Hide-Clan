package cn.yapeteam.ymixin;

import cn.xiaozhou233.asm9.tree.ClassNode;
import cn.yapeteam.ymixin.Mixin;
import cn.yapeteam.ymixin.YMixin;
import cn.yapeteam.ymixin.annotations.Shadow;
import cn.yapeteam.ymixin.operation.Operation;
import cn.yapeteam.ymixin.operation.impl.InjectOperation;
import cn.yapeteam.ymixin.operation.impl.OverwriteOperation;
import cn.yapeteam.ymixin.utils.ASMUtils;
import cn.yapeteam.ymixin.utils.ClassMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Transformer {
    private final ArrayList<Mixin> mixins;
    private final ArrayList<Operation> operations;
    private final Map<String, byte[]> oldBytes = new HashMap<String, byte[]>();

    public Transformer() {
        this.mixins = new ArrayList();
        this.operations = new ArrayList();
        this.operations.add(new InjectOperation());
        this.operations.add(new OverwriteOperation());
    }

    public void addMixin(byte[] bytes) throws Throwable {
        this.addMixin(ASMUtils.node(bytes));
    }

    public void addMixin(Class<?> clazz) throws Throwable {
        this.addMixin(YMixin.classBytesProvider.getClassBytes(clazz));
    }

    public void addMixin(ClassNode node) throws Throwable {
        Shadow.Helper.processShadow(node);
        ClassMapper.map(node, ClassMapper.MapMode.Mixed);
        this.mixins.add(new Mixin(node, YMixin.classBytesProvider));
    }

    public Map<String, byte[]> transform() {
        HashMap<String, byte[]> classMap = new HashMap<String, byte[]>();
        this.oldBytes.clear();
        for (Mixin mixin : this.mixins) {
            if (mixin.getTarget() == null) {
                YMixin.Logger.warn("Mixin {} has no target class, skipping.", mixin.getSource().name);
                continue;
            }
            String name = mixin.getTarget().name.replace('/', '.');
            this.oldBytes.put(name, mixin.getTargetOldBytes());
            for (Operation operation : this.operations) {
                operation.dispose(mixin);
            }
            try {
                byte[] class_bytes = ASMUtils.rewriteClass(mixin.getTarget());
                classMap.put(name, class_bytes);
            }
            catch (Throwable e) {
                YMixin.Logger.error("Failed to transform class " + name, e);
                YMixin.Logger.exception(e);
            }
        }
        return classMap;
    }

    public ArrayList<Mixin> getMixins() {
        return this.mixins;
    }

    public ArrayList<Operation> getOperations() {
        return this.operations;
    }

    public Map<String, byte[]> getOldBytes() {
        return this.oldBytes;
    }
}
