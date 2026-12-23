package fundamentals.task_21;

public abstract class Subscription {

    private int subscriptionId;
    private String customerName;
    private double basePrice;

    private static int totalSubscriptions = 0;

    private static final String COMPANY_NAME = "TechSolutions";

    public Subscription(int subscriptionId, String customerName, double basePrice) {

        if (subscriptionId <= 0) {
            throw new IllegalArgumentException("Invalid subscription ID!");
        }

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Invalid customer name!");
        }

        if (!Double.isFinite(basePrice) || basePrice <= 0) {
            throw new IllegalArgumentException("Invalid subscription price!");
        }

        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.basePrice = basePrice;

        totalSubscriptions++;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public static int getTotalSubscriptions() {
        return totalSubscriptions;
    }

    public static String getCompanyName() {
        return COMPANY_NAME;
    }

    public abstract double calculateSubscriptionCost();

    public String displaySubscriptionDetails() {

        return "Subscription ID: " + subscriptionId + "\n" + "Customer Name: " + customerName + "\n" + "Base Monthly " +
                "Price: ₹" + basePrice + "\n" + "Company: " + COMPANY_NAME + "\n";
    }
}