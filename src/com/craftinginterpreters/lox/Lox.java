package com.craftinginterpreters.lox;

public class Lox {
    public static void main(String[] args) {
        Chunk chunk = new Chunk();
        VM vm = new VM();

        System.out.println("Execution result:");

        LoxClass muffinClass = new LoxClass("Muffin");
        LoxInstance muffin = new LoxInstance(muffinClass);

        int muffinIdx = chunk.addConstant(muffin);
        int flavorIdx = chunk.addConstant("flavor");
        int blueberryIdx = chunk.addConstant("blueberry");

        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 1);
        chunk.writeChunk((byte) muffinIdx, 1);

        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 2);
        chunk.writeChunk((byte) blueberryIdx, 2);

        chunk.writeChunk((byte) OpCode.OP_SET_PROPERTY.ordinal(), 3);
        chunk.writeChunk((byte) flavorIdx, 3);

        chunk.writeChunk((byte) OpCode.OP_POP.ordinal(), 4);

        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal(), 5);
        chunk.writeChunk((byte) muffinIdx, 5);

        chunk.writeChunk((byte) OpCode.OP_GET_PROPERTY.ordinal(), 6);
        chunk.writeChunk((byte) flavorIdx, 6);

        chunk.writeChunk((byte) OpCode.OP_PRINT.ordinal(), 7);
        chunk.writeChunk((byte) OpCode.OP_RETURN.ordinal(), 8);

        vm.interpret(chunk);
    }
}