package fundamentals.task_19;

import fundamentals.task_18.Vehicle;

public class RentalBooking {
    private int bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private int rentalDurationInDays;
    private boolean bookingStatus;

    public RentalBooking(int bookingId, Customer customer, Vehicle vehicle, int rentalDurationInDays,
                         boolean bookingStatus) {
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
            throw new IllegalArgumentException("Enter valid booking Id!");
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

    double vehicle() {
        Vehicle Vehicle = null;
        double rentalCost = vehicle.calculateRentalCost(rentalDurationInDays);
        if (rentalDurationInDays >= 7) {
            return rentalCost - (rentalCost * 0.10);
        }
        return rentalCost;
    }

    public String displayBookingInvoice() {
        return "\n================== INVOICE ==================\n" + "Booking Id: " + bookingId + "\n" + "Rental " +
                "Duration In Days: " + rentalDurationInDays + "\n" + "Booking Status: " + (bookingStatus? "Successful" : "Unsuccessful") + "\n" +
                "-------------- Customer Details --------------" + "\n" + customer.displayCustomer() +
                "-------------- Vehicle Details ---------------" + "\n" + vehicle.displayVehicle();
    }
}