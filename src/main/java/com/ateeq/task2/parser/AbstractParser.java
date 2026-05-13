package com.ateeq.task2.parser;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.exception.TextProcessingException;

public abstract class AbstractParser {

    protected AbstractParser nextParser;

    public void setNextParser(AbstractParser nextParser) {
        this.nextParser = nextParser;
    }

    public abstract TextComponent parse(String text) throws TextProcessingException;
}
