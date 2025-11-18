package ru.makhmutov.tutorial.abstractClasses;

public class Bus extends Car {
    public Bus(String vin, String name, int wheels, String engine) {
        super(vin, name, wheels, engine);
    }

    @Override
    public void drive() {
        // TODO
    }

    @Override
    protected void driveFast() {
        // TODO
    }
}
