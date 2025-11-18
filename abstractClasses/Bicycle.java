package ru.makhmutov.tutorial.abstractClasses;

public class Bicycle extends Vehicle {
    private boolean isMountainBike;

    public Bicycle(String name, int wheels, boolean isMountainBike) {
        super(name, wheels);
        this.isMountainBike = isMountainBike;
    }

    public boolean isMountainBike() {
        return isMountainBike;
    }

    public void setMountainBike(boolean mountainBike) {
        if (isMountainBike != mountainBike) {
            isMountainBike = mountainBike;
        } else {
            System.err.println("Changing of bike type to the same!");
        }
    }

    @Override
    public void drive() {
        System.out.println("The bike is driving slower than other vehicles\n");
    }

    @Override
    protected void driveFast() {
        if (isMountainBike) {
            System.out.println("The mountain bike is driving extreeeeemely fast, " +
                    "but road bike could do it faster!\n");
        } else {
            System.out.println("The road bike is driving extreeeeemely fast\n");
        }
    }

    @Override
    public String toString() {
        return "Bicycle{" + super.toString() +
                ", isMountainBike=" + isMountainBike +
                '}';
    }
}
