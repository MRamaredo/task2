package com.ateeq.task2.component;

import java.util.Collections;
import java.util.List;

public class Symbol implements TextComponent {

    private final char value;

    public Symbol(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    @Override
    public TextComponentType getType() {
        return TextComponentType.SYMBOL;
    }

    @Override
    public void add(TextComponent component) {
        throw new UnsupportedOperationException("Cannot add children to Symbol");
    }

    @Override
    public List<TextComponent> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public String restore() {
        return String.valueOf(value);
    }

    @Override
    public String toString() {
        return "Symbol{" + value + "}";
    }
}
