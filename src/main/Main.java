package main;

import java.util.Scanner;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class);

    public static void main(String[] args  ) {
        PropertyConfigurator.configure("resources/log4j.properties");

        logger.info("Программа запущена");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите текст для очистки:");
            String inputText = scanner.nextLine();

            logger.debug("Исходный текст: '" + inputText + "'");

            TextCleaner cleaner = new TextCleaner();
            String cleanedText = cleaner.cleanText(inputText);

            logger.debug("Очищенный текст: '" + cleanedText + "'");

            System.out.println("\nРезультаты очистки:");
            System.out.println("Исходный текст: " + inputText);
            System.out.println("Очищенный текст: " + cleanedText);
            System.out.println("Длина исходного текста: " + inputText.length());
            System.out.println("Длина очищенного текста: " + cleanedText.length());

            logger.info("Программа завершена");
        } catch (Exception e) {
            logger.error("Ошибка при выполнении программы " + e.getMessage(),e);
            System.err.println("Произошла ошибка " + e.getMessage());
        }
     }
}