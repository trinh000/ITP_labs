package ru.makhmutov.tutorial.abstractClasses;

public class Truck extends Car {
    private static final float MIN_TRAILER_LENGTH = 1.5F;
    private static final float MAX_TRAILER_LENGTH = 10F;
    private float trailerLength;

    public Truck(String vin, String name, int wheels, String engine, float trailerLength) {
        super(vin, name, wheels, engine);
        this.trailerLength = trailerLength;
    }

    public float getTrailerLength() {
        return trailerLength;
    }

    public void setTrailerLength(float trailerLength) {
        if (trailerLength >= MIN_TRAILER_LENGTH && trailerLength <= MAX_TRAILER_LENGTH) {
            this.trailerLength = trailerLength;
        } else {
            System.err.println("Impossible trailer length!");
        }
    }

    public void changeEngine() {
        engine = "Turbo V12";
    }

    @Override
    public void drive() {
        System.out.println(this.getName() + " is driving in the dust\n");
    }

    @Override
    protected void driveFast() {
        System.out.println("The truck is driving extreeeeemely fast, almost 100 km/h\n");
    }

    @Override
    public String toString() {
        return "Truck{" + super.toString() +
                ", trailerLength=" + trailerLength +
                '}';
    }
}
