package fundamentals.task_19;

import fundamentals.task_18.Vehicle;

public class RentalBooking {

    private int bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private int rentalDurationInDays;
    private boolean bookingStatus;

    private static final double DISCOUNT_RATE = 0.10;

    public RentalBooking(int bookingId, Customer customer, Vehicle vehicle,
                         int rentalDurationInDays, boolean bookingStatus) {

        setBookingId(bookingId);
        setCustomer(customer);
        setVehicle(vehicle);
        setRentalDurationInDays(rentalDurationInDays);
        setBookingStatus(bookingStatus);
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        if (bookingId <= 0) {
            throw new IllegalArgumentException("Enter valid booking ID!");
        }
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Enter valid customer!");
        }
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Enter valid vehicle!");
        }
        this.vehicle = vehicle;
    }

    public int getRentalDurationInDays() {
        return rentalDurationInDays;
    }

    public void setRentalDurationInDays(int rentalDurationInDays) {
        if (rentalDurationInDays <= 0) {
            throw new IllegalArgumentException("Enter valid rental duration!");
        }
        this.rentalDurationInDays = rentalDurationInDays;
    }

    public boolean isBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(boolean bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    // Calculate rental amount before discount
    public double calculateOriginalRentalCost() {

        if (!bookingStatus) {
            return 0;
        }

        return vehicle.calculateRentalCost(rentalDurationInDays);
    }

    // Calculate discount amount
    public double calculateDiscount() {

        double originalCost = calculateOriginalRentalCost();

        if (rentalDurationInDays >= 7) {
            return originalCost * DISCOUNT_RATE;
        }

        return 0;
    }

    // Calculate final rental amount
    public double calculateFinalRentalCost() {

        return calculateOriginalRentalCost() - calculateDiscount();
    }

    // Generate booking invoice
    public String displayBookingInvoice() {

        double originalCost = calculateOriginalRentalCost();
        double discount = calculateDiscount();
        double finalCost = calculateFinalRentalCost();

        return "\n================== RENTAL INVOICE ==================\n"
                + "Booking ID: " + bookingId + "\n"
                + "Booking Status: " + (bookingStatus ? "Successful" : "Unsuccessful") + "\n"
                + "Rental Duration: " + rentalDurationInDays + " days\n"

                + "\n-------------- CUSTOMER DETAILS --------------\n"
                + customer.displayCustomer()

                + "\n-------------- VEHICLE DETAILS --------------\n"
                + vehicle.displayVehicle()

                + "\n-------------- BILLING DETAILS --------------\n"
                + "Original Rental Cost: ₹" + originalCost + "\n"
                + "Discount Amount: ₹" + discount + "\n"
                + "Final Rental Cost: ₹" + finalCost + "\n"
                + "====================================================\n";
    }
}