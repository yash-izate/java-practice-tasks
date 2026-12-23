package fundamentals.task_21;

public class MonthlySubscription extends Subscription {

    private int durationInMonths;

    private static final double DISCOUNT_RATE = 0.05;

    public MonthlySubscription(int subscriptionId, String customerName, double basePrice, int durationInMonths) {

        super(subscriptionId, customerName, basePrice);

        if (durationInMonths <= 0) {
            throw new IllegalArgumentException("Invalid subscription duration!");
        }

        this.durationInMonths = durationInMonths;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    @Override
    public double calculateSubscriptionCost() {

        double totalCost = getBasePrice() * durationInMonths;

        if (durationInMonths >= 12) {
            totalCost -= totalCost * DISCOUNT_RATE;
        }

        return totalCost;
    }

    @Override
    public String displaySubscriptionDetails() {

        return super.displaySubscriptionDetails() + "Subscription Type: Monthly\n" + "Duration: " + durationInMonths + " months\n" + "Final Subscription Cost: ₹" + calculateSubscriptionCost() + "\n";
    }
}