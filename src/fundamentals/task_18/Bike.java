package fundamentals.task_18;

public class Bike extends Vehicle {
    private int engineCapacity;
    private double helmetChargesPerDay;

    public Bike(int vehicleId, String brand, String model, double dailyRentalPrice, int engineCapacity,
                double helmetChargesPerDay) {
        super(vehicleId, brand, model, dailyRentalPrice);
        this.engineCapacity = engineCapacity;
        this.helmetChargesPerDay = helmetChargesPerDay;
    }

    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Enter valid number of days!");
        }
        return (getDailyRentalPrice() + helmetChargesPerDay) * days;
    }

    @Override
    public String displayVehicle() {
        return super.displayVehicle() + "Engine Capacity: " + engineCapacity + "\n" + "Helmet Charges Per Day: " + helmetChargesPerDay + "\n";
    }
}