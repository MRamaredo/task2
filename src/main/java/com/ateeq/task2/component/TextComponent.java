package com.ateeq.task2.component;

import java.util.List;

public interface TextComponent {

    TextComponentType getType();

    void add(TextComponent component);

    List<TextComponent> getChildren();

    String restore();
}
