package com.craftinginterpreters.lox;

public class VM {
    private final Object[] stack = new Object[256];
    private int stackTop = 0;

    public void push(Object value) { stack[stackTop++] = value; }
    public Object pop() { return stack[--stackTop]; }
    public Object peek(int distance) { return stack[stackTop - 1 - distance]; }

    public void interpret(Chunk chunk) {
        int ip = 0;
        while (ip < chunk.code.size()) {
            byte instruction = chunk.code.get(ip++);
            OpCode op = OpCode.values()[instruction];

            switch (op) {
                case OP_CONSTANT:
                    int constantIndex = Byte.toUnsignedInt(chunk.code.get(ip++));
                    push(chunk.constants.values.get(constantIndex));
                    break;
                case OP_CLASS:
                    int classIndex = Byte.toUnsignedInt(chunk.code.get(ip++));
                    String className = (String) chunk.constants.values.get(classIndex);
                    push(new LoxClass(className));
                    break;
                case OP_SET_PROPERTY:
                    int setIndex = Byte.toUnsignedInt(chunk.code.get(ip++));
                    String setName = (String) chunk.constants.values.get(setIndex);
                    if (!(peek(1) instanceof LoxInstance)) {
                        System.err.println("Only instances have fields.");
                        return;
                    }
                    LoxInstance setInstance = (LoxInstance) peek(1);
                    setInstance.fields.put(setName, peek(0));
                    Object value = pop();
                    pop();
                    push(value);
                    break;
                case OP_GET_PROPERTY:
                    int getIndex = Byte.toUnsignedInt(chunk.code.get(ip++));
                    String getName = (String) chunk.constants.values.get(getIndex);
                    if (!(peek(0) instanceof LoxInstance)) {
                        System.err.println("Only instances have properties.");
                        return;
                    }
                    LoxInstance getInstance = (LoxInstance) peek(0);
                    if (getInstance.fields.containsKey(getName)) {
                        pop();
                        push(getInstance.fields.get(getName));
                    } else {
                        System.err.println("Undefined property '" + getName + "'.");
                        return;
                    }
                    break;
                case OP_POP:
                    pop();
                    break;
                case OP_PRINT:
                    System.out.println(pop());
                    break;
                case OP_RETURN:
                    return;
                default:
                    System.err.println("Unknown opcode.");
                    return;
            }
        }
    }
}