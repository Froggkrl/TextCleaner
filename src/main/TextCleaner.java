package main;

import org.apache.log4j.Logger;

public class TextCleaner {
    private static final Logger logger = Logger.getLogger(TextCleaner.class);

    public String cleanText(String text) {
        logger.debug("Начало очистки текста");

        if (text == null) {
            logger.warn("Получен nul текст");
            return "";
        }

        if (text.isEmpty()) {
            logger.debug("Текст пустой");
            return text;
        }
        String result = text;
        // Удаление лишних пробелов в начале и в конце
        result = result.trim();
        logger.debug("После trim()" + result);

        // Замена множественных пробелов одним
        result = result.replaceAll("\\s+","");
        logger.debug("После замены множественных пробелов: "+ result);

        // Удаление знаков препинания
        result = result.replaceAll("[^а-яА-Яa-zA-Z0-9\\s ,]","");
        logger.debug("Текст после удаления знаков препинания: " + result);

        // Дополнительная очистка от оставшихся символов
       // result = result.replaceAll("[^\\p{L}\\p{N}\\s]","");
        logger.debug("Финальная очистка: " + result);

        logger.info("Очистка текста завршена. Исходная длина: " + text.length() + ", конечный текст:" + result.length());

        return result;
    }
}