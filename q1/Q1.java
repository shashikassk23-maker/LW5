package q1;

class Pet {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String petName) {
        name = petName;
    }

    public String speak() {
        return "I'm your cuddly little pet.";
    }
}

class Dog extends Pet {

    public String speak() {
        return "Woof!";
    }
}

class Cat extends Pet {

    public String speak() {
        return "Meow!";
    }
}

public class Q1 {

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.setName("Rocky");

        Cat cat = new Cat();
        cat.setName("Kitty");

        System.out.println(dog.getName() + " says " + dog.speak());
        System.out.println(cat.getName() + " says " + cat.speak());
    }
}