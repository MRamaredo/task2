package com.ateeq.task2.component;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {

    private final TextComponentType type;
    private final List<TextComponent> children;

    public TextComposite(TextComponentType type) {
        this.type = type;
        this.children = new ArrayList<>();
    }

    @Override
    public TextComponentType getType() {
        return type;
    }

    @Override
    public void add(TextComponent component) {
        children.add(component);
    }

    @Override
    public List<TextComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public String restore() {
        StringBuilder sb = new StringBuilder();
        if (type == TextComponentType.TEXT) {
            for (int i = 0; i < children.size(); i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append(children.get(i).restore());
            }
        } else if (type == TextComponentType.PARAGRAPH) {
            for (int i = 0; i < children.size(); i++) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(children.get(i).restore());
            }
        } else if (type == TextComponentType.SENTENCE) {
            for (int i = 0; i < children.size(); i++) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(children.get(i).restore());
            }
        } else {
            for (TextComponent child : children) {
                sb.append(child.restore());
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "TextComposite{type=" + type + ", children=" + children.size() + "}";
    }
}
