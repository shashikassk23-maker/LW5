package q5;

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

public class Q5 {

    public static void main(String[] args) {

        Pet[] pets = new Pet[5];

        Dog dog1 = new Dog();
        dog1.setName("Rocky");
        dog1.setWeight(20.5);

        Dog dog2 = new Dog();
        dog2.setName("Max");
        dog2.setWeight(15.0);

        Cat cat1 = new Cat();
        cat1.setName("Kitty");
        cat1.setCoatColor("White");

        pets[0] = dog1;
        pets[1] = cat1;
        pets[2] = dog2;

        Dog[] dogs = new Dog[2];

        int dogCount = 0;

        for (int i = 0; i < pets.length; i++) {

            if (pets[i] instanceof Dog) {

                dogs[dogCount] = (Dog) pets[i];
                dogCount++;
            }
        }

        double total = 0;
        double min = dogs[0].getWeight();
        double max = dogs[0].getWeight();

        for (int i = 0; i < dogCount; i++) {

            double weight = dogs[i].getWeight();

            total += weight;

            if (weight < min) {
                min = weight;
            }

            if (weight > max) {
                max = weight;
            }
        }

        double average = total / dogCount;

        System.out.println("Average Weight: " + average);
        System.out.println("Minimum Weight: " + min);
        System.out.println("Maximum Weight: " + max);
    }
}