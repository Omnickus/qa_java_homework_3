package animals.pets;

import animals.AbsAnimals;
import interfaces.Flying;

public class Duck extends AbsAnimals implements Flying {

    public Duck( Integer id, String name, String color, Integer weight, Integer age) {
        super(id, name, color, weight, age);
    }

    public void fly() {
        System.out.println("Я лечу");
    }

}
