package week2;

public class VehicleDemo {

    public static void main(String[] args) {

        // Creating objects
        Car car = new Car();
        Bike bike = new Bike();

        System.out.println("Car Details:");
        car.start();
        car.displayType();

        System.out.println();

        System.out.println("Bike Details:");
        bike.start();
        bike.displayType();
    }
}

