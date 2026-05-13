package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.component.TextComposite;
import com.ateeq.task2.exception.TextProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SentenceParser extends AbstractParser {

    private static final Logger logger = LoggerFactory.getLogger(SentenceParser.class);
    private static final String SENTENCE_REGEX = "[^.!?]+[.!?]+";

    @Override
    public TextComponent parse(String text) throws TextProcessingException {
        logger.debug("Parsing paragraph into sentences");
        TextComposite paragraph = new TextComposite(TextComponentType.PARAGRAPH);
        Pattern pattern = Pattern.compile(SENTENCE_REGEX);
        Matcher matcher = pattern.matcher(text.trim());
        while (matcher.find()) {
            String sentenceText = matcher.group().trim();
            if (!sentenceText.isEmpty()) {
                TextComponent sentence = nextParser.parse(sentenceText);
                paragraph.add(sentence);
            }
        }
        return paragraph;
    }
}
