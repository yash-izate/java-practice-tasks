package fundamentals.task_19;

import fundamentals.task_18.Bike;
import fundamentals.task_18.Car;
import fundamentals.task_18.Vehicle;

public class RentalBookingSystem {

    public static void main(String[] args) {

        // Create customers
        Customer customer1 = new Customer(
                1001, "Yash Izate", "9011201109"
        );

        Customer customer2 = new Customer(
                1002, "Jonny Lever", "8777101090"
        );

        // Create vehicles
        Vehicle vehicle1 = new Car(
                1001, "KIA", "Creta", 3599, 6, 25.70
        );

        Vehicle vehicle2 = new Bike(
                2001, "Suzuki", "Hayabusa", 799, 1250, 11.33
        );

        // Create bookings
        RentalBooking[] bookings = new RentalBooking[3];

        bookings[0] = new RentalBooking(
                991, customer1, vehicle1, 10, true
        );

        bookings[1] = new RentalBooking(
                992, customer2, vehicle2, 3, false
        );

        bookings[2] = new RentalBooking(
                993, customer2, vehicle1, 7, true
        );

        // Display booking invoices
        System.out.println("=============== BOOKING RECORDS ===============");

        double totalRevenueBeforeDiscount = 0;
        double totalDiscount = 0;
        double totalRevenueAfterDiscount = 0;

        int totalBookings = 0;
        int successfulBookings = 0;

        for (int i = 0; i < bookings.length; i++) {

            RentalBooking booking = bookings[i];

            System.out.println(booking.displayBookingInvoice());

            totalBookings++;

            if (booking.isBookingStatus()) {

                successfulBookings++;

                totalRevenueBeforeDiscount +=
                        booking.calculateOriginalRentalCost();

                totalDiscount +=
                        booking.calculateDiscount();

                totalRevenueAfterDiscount +=
                        booking.calculateFinalRentalCost();
            }
        }

        // Display revenue report
        System.out.println("\n=============== REVENUE REPORT ===============");

        System.out.println("Total Bookings: " + totalBookings);

        System.out.println("Successful Bookings: " + successfulBookings);

        System.out.println("Unsuccessful Bookings: "
                + (totalBookings - successfulBookings));

        System.out.printf("Revenue Before Discount: ₹%.2f%n",
                totalRevenueBeforeDiscount);

        System.out.printf("Total Discounts: ₹%.2f%n",
                totalDiscount);

        System.out.printf("Revenue After Discount: ₹%.2f%n",
                totalRevenueAfterDiscount);

        System.out.println("==============================================");
    }
}