package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.component.TextComposite;
import com.ateeq.task2.exception.TextProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LexemeParser extends AbstractParser {

    private static final Logger logger = LoggerFactory.getLogger(LexemeParser.class);
    private static final String LEXEME_SPLIT_REGEX = "\\s+";

    @Override
    public TextComponent parse(String text) throws TextProcessingException {
        logger.debug("Parsing sentence into lexemes");
        TextComposite sentence = new TextComposite(TextComponentType.SENTENCE);
        String[] lexemes = text.trim().split(LEXEME_SPLIT_REGEX);
        for (String lexemeText : lexemes) {
            if (!lexemeText.isEmpty()) {
                TextComponent lexeme = nextParser.parse(lexemeText);
                sentence.add(lexeme);
            }
        }
        return sentence;
    }
}
