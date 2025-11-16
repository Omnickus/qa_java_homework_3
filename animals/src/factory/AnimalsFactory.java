package factory;

import animals.AbsAnimals;
import animals.pets.Cat;
import animals.pets.Dog;
import animals.pets.Duck;
import data.AnimalsTypeData;

public class AnimalsFactory {

    // Основной метод с id
    public AbsAnimals create(Integer id, AnimalsTypeData animalsTypeData, String name, String color, Integer weight, Integer age) {
        switch (animalsTypeData) {
            case cat:
                return new Cat(id, name, color, weight, age);
            case dog:
                return new Dog(id, name, color, weight, age);
            case duck:
                return new Duck(id, name, color, weight, age);
        }
        return null;
    }

    public AbsAnimals create(AnimalsTypeData animalsTypeData, String name, String color, Integer weight, Integer age) {
        return create(null, animalsTypeData, name, color, weight, age);
    }
}
