package com.ateeq.task2.util;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;

import java.util.ArrayList;
import java.util.List;

public class TextUtil {

    private TextUtil() {
    }

    public static List<TextComponent> getSentences(TextComponent text) {
        List<TextComponent> sentences = new ArrayList<>();
        for (TextComponent paragraph : text.getChildren()) {
            sentences.addAll(paragraph.getChildren());
        }
        return sentences;
    }

    public static List<TextComponent> getLexemes(TextComponent sentence) {
        return sentence.getChildren();
    }

    public static String getLexemeWord(TextComponent lexeme) {
        return lexeme.restore().replaceAll("[^a-zA-Zа-яА-ЯёЁ]", "").toLowerCase();
    }

    public static long countLetters(TextComponent component) {
        if (component.getType() == TextComponentType.SYMBOL) {
            char c = component.restore().charAt(0);
            return Character.isLetter(c) ? 1 : 0;
        }
        long count = 0;
        for (TextComponent child : component.getChildren()) {
            count += countLetters(child);
        }
        return count;
    }

    public static long countSymbols(TextComponent component) {
        if (component.getType() == TextComponentType.SYMBOL) {
            return 1;
        }
        long count = 0;
        for (TextComponent child : component.getChildren()) {
            count += countSymbols(child);
        }
        return count;
    }
}
