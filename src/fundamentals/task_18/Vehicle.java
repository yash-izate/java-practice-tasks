package fundamentals.task_18;

public abstract class Vehicle {
    private int vehicleId;
    private String brand;
    private String model;
    private double dailyRentalPrice;

    // final company name
    private final String COMPANY_NAME = "Infosys";

    // static variable
    private static int vehicleCount;

    // initialize static variable
    {
        vehicleCount++;
    }

    public Vehicle() {
    }

    public Vehicle(int vehicleId, String brand, String model, double dailyRentalPrice) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.dailyRentalPrice = dailyRentalPrice;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public double getDailyRentalPrice() {
        return dailyRentalPrice;
    }

    public abstract double calculateRentalCost(int days);

    public String displayVehicle() {
        return "Vehicle Id: " + vehicleId + "\n" +
                "Brand: " + brand + "\n" +
                "Model: " + model + "\n" +
                "Rental Cost: " + dailyRentalPrice + "\n";
    }
}