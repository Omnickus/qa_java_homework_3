import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import animals.AbsAnimals;
import data.AnimalsTypeData;
import data.CommandsData;
import data.ColorData;
import factory.AnimalsFactory;
import tools.NumbersTools;
import dbconnector.PostgeSqlConnector;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Добро пожаловать в супер программу!");

        Scanner scanner = new Scanner(System.in);

        PostgeSqlConnector connection = new PostgeSqlConnector();

        List<AbsAnimals> animals = showAndUpdateDataAnimals();

        try {
            while (true) {
                System.out.println("=====Введите одну из комманд=====");
                System.out.printf("%s" + "\n", String.join(" | ", getEnumCommandNames()));
                String userCommand = scanner.next().toLowerCase().trim().toString();
                boolean isCommandExist = false;
                for (CommandsData command : CommandsData.values()) {
                    if (command.name().toLowerCase().trim().equals(userCommand)) {
                        isCommandExist = true;
                        break;
                    }
                }

                if (!isCommandExist) {
                    System.out.println("Вы ввели неверную команду");
                    continue;
                }

                if (userCommand.equals("exit")) {
                    System.out.println("Вы вышли. Счастливо!");
                    System.exit(0);
                }

                if (userCommand.equals("add") || userCommand.equals("edit")) {
                    String animalID = null;
                    if (userCommand.equals("edit")) {
                        // Получение ID животного от пользователя
                        List<AbsAnimals> get_animals_for_edit = showAndUpdateDataAnimals();
                        while (true) {
                            System.out.printf("Введите ID животного: \n");
                            animalID = scanner.next().toLowerCase().trim();
                            if (animalID.equals("exit")) {
                                System.out.println("Вы вышли. Счастливо!");
                                System.exit(0);
                            }
                            boolean isIntWeight = NumbersTools.isNumber(animalID);
                            if (!isIntWeight) {
                                System.out.printf("Укажите целое число\n");
                                continue;
                            }
                            Boolean animal_is_exist_in_db = false;
                            for (AbsAnimals i : get_animals_for_edit) {
                                if (i.getId().toString().trim().equals(animalID.toString().trim())) {
                                    animal_is_exist_in_db = true;
                                    System.out.printf("Вы выбрали - %s\n", i.toString());
                                    break;
                                }
                            }
                            if (animal_is_exist_in_db == false) {
                                System.out.printf("Животного с таким ID (%s) нет в БД\n", animalID);
                                continue;
                            }
                            break;
                        }
                    }
                    // Установка типа животного
                    String animalType;
                    while (true) {
                        System.out.printf("Введите тип животного: %s\n", String.join(" | ", getEnumAnimalTypeNames()));
                        animalType = scanner.next().toLowerCase().trim();
                        if (animalType.equals("exit")) {
                            System.out.println("Вы вышли. Счастливо!");
                            System.exit(0);
                        }
                        if (!getEnumAnimalTypeNames().contains(animalType)) {
                            System.out.println("Такого животного не существует. Попробуйте ещё раз!");
                            continue;
                        }
                        break;
                    }
                    System.out.printf("Вы выбрали - %s\n", animalType);

                    // Установка имени животного
                    String animalName;
                    while (true) {
                        System.out.println("Введите имя животного");
                        animalName = scanner.next().trim();
                        if (animalName.equals("exit")) {
                            System.out.println("Вы вышли. Счастливо!");
                            System.exit(0);
                        }
                        System.out.printf("Имя животного - %s\n", animalName);
                        break;
                    }

                    // Установка возраста животного
                    String animalAge;
                    while (true) {
                        System.out.println("Введите возраст животного. Целое число.");
                        animalAge = scanner.next().toString().trim();
                        if (animalAge.equals("exit")) {
                            System.out.println("Вы вышли. Счастливо!");
                            System.exit(0);
                        }
                        boolean isIntAge = NumbersTools.isNumber(animalAge);
                        if (!isIntAge) {
                            System.out.printf("Такого возрасты \"%s\" быть не может. Попробуйте ещё раз!\n", animalAge);
                            continue;
                        }
                        break;
                    }
                    System.out.printf("Возраст животного - %s\n", animalAge);

                    // Установка веса животного
                    String animalWeight;
                    while (true) {
                        System.out.println("Введите вес животного. Целое число.");
                        animalWeight = scanner.next().toString().trim();
                        if (animalWeight.equals("exit")) {
                            System.out.println("Вы вышли. Счастливо!");
                            System.exit(0);
                        }
                        boolean isIntWeight = NumbersTools.isNumber(animalWeight);
                        if (!isIntWeight) {
                            System.out.printf("Такого веса \"%s\" быть не может. Попробуйте ещё раз!\n", animalWeight);
                            continue;
                        }
                        break;
                    }
                    System.out.printf("Вес животного - %s\n", animalWeight);

                    // Установка цвета
                    String animalColor;
                    while (true) {
                        System.out.printf("Выберите цвет животного: %s\n",
                                String.join(" | ", getEnumAnimalColorsNames()));
                        animalColor = scanner.next().toLowerCase().trim();
                        if (animalColor.equals("exit")) {
                            System.out.println("Вы вышли. Счастливо!");
                            System.exit(0);
                        }
                        if (!getEnumAnimalColorsNames().contains(animalColor)) {
                            System.out.printf("Такого цвета \"%s\" нет в предложенных вариантах. Попробуйте ещё раз!\n",
                                    animalColor);
                            continue;
                        }
                        break;
                    }
                    System.out.printf("Вы выбрали цвет - %s\n", ColorData.valueOf(animalColor.toUpperCase()).getName());

                    if (userCommand.equals("add")) {
                        // Создаю животного по полученным данным
                        // Добавление животного в список созданных животных
                        String insert_auery = String.format(
                                "INSERT INTO animals (animal_type, name, color, weight, age) VALUES ('%s','%s','%s',%s,%s);",
                                AnimalsTypeData.valueOf(animalType), animalName, animalColor,
                                Integer.parseInt(animalWeight), Integer.parseInt(animalAge));
                        connection.executeInsertOrUpdateOrDelete(insert_auery);
                        System.out.printf("Вы создали новое животное!");
                        animals = showAndUpdateDataAnimals();
                    }
                    if ( userCommand.equals("edit") ) {
                        String insert_auery = String.format(
                                "UPDATE animals set animal_type='%s', name='%s', color='%s', weight=%s, age=%s WHERE id=%s;",
                                AnimalsTypeData.valueOf(animalType), animalName, animalColor,
                                Integer.parseInt(animalWeight), Integer.parseInt(animalAge), Integer.parseInt(animalID));
                        connection.executeInsertOrUpdateOrDelete(insert_auery);
                        animals = showAndUpdateDataAnimals();
                    }
                }

                if (userCommand.matches("^list.*")) {
                    if (animals.size() == 0) {
                        System.out.println("Вы ещё не создали ни одного животного");
                    } else {
                        if (userCommand.equals("list")) {
                            showAndUpdateDataAnimals();
                        }
                        if (userCommand.equals("list_cat")) {
                            showAnimalsByType("cat");
                        }
                        if (userCommand.equals("list_dog")) {
                            showAnimalsByType("dog");
                        }
                        if (userCommand.equals("list_duck")) {
                            showAnimalsByType("duck");
                        }
                    }

                }
            }
        } catch (Exception e) {
            System.out.println("Возникла ошибка: " + e);
        } finally {
            scanner.close();
        }
    }

    public static List<AbsAnimals> showAndUpdateDataAnimals() {
        List<AbsAnimals> list_animals = new ArrayList<>();
        PostgeSqlConnector connection = new PostgeSqlConnector();
        List<Map<String, Object>> list_animals_from_db = connection.executeSelect("SELECT * FROM animals;");
        for (Map<String, Object> animal : list_animals_from_db) {
            // Создаю животного по полученным данным
            AnimalsFactory new_animal = new AnimalsFactory();
            // Создание экземпляра животного
            AbsAnimals create_animal_from_db = new_animal.create(
                    Integer.parseInt(animal.get("id").toString()),
                    AnimalsTypeData.valueOf(animal.get("animal_type").toString()),
                    animal.get("name").toString(),
                    animal.get("color").toString(),
                    Integer.parseInt(animal.get("weight").toString()),
                    Integer.parseInt(animal.get("age").toString()));

            // Добавление животного в список созданных животных
            list_animals.add(create_animal_from_db);
        }
        System.out.println("Список созданных животных:");
        for (AbsAnimals i : list_animals) {
            System.out.println(i.toString());
        }
        return list_animals;
    }

    public static void showAnimalsByType(String animal_type) {
        List<AbsAnimals> list_animals = new ArrayList<>();
        PostgeSqlConnector connection = new PostgeSqlConnector();
        String query = String.format("SELECT * FROM animals WHERE animal_type = '%s';", animal_type);
        List<Map<String, Object>> list_animals_from_db = connection.executeSelect(query);
        for (Map<String, Object> animal : list_animals_from_db) {
            // Создаю животного по полученным данным
            AnimalsFactory new_animal = new AnimalsFactory();
            // Создание экземпляра животного
            AbsAnimals create_animal_from_db = new_animal.create(
                    Integer.parseInt(animal.get("id").toString()),
                    AnimalsTypeData.valueOf(animal.get("animal_type").toString()),
                    animal.get("name").toString(),
                    animal.get("color").toString(),
                    Integer.parseInt(animal.get("weight").toString()),
                    Integer.parseInt(animal.get("age").toString()));

            // Добавление животного в список созданных животных
            list_animals.add(create_animal_from_db);
        }
        System.out.println("Список созданных животных:");
        for (AbsAnimals i : list_animals) {
            System.out.println(i.toString());
        }
    }

    private static List<String> getEnumCommandNames() {
        List<String> commandNames = new ArrayList<>();
        for (CommandsData command : CommandsData.values()) {
            commandNames.add(command.name().toLowerCase());
        }
        return commandNames;
    }

    private static List<String> getEnumAnimalTypeNames() {
        List<String> names = new ArrayList<>();
        for (AnimalsTypeData type : AnimalsTypeData.values()) {
            names.add(type.name().toLowerCase().trim());
        }
        return names;
    }

    private static List<String> getEnumAnimalColorsNames() {
        List<String> names = new ArrayList<>();
        for (ColorData type : ColorData.values()) {
            names.add(type.name().toLowerCase().trim());
        }
        return names;
    }
}
