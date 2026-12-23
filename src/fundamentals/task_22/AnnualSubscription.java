package fundamentals.task_21;

public class AnnualSubscription extends Subscription {

    private int durationInYears;

    private static final double DISCOUNT_RATE = 0.15;

    public AnnualSubscription(int subscriptionId, String customerName, double basePrice, int durationInYears) {

        super(subscriptionId, customerName, basePrice);

        if (durationInYears <= 0) {
            throw new IllegalArgumentException("Invalid subscription duration!");
        }

        this.durationInYears = durationInYears;
    }

    public int getDurationInYears() {
        return durationInYears;
    }

    @Override
    public double calculateSubscriptionCost() {

        double totalCost = getBasePrice() * 12 * durationInYears;

        if (durationInYears >= 2) {
            totalCost -= totalCost * DISCOUNT_RATE;
        }

        return totalCost;
    }

    @Override
    public String displaySubscriptionDetails() {

        return super.displaySubscriptionDetails() + "Subscription Type: Annual\n" + "Duration: " + durationInYears +
                " years\n" + "Final Subscription Cost: ₹" + calculateSubscriptionCost() + "\n";
    }
}