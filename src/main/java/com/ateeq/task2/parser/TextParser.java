package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.exception.TextProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextParser extends AbstractParser {

    private static final Logger logger = LoggerFactory.getLogger(TextParser.class);

    public TextParser() {
        ParagraphParser paragraphParser = new ParagraphParser();
        SentenceParser sentenceParser = new SentenceParser();
        LexemeParser lexemeParser = new LexemeParser();
        SymbolParser symbolParser = new SymbolParser();

        paragraphParser.setNextParser(sentenceParser);
        sentenceParser.setNextParser(lexemeParser);
        lexemeParser.setNextParser(symbolParser);

        this.nextParser = paragraphParser;
    }

    public TextComponent parseFile(String resourceFileName) throws TextProcessingException {
        logger.info("Reading file: {}", resourceFileName);
        try {
            URL url = getClass().getClassLoader().getResource(resourceFileName);
            if (url == null) {
                throw new TextProcessingException("File not found in resources: " + resourceFileName);
            }
            String content = Files.readString(Path.of(url.toURI()));
            return parse(content);
        } catch (IOException | URISyntaxException e) {
            throw new TextProcessingException("Failed to read file: " + resourceFileName, e);
        }
    }

    @Override
    public TextComponent parse(String text) throws TextProcessingException {
        if (text == null || text.isBlank()) {
            throw new TextProcessingException("Input text is null or blank");
        }
        logger.info("Starting text parsing");
        return nextParser.parse(text);
    }
}
