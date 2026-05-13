package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.component.TextComposite;
import com.ateeq.task2.exception.TextProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParagraphParser extends AbstractParser {

    private static final Logger logger = LoggerFactory.getLogger(ParagraphParser.class);
    private static final String PARAGRAPH_SPLIT_REGEX = "\\n+";

    @Override
    public TextComponent parse(String text) throws TextProcessingException {
        logger.debug("Parsing text into paragraphs");
        TextComposite textComposite = new TextComposite(TextComponentType.TEXT);
        String[] paragraphs = text.split(PARAGRAPH_SPLIT_REGEX);
        for (String paragraphText : paragraphs) {
            String trimmed = paragraphText.trim();
            if (!trimmed.isEmpty()) {
                TextComponent paragraph = nextParser.parse(trimmed);
                textComposite.add(paragraph);
            }
        }
        return textComposite;
    }
}
