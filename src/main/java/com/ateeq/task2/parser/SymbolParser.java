package com.ateeq.task2.parser;

import com.ateeq.task2.component.Symbol;
import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.component.TextComposite;
import com.ateeq.task2.exception.TextProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SymbolParser extends AbstractParser {

    private static final Logger logger = LoggerFactory.getLogger(SymbolParser.class);

    @Override
    public TextComponent parse(String text) throws TextProcessingException {
        logger.debug("Parsing lexeme into symbols: '{}'", text);
        TextComposite lexeme = new TextComposite(TextComponentType.LEXEME);
        for (char c : text.toCharArray()) {
            lexeme.add(new Symbol(c));
        }
        return lexeme;
    }
}
