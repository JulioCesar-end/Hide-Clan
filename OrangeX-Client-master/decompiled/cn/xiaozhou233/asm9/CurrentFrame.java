package cn.xiaozhou233.asm9;

import cn.xiaozhou233.asm9.Frame;
import cn.xiaozhou233.asm9.Label;
import cn.xiaozhou233.asm9.Symbol;
import cn.xiaozhou233.asm9.SymbolTable;

final class CurrentFrame
extends Frame {
    CurrentFrame(Label owner) {
        super(owner);
    }

    void execute(int opcode, int arg, Symbol symbolArg, SymbolTable symbolTable) {
        super.execute(opcode, arg, symbolArg, symbolTable);
        Frame successor = new Frame(null);
        this.merge(symbolTable, successor, 0);
        this.copyFrom(successor);
    }
}
