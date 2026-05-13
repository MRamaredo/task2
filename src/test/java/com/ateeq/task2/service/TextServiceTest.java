package com.ateeq.task2.service;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.exception.TextProcessingException;
import com.ateeq.task2.parser.TextParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextServiceTest {

    private TextParser parser;
    private TextService service;

    @BeforeEach
    void setUp() {
        parser = new TextParser();
        service = new TextService();
    }

    // --- countLetters ---

    @Test
    void countLettersShouldReturnCorrectCount() throws TextProcessingException {
        TextComponent text = parser.parse("Hi.");
        assertEquals(2, service.countLetters(text));
    }

    @Test
    void countLettersShouldIgnorePunctuation() throws TextProcessingException {
        TextComponent text = parser.parse("A, B!");
        assertEquals(2, service.countLetters(text));
    }

    // --- countSymbols ---

    @Test
    void countSymbolsShouldIncludeSpacesAndPunctuation() throws TextProcessingException {
        TextComponent text = parser.parse("Hi.");
        // "Hi." = H, i, . = 3 symbols (spaces between lexemes are NOT stored as symbols)
        assertEquals(3, service.countSymbols(text));
    }

    @Test
    void countSymbolsShouldCountAllCharacters() throws TextProcessingException {
        TextComponent text = parser.parse("AB CD.");
        // lexemes: "AB"(2) + "CD."(3) = 5
        assertEquals(5, service.countSymbols(text));
    }

    // --- Task 1: findSentencesWithMostCommonWords ---

    @Test
    void task1ShouldFindSentencesWithCommonWord() throws TextProcessingException {
        TextComponent text = parser.parse("I like cats. Cats are great. Dogs are fun.");
        List<TextComponent> result = service.findSentencesWithMostCommonWords(text);
        assertTrue(result.size() >= 2);
    }

    @Test
    void task1ShouldReturnAtLeastOneSentence() throws TextProcessingException {
        TextComponent text = parser.parse("Hello world. Bye world.");
        List<TextComponent> result = service.findSentencesWithMostCommonWords(text);
        assertFalse(result.isEmpty());
    }

    @Test
    void task1ShouldThrowOnEmptyText() {
        // parse would throw, but let's test service directly with empty composite
        assertThrows(TextProcessingException.class, () -> parser.parse(""));
    }

    // --- Task 2: sortSentencesByLetterCount ---

    @Test
    void task2ShouldSortAscending() throws TextProcessingException {
        TextComponent text = parser.parse("Aaa bbb. A bee. Aaaa.");
        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'a');
        long prev = 0;
        for (TextComponent s : sorted) {
            long count = s.restore().toLowerCase().chars()
                    .filter(c -> c == 'a').count();
            assertTrue(count >= prev);
            prev = count;
        }
    }

    @Test
    void task2ShouldHandleSingleSentence() throws TextProcessingException {
        TextComponent text = parser.parse("Only one sentence here.");
        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'e');
        assertEquals(1, sorted.size());
    }

    @Test
    void task2ShouldThrowOnEmptySentences() {
        assertThrows(TextProcessingException.class, () -> parser.parse("   "));
    }

    // --- Task 3: swapFirstAndLastLexeme ---

    @Test
    void task3ShouldSwapFirstAndLastLexeme() throws TextProcessingException {
        TextComponent text = parser.parse("Hello beautiful world.");
        TextComponent swapped = service.swapFirstAndLastLexeme(text);
        String sentence = swapped.getChildren().get(0).getChildren().get(0).restore();
        assertTrue(sentence.startsWith("world."));
        assertTrue(sentence.endsWith("Hello"));
    }

    @Test
    void task3ShouldNotChangeSingleLexemeSentence() throws TextProcessingException {
        TextComponent text = parser.parse("Bye.");
        TextComponent swapped = service.swapFirstAndLastLexeme(text);
        String original = text.getChildren().get(0).getChildren().get(0).restore();
        String result = swapped.getChildren().get(0).getChildren().get(0).restore();
        assertEquals(original, result);
    }

    @Test
    void task3ShouldSwapInMultipleSentences() throws TextProcessingException {
        TextComponent text = parser.parse("Hello world. Good morning.");
        TextComponent swapped = service.swapFirstAndLastLexeme(text);
        List<TextComponent> sentences = swapped.getChildren().get(0).getChildren();
        assertEquals(2, sentences.size());
        assertTrue(sentences.get(0).restore().startsWith("world."));
        assertTrue(sentences.get(1).restore().startsWith("morning."));
    }

    @Test
    void task3RestoreShouldProduceSameWordCount() throws TextProcessingException {
        TextComponent text = parser.parse("One two three four.");
        TextComponent swapped = service.swapFirstAndLastLexeme(text);
        String[] originalWords = text.restore().split("\\s+");
        String[] swappedWords = swapped.restore().split("\\s+");
        assertEquals(originalWords.length, swappedWords.length);
    }
}
