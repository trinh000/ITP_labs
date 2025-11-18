package ru.makhmutov.tutorial.abstractClasses;

public abstract class Vehicle {
    private static final int MAX_WHEELS = 10;
    private static final int MIN_WHEELS = 1;
    private String name;
    private int wheels;

    protected Vehicle(String name, int wheels) {
        this.name = name;
        this.wheels = wheels;
    }

    public String getName() {
        return name;
    }

    /**
     * This is the setter for Vehicle name
     * @param name name of the Vehicle
     */
    public void setName(String name) {
        if (name.length() > 2 && name.length() < 20) {
            this.name = name;
        } else {
            System.out.println("The name was not assigned");
        }
    }

    public int getWheels() {
        return wheels;
    }

    public void setWheels(int wheels) {
        if (wheels >= MIN_WHEELS && wheels <= MAX_WHEELS) {
            this.wheels = wheels;
        } else {
            System.err.println("Incorrect number of wheels");
        }
    }

    public abstract void drive();


    protected abstract void driveFast();

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                ", wheels=" + wheels +
                '}';
    }
}
