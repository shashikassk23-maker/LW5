package q4;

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

    private double weight;

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}

class Cat extends Pet {

    private String coatColor;

    public String getCoatColor() {
        return coatColor;
    }

    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }
}

public class Q4 {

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

                System.out.print("Enter coat color: ");
                cat.setCoatColor(input.nextLine());

                pets[count] = cat;

            } else if (type == 'd') {

                Dog dog = new Dog();

                dog.setName(name);

                System.out.print("Enter dog weight: ");
                dog.setWeight(input.nextDouble());
                input.nextLine();

                pets[count] = dog;
            }

            count++;
        }

        System.out.println("\nCats");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Cat) {

                Cat cat = (Cat) pets[i];

                System.out.println(
                        cat.getName() + " - Cat - " + cat.getCoatColor());
            }
        }

        System.out.println("\nDogs");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Dog) {

                Dog dog = (Dog) pets[i];

                System.out.println(
                        dog.getName() + " - Dog - " + dog.getWeight());
            }
        }
    }
}