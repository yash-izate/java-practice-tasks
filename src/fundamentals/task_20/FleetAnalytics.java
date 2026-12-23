package fundamentals.task_20;

import fundamentals.task_18.Bike;
import fundamentals.task_18.Car;
import fundamentals.task_18.Vehicle;

public class FleetAnalytics {

    public static void main(String[] args) {

        // Create vehicle inventory
        Vehicle[] vehicles = new Vehicle[6];

        vehicles[0] = new Car(1001, "KIA", "Creta", 3599, 6, 25.70);
        vehicles[1] = new Car(1002, "TATA", "Safari", 2599, 7, 30.50);
        vehicles[2] = new Car(1003, "Hyundai", "Verna", 1899, 5, 20.00);

        vehicles[3] = new Bike(2001, "Suzuki", "Hayabusa", 799, 1250, 11.33);
        vehicles[4] = new Bike(2002, "Royal Enfield", "Classic 350", 499, 350, 15.00);
        vehicles[5] = new Bike(2003, "Honda", "Activa 125", 299, 125, 10.00);

        int rentalDays = 5;

        double totalRevenue = 0;
        double highestRentalCost = Double.NEGATIVE_INFINITY;
        double lowestRentalCost = Double.POSITIVE_INFINITY;

        Vehicle highestCostVehicle = null;
        Vehicle lowestCostVehicle = null;

        int carCount = 0;
        int bikeCount = 0;

        System.out.println("=============== VEHICLE INVENTORY ===============");

        // Check empty inventory
        if (vehicles.length == 0) {
            System.out.println("No vehicles available.");
            return;
        }

        // Analyse vehicle inventory
        for (int i = 0; i < vehicles.length; i++) {

            Vehicle vehicle = vehicles[i];

            if (vehicle == null) {
                continue;
            }

            System.out.println("\n" + vehicle.displayVehicle());

            // Runtime polymorphism
            double rentalCost = vehicle.calculateRentalCost(rentalDays);

            System.out.printf("Rental Cost for %d days: ₹%.2f%n", rentalDays, rentalCost);

            totalRevenue += rentalCost;

            // Identify the highest rental cost
            if (rentalCost > highestRentalCost) {
                highestRentalCost = rentalCost;
                highestCostVehicle = vehicle;
            }

            // Identify the lowest rental cost
            if (rentalCost < lowestRentalCost) {
                lowestRentalCost = rentalCost;
                lowestCostVehicle = vehicle;
            }

            // Vehicle classification
            if (vehicle instanceof Car) {
                carCount++;
            } else if (vehicle instanceof Bike) {
                bikeCount++;
            }
        }

        int totalVehicles = carCount + bikeCount;

        if (totalVehicles == 0) {
            System.out.println("No valid vehicles found.");
            return;
        }

        double averageRentalCost = totalRevenue / totalVehicles;

        double carPercentage = (carCount * 100.0) / totalVehicles;
        double bikePercentage = (bikeCount * 100.0) / totalVehicles;

        // Revenue report
        System.out.println("\n=============== RENTAL REVENUE REPORT ===============");

        System.out.println("Total Vehicles: " + totalVehicles);

        System.out.printf("Total Potential Revenue: ₹%.2f%n", totalRevenue);

        System.out.printf("Average Rental Cost: ₹%.2f%n", averageRentalCost);

        // Highest rental cost
        System.out.println("\n=============== HIGHEST RENTAL COST ===============");

        if (highestCostVehicle != null) {
            System.out.println(highestCostVehicle.displayVehicle());
            System.out.printf("Rental Cost: ₹%.2f%n", highestRentalCost);
        }

        // Lowest rental cost
        System.out.println("\n=============== LOWEST RENTAL COST ===============");

        if (lowestCostVehicle != null) {
            System.out.println(lowestCostVehicle.displayVehicle());
            System.out.printf("Rental Cost: ₹%.2f%n", lowestRentalCost);
        }

        // Vehicle classification
        System.out.println("\n=============== VEHICLE CLASSIFICATION ===============");

        System.out.println("Total Cars: " + carCount);
        System.out.printf("Car Percentage: %.2f%%%n", carPercentage);

        System.out.println("Total Bikes: " + bikeCount);
        System.out.printf("Bike Percentage: %.2f%%%n", bikePercentage);

        // Vehicle search
        System.out.println("\n=============== VEHICLE SEARCH ===============");

        int searchId = 1002;

        Vehicle searchedVehicle = null;

        for (Vehicle vehicle : vehicles) {

            if (vehicle != null) {

                // Search by vehicle ID
                // Requires getVehicleId() in Vehicle.java
                if (vehicle.getVehicleId() == searchId) {
                    searchedVehicle = vehicle;
                    break;
                }
            }
        }

        if (searchedVehicle != null) {

            System.out.println("Vehicle Found!");
            System.out.println(searchedVehicle.displayVehicle());

            System.out.printf("Rental Cost for %d days: ₹%.2f%n", rentalDays,
                    searchedVehicle.calculateRentalCost(rentalDays));

        } else {
            System.out.println("Vehicle with ID " + searchId + " not found.");
        }
    }
}