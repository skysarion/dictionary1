package dictionary.app;

import dictionary.service.DictionaryService;
import dictionary.service.impl.LatinDictionary;
import dictionary.service.impl.NumericDictionary;
import dictionary.model.DictionaryEntry;
import java.io.*;
import java.nio.file.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DictionaryService dict1 = new LatinDictionary();
        DictionaryService dict2 = new NumericDictionary();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Здравствуйте!");
        System.out.print("Введите путь к файлу 1: ");
        String file1 = scanner.nextLine();
        System.out.print("Введите путь к файлу 2: ");
        String file2 = scanner.nextLine();
        //"src/latin.txt" "src/numeric.txt"
        dict1.loadFromFile(file1);
        dict2.loadFromFile(file2);


        DictionaryService current = dict1;

        while (true) {
            System.out.println("\n1. Выбрать словарь (1/2)");
            System.out.println("2. Просмотр словаря");
            System.out.println("3. Добавить");
            System.out.println("4. Найти");
            System.out.println("5. Удалить");
            System.out.println("0. Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("1 - Latin, 2 - Numeric");
                    int type = scanner.nextInt();
                    scanner.nextLine();
                    current = (type == 1) ? dict1 : dict2;
                    break;

                case 2:
                    current.getAll().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Ключ: ");
                    String key = scanner.nextLine();
                    System.out.print("Значение: ");
                    String value = scanner.nextLine();
                    try {
                        current.add(key, value);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Ключ: ");
                    DictionaryEntry found = current.find(scanner.nextLine());
                    System.out.println(found != null ? found : "Не найдено");
                    break;

                case 5:
                    System.out.print("Ключ: ");
                    current.remove(scanner.nextLine());
                    break;

                case 0:
                    dict1.saveToFile(file1);
                    dict2.saveToFile(file2);
                    return;
            }
        }
    }
}