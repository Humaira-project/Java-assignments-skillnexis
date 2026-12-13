package week2;

public class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a self-start button");
    }

    @Override
    void displayType() {
        System.out.println("This is a Bike");
    }
}

