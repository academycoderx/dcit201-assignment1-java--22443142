// NAME: APPIAGYEI DAVID 
// ID: 22443142
// QUESTION 2

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return this.company;
    }

    @Override 
    public String getDetails() {
        return "%s | %s".formatted(super.getDetails(), this.company);
    }
}
