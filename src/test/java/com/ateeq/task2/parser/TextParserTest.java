package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.exception.TextProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextParserTest {

    private TextParser parser;

    @BeforeEach
    void setUp() {
        parser = new TextParser();
    }

    @Test
    void parseShouldReturnTextCompositeType() throws TextProcessingException {
        TextComponent result = parser.parse("Hello world. Bye.");
        assertEquals(TextComponentType.TEXT, result.getType());
    }

    @Test
    void parseShouldCreateOneParagraphFromOneLine() throws TextProcessingException {
        TextComponent result = parser.parse("Hello world. Bye.");
        assertEquals(1, result.getChildren().size());
    }

    @Test
    void parseShouldCreateTwoParagraphsFromTwoLines() throws TextProcessingException {
        TextComponent result = parser.parse("Hello world.\nBye.");
        assertEquals(2, result.getChildren().size());
    }

    @Test
    void parseShouldCreateTwoSentencesInParagraph() throws TextProcessingException {
        TextComponent result = parser.parse("Hello world. Bye.");
        TextComponent paragraph = result.getChildren().get(0);
        assertEquals(2, paragraph.getChildren().size());
    }

    @Test
    void parseShouldSplitSentenceIntoLexemes() throws TextProcessingException {
        TextComponent result = parser.parse("Hello world.");
        TextComponent paragraph = result.getChildren().get(0);
        TextComponent sentence = paragraph.getChildren().get(0);
        assertEquals(2, sentence.getChildren().size());
    }

    @Test
    void parseShouldSplitLexemeIntoSymbols() throws TextProcessingException {
        TextComponent result = parser.parse("Hi.");
        TextComponent paragraph = result.getChildren().get(0);
        TextComponent sentence = paragraph.getChildren().get(0);
        TextComponent lexeme = sentence.getChildren().get(0);
        assertEquals(TextComponentType.LEXEME, lexeme.getType());
        assertEquals(3, lexeme.getChildren().size()); // H, i, .
    }

    @Test
    void restoreShouldMatchOriginalStructure() throws TextProcessingException {
        String input = "Hello world. Bye.";
        TextComponent result = parser.parse(input);
        assertEquals(input, result.restore());
    }

    @Test
    void parseShouldThrowOnNullInput() {
        assertThrows(TextProcessingException.class, () -> parser.parse(null));
    }

    @Test
    void parseShouldThrowOnBlankInput() {
        assertThrows(TextProcessingException.class, () -> parser.parse("   "));
    }
}
