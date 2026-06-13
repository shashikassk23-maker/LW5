package q6;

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

public class Q6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Cat[] cats = new Cat[100];
        Dog[] dogs = new Dog[100];

        int catCount = 0;
        int dogCount = 0;

        int choice;

        do {

            System.out.println("\n1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    Cat cat = new Cat();

                    System.out.print("Enter cat name: ");
                    cat.setName(input.nextLine());

                    System.out.print("Enter coat color: ");
                    cat.setCoatColor(input.nextLine());

                    cats[catCount] = cat;
                    catCount++;

                    break;

                case 2:

                    Dog dog = new Dog();

                    System.out.print("Enter dog name: ");
                    dog.setName(input.nextLine());

                    System.out.print("Enter dog weight: ");
                    dog.setWeight(input.nextDouble());
                    input.nextLine();

                    dogs[dogCount] = dog;
                    dogCount++;

                    break;

                case 3:

                    System.out.print("Enter cat name to remove: ");
                    String catName = input.nextLine();

                    for (int i = 0; i < catCount; i++) {

                        if (cats[i].getName().equalsIgnoreCase(catName)) {

                            for (int j = i; j < catCount - 1; j++) {
                                cats[j] = cats[j + 1];
                            }

                            catCount--;

                            System.out.println("Cat Removed");
                            break;
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter dog name to remove: ");
                    String dogName = input.nextLine();

                    for (int i = 0; i < dogCount; i++) {

                        if (dogs[i].getName().equalsIgnoreCase(dogName)) {

                            for (int j = i; j < dogCount - 1; j++) {
                                dogs[j] = dogs[j + 1];
                            }

                            dogCount--;

                            System.out.println("Dog Removed");
                            break;
                        }
                    }

                    break;

                case 0:

                    System.out.println("Program Ended");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);
    }
}