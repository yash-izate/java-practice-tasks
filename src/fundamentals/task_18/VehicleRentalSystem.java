package fundamentals.task_18;

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Vehicle[] vehicle = new Vehicle[4];

        vehicle[0] = new Car(1001, "KIA", "Seltos", 3599, 6, 25.70);
        vehicle[1] = new Car(1002, "TATA", "Seirra", 1599, 5, 23.69);

        vehicle[2] = new Bike(2001, "HayaBusa", "Turbo+", 799, 1250, 11.33);
        vehicle[3] = new Bike(2002, "HondaCity", "XLI+", 349, 250, 9.23);

        //display details
        System.out.println("============== VEHICLE RECORDS ==============");
        for (int i = 0; i < vehicle.length; i++) {
            vehicle[i].displayVehicle();
        }
        System.out.println("=============== RENTAL CHARGES ==============");
        double rentalCharge = 0;
        for (int i = 0; i < vehicle.length; i++) {
            rentalCharge += vehicle[i].calculateRentalCost(10);
        }
    }
}