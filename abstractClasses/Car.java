package ru.makhmutov.tutorial.abstractClasses;

public abstract class Car extends Vehicle {
    private static final int VIN_LENGTH = 17;

    protected String engine;
    protected String vin;

    protected Car(String vin, String name, int wheels, String engine) {
        super(name, wheels);
        this.engine = engine;
        this.vin = vin;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public String getVin() {
        return vin;
    }

    // Trivial setter, actual VIN has more constraints
    public void setVin(String vin) {
        // Has to be exactly 17 symbols
        // I, O, Q symbols are forbidden since (i), O (o), Q (q) may remind 1, 0, 9
        if (vin.length() == VIN_LENGTH && !vin.contains("I") && !vin.contains("O") && !vin.contains("Q")) {
            this.vin = vin;
        } else {
            System.out.println("Error: VIN-code does satisfy the conditions");
        }
    }

    @Override
    public String toString() {
        return "Car{" + super.toString() +
                ", engine='" + engine + '\'' +
                ", vin='" + vin + '\'' +
                '}';
    }
}
