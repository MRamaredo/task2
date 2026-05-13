package com.ateeq.task2.service;

import com.ateeq.task2.component.TextComponent;
import com.ateeq.task2.component.TextComponentType;
import com.ateeq.task2.component.TextComposite;
import com.ateeq.task2.exception.TextProcessingException;
import com.ateeq.task2.util.TextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TextService {

    private static final Logger logger = LoggerFactory.getLogger(TextService.class);

    public List<TextComponent> findSentencesWithMostCommonWords(TextComponent text) throws TextProcessingException {
        logger.info("Task 1: finding sentences with most common words");
        List<TextComponent> sentences = TextUtil.getSentences(text);
        if (sentences.isEmpty()) {
            throw new TextProcessingException("No sentences found in text");
        }

        List<Set<String>> wordSets = new ArrayList<>();
        for (TextComponent sentence : sentences) {
            Set<String> words = new HashSet<>();
            for (TextComponent lexeme : TextUtil.getLexemes(sentence)) {
                String word = TextUtil.getLexemeWord(lexeme);
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
            wordSets.add(words);
        }

        int maxCount = 0;
        int bestWord = 0;
        Map<String, Integer> wordToCount = new HashMap<>();

        for (Set<String> wordSet : wordSets) {
            for (String word : wordSet) {
                int count = wordToCount.getOrDefault(word, 0) + 1;
                wordToCount.put(word, count);
                if (count > maxCount) {
                    maxCount = count;
                    bestWord = count;
                }
            }
        }

        String commonWord = null;
        for (Map.Entry<String, Integer> entry : wordToCount.entrySet()) {
            if (entry.getValue() == bestWord) {
                commonWord = entry.getKey();
                break;
            }
        }

        List<TextComponent> result = new ArrayList<>();
        if (commonWord != null) {
            for (int i = 0; i < sentences.size(); i++) {
                if (wordSets.get(i).contains(commonWord)) {
                    result.add(sentences.get(i));
                }
            }
        }

        logger.info("Found {} sentences sharing word '{}'", result.size(), commonWord);
        return result;
    }

    public List<TextComponent> sortSentencesByLetterCount(TextComponent text, char letter) throws TextProcessingException {
        logger.info("Task 2: sorting sentences by count of letter '{}'", letter);
        List<TextComponent> sentences = new ArrayList<>(TextUtil.getSentences(text));
        if (sentences.isEmpty()) {
            throw new TextProcessingException("No sentences found in text");
        }

        char lowerLetter = Character.toLowerCase(letter);

        sentences.sort((s1, s2) -> {
            long count1 = countLetterInSentence(s1, lowerLetter);
            long count2 = countLetterInSentence(s2, lowerLetter);
            return Long.compare(count1, count2);
        });

        return sentences;
    }

    private long countLetterInSentence(TextComponent sentence, char letter) {
        long count = 0;
        for (TextComponent lexeme : TextUtil.getLexemes(sentence)) {
            String word = lexeme.restore().toLowerCase();
            for (char c : word.toCharArray()) {
                if (c == letter) {
                    count++;
                }
            }
        }
        return count;
    }

    public TextComponent swapFirstAndLastLexeme(TextComponent text) throws TextProcessingException {
        logger.info("Task 3: swapping first and last lexeme in each sentence");
        TextComposite newText = new TextComposite(TextComponentType.TEXT);

        for (TextComponent paragraph : text.getChildren()) {
            TextComposite newParagraph = new TextComposite(TextComponentType.PARAGRAPH);
            for (TextComponent sentence : paragraph.getChildren()) {
                TextComponent newSentence = swapLexemesInSentence(sentence);
                newParagraph.add(newSentence);
            }
            newText.add(newParagraph);
        }

        return newText;
    }

    private TextComponent swapLexemesInSentence(TextComponent sentence) {
        List<TextComponent> lexemes = new ArrayList<>(TextUtil.getLexemes(sentence));
        if (lexemes.size() < 2) {
            return sentence;
        }

        TextComponent first = lexemes.get(0);
        TextComponent last = lexemes.get(lexemes.size() - 1);
        lexemes.set(0, last);
        lexemes.set(lexemes.size() - 1, first);

        TextComposite newSentence = new TextComposite(TextComponentType.SENTENCE);
        for (TextComponent lexeme : lexemes) {
            newSentence.add(lexeme);
        }
        return newSentence;
    }

    public long countLetters(TextComponent text) {
        logger.info("Counting letters in text");
        return TextUtil.countLetters(text);
    }


    public long countSymbols(TextComponent text) {
        logger.info("Counting symbols in text");
        return TextUtil.countSymbols(text);
    }
}
