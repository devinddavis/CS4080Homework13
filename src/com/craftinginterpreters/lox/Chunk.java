package com.craftinginterpreters.lox;

import java.util.ArrayList;
import java.util.List;

public class Chunk {
    public final List<Byte> code = new ArrayList<>();
    public final List<Integer> lines = new ArrayList<>();
    public final ValueArray constants = new ValueArray();

    public void writeChunk(byte byteValue, int line) {
        code.add(byteValue);
        lines.add(line);
    }

    public int addConstant(Object value) {
        return constants.writeValue(value);
    }
}