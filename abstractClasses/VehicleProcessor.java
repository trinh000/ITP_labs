package ru.makhmutov.tutorial.abstractClasses;

public class VehicleProcessor {

    public static void main(String[] args) {
        Bicycle bicycle = new Bicycle("Merida", 2, true);
        Truck truck = new Truck("4Y1SL65848Z411439", "Kamaz", 10, "740.50",10F);
        Car car = new RacingCar("7X1SL37948V482442", "Lexus", 4, "3.3-liter V6");
        Vehicle[] vehicles = new Vehicle[]{bicycle, truck};

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            vehicle.drive();
        }

        truck.changeEngine();
        System.out.println("New truck's engine is " + truck.getEngine());

        car.driveFast();
        truck.driveFast();
    }
}
