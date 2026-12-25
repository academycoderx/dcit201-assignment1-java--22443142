// NAME: APPIAGYEI DAVID 
// ID: 22443142
// QUESTION 2

public class Taxi extends Vehicle {

    private boolean hasAircondition;

    public Taxi(String registrationNumber, int capacity, double baseFare, boolean hasAircondition) {
        super(registrationNumber, 4, baseFare);
        this.hasAircondition = hasAircondition;
    }

    @Override
    public double calculateFare(double km) {
        if (this.hasAircondition) {
            return super.calculateFare(km) * 1.20;
        }

        return super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return "%s | A/C: %b".formatted(super.getDetails(), this.hasAircondition);
    }
}
