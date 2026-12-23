package fundamentals.task_19;

import fundamentals.task_18.Bike;
import fundamentals.task_18.Car;
import fundamentals.task_18.Vehicle;

public class RentalBookingSystem {
    public static void main(String[] args) {
        Customer customer1 = new Customer(1001, "Yash Izate", "9011201109");
        Customer customer2 = new Customer(1002, "Jonny Lever", "8777101090");

        Vehicle vehicle1 = new Car(1001, "KIA", "Creta", 3599, 6, 25.70);
        Vehicle vehicle2 = new Bike(2001, "HayaBusa", "Turbo+", 799, 1250, 11.33);

        RentalBooking rentalBooking1 = new RentalBooking(991, customer1, vehicle1, 10, true);
        RentalBooking rentalBooking2 = new RentalBooking(992, customer2, vehicle2, 3, false);
        RentalBooking rentalBooking3 = new RentalBooking(993, customer2, vehicle1, 7, true);

        System.out.println("%%%%%%%%%%%%%%%%%%%% BOOKING RECORDS %%%%%%%%%%%%%%%%%%%%");

        System.out.println(rentalBooking1.displayBookingInvoice());
        System.out.println(rentalBooking2.displayBookingInvoice());
        System.out.println(rentalBooking3.displayBookingInvoice());

    }
}