package ru.makhmutov.tutorial.abstractClasses;

public class RacingCar extends Car {
    public RacingCar(String vin, String name, int wheels, String engine) {
        super(vin, name, wheels, engine);
    }

    @Override
    public void drive() {
        System.out.println("The racing car is driving\n");
    }

    @Override
    protected void driveFast() {
        System.out.println("The racing car is driving extreeeeemely fast, almost 300 km/h!!!\n");
    }
}
