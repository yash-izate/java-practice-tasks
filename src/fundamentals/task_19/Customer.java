package fundamentals.task_19;

public class Customer {
    private int customerId;
    private String customerName;
    private String contactNumber;

    public Customer(int customerId, String customerName, String contactNumber) {
        setCustomerId(customerId);
        setCustomerName(customerName);
        setContactNumber(contactNumber);
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Enter valid Id!");
        }
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Enter Valid Name!");
        }
        this.customerName = customerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.isBlank()) {
            throw new IllegalArgumentException("Enter Valid Contact Number!");
        }
        this.contactNumber = contactNumber;
    }

    public String displayCustomer() {
        return "Customer Id: " + customerId + "\n" + "Customer Name: " + customerName + "\n" + "Contact Number: " + contactNumber + "\n";
    }

}