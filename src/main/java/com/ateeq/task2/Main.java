package com.ateeq.task2;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.exception.TextProcessingException;
import com.ateeq.task2.parser.TextParser;
import com.ateeq.task2.service.TextService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final String TEXT_FILE = "text.txt";

    public static void main(String[] args) throws TextProcessingException {
        TextParser parser = new TextParser();
        TextService service = new TextService();

        TextComponent text = parser.parseFile(TEXT_FILE);

        System.out.println("=== RESTORED TEXT ===");
        System.out.println(text.restore());

        System.out.println("\n=== LETTER & SYMBOL COUNT ===");
        System.out.println("Letters: " + service.countLetters(text));
        System.out.println("Symbols: " + service.countSymbols(text));

        System.out.println("\n=== TASK 1: Sentences with most common words ===");
        List<TextComponent> commonSentences = service.findSentencesWithMostCommonWords(text);
        for (TextComponent s : commonSentences) {
            System.out.println("  -> " + s.restore());
        }

        System.out.println("\n=== TASK 2: Sentences sorted by count of letter 'a' ===");
        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'a');
        for (TextComponent s : sorted) {
            System.out.println("  -> " + s.restore());
        }

        System.out.println("\n=== TASK 3: First & last lexeme swapped ===");
        TextComponent swapped = service.swapFirstAndLastLexeme(text);
        System.out.println(swapped.restore());
    }
}
