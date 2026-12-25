// NAME: APPIAGYEI DAVID 
// ID: 22443142
// QUESTION 2

public class Vehicle {

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double Rate_per_kilometer = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public double calculateFare(double km) {
        return this.baseFare + Rate_per_kilometer * km;
    }

    public String getDetails() {
        return "Registration num: %s | Capacity: %d".formatted(this.registrationNumber, this.capacity);
    }
}
