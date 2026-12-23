package fundamentals.task_18;

public class Car extends Vehicle {
    private int seatingCapacity;
    private double driverChargesPerDay;

    public Car(int vehicleId, String brand, String model, double rentalPrice, int seatingCapacity,
               double driverChargesPerDay) {
        super(vehicleId, brand, model, rentalPrice);
        this.seatingCapacity = seatingCapacity;
        this.driverChargesPerDay = driverChargesPerDay;
    }

    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Enter valid days!");
        }
        return (driverChargesPerDay + getDailyRentalPrice()) * days;
    }

    @Override
    public String displayVehicle() {
        return super.displayVehicle() + "Seating Capacity: " + seatingCapacity + "\n" + "Driver Chargers Per Day For Car: "
                + driverChargesPerDay + "\n";
    }
}