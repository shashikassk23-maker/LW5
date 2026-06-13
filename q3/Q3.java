package q3;

import java.util.Scanner;

class Pet {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String petName) {
        name = petName;
    }
}

class Dog extends Pet {
}

class Cat extends Pet {
}

public class Q3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];

        int count = 0;

        while (true) {

            System.out.print("Enter pet name (STOP to end): ");
            String name = input.nextLine();

            if (name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter pet type (c for cat, d for dog): ");
            char type = input.next().charAt(0);
            input.nextLine();

            if (type == 'c') {

                Cat cat = new Cat();
                cat.setName(name);
                pets[count] = cat;

            } else if (type == 'd') {

                Dog dog = new Dog();
                dog.setName(name);
                pets[count] = dog;
            }

            count++;
        }

        System.out.println("\nCats");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Cat) {
                System.out.println(pets[i].getName());
            }
        }

        System.out.println("\nDogs");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Dog) {
                System.out.println(pets[i].getName());
            }
        }
    }
}