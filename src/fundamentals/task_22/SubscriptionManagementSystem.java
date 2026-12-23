/**
 * Task 03: Cumulative Assessment
 * Difficulty: Advanced
 * Project: Digital Subscription and Licensing Management System
 * Scenario: A software company manages customer subscriptions and software licenses. The system must support
 * different subscription types, calculate subscription charges, and protect sensitive subscription information from
 * unintended modification.
 * Required files
 * Create these four files in fundamentals.task_21:
 * 1. Subscription.java
 * 2. MonthlySubscription.java
 * 3. AnnualSubscription.java
 * 4. SubscriptionManagementSystem.java
 * 1. Subscription.java — Abstract parent class
 * - Private fields: subscription ID, customer name, base price.
 * - Use encapsulation and constructor validation.
 * - Create a static variable to track the total subscriptions.
 * - Declare a final company name.
 * - Declare an abstract method calculateSubscriptionCost().
 * - Implement a concrete method to display subscription details.
 * - Use constructor chaining where appropriate.
 * 2. MonthlySubscription.java
 * - Extend Subscription.
 * - Add subscription duration in months.
 * - Override calculateSubscriptionCost().
 * - Calculate cost using:
 * \[
 * \text{Base Price}\times\text{Duration in Months}
 * \]
 * <p>
 * - Apply a 5% discount for durations of 12 months or more.
 * 3. AnnualSubscription.java
 * - Extend Subscription.
 * - Add subscription duration in years.
 * - Override calculateSubscriptionCost().
 * - Calculate cost using:
 *
 * text{Base Price}\times12\times\text{Duration in Years}
 *
 * <p>
 * - Apply a 15% discount for durations of 2 years or more.
 * 4. SubscriptionManagementSystem.java
 * - Create at least two monthly and two annual subscriptions.
 * - Store them in a Subscription[] array.
 * - Calculate each subscription's final cost using runtime polymorphism.
 * - Calculate total subscription revenue.
 * - Calculate average subscription cost.
 * - Identify the most expensive subscription.
 * - Search for a subscription using its ID.
 * - Display total subscriptions.
 * 5. Immutable configuration class
 * Create one additional class named SubscriptionConfiguration.
 * <p>
 * Requirements:
 * - Declare the class final.
 * - Use private final fields for company name, support email and maximum allowed subscriptions.
 * - Initialize everything through the constructor.
 * - Provide getters only.
 * - Do not provide setters.
 * - Validate all constructor inputs.
 * Constraints
 * - Use arrays, not ArrayList.
 * - Do not duplicate subscription calculation formulas in the main class.
 * - Do not use setters in SubscriptionConfiguration.
 * - Do not expose mutable internal objects.
 * - Validate IDs, prices and subscription durations.
 *
 */

package fundamentals.task_22;

import fundamentals.task_21.AnnualSubscription;
import fundamentals.task_21.MonthlySubscription;
import fundamentals.task_21.Subscription;

public class SubscriptionManagementSystem {

    public static void main(String[] args) {

        // Immutable system configuration
        SubscriptionConfiguration configuration = new SubscriptionConfiguration("TechSolutions", "support" +
                "@techsolutions.com", 100);

        System.out.println(configuration.displayConfiguration());

        // Create subscriptions
        Subscription[] subscriptions = new Subscription[4];

        subscriptions[0] = new MonthlySubscription(101, "Yash Izate", 999, 6);

        subscriptions[1] = new MonthlySubscription(102, "Rahul Sharma", 1499, 12);

        subscriptions[2] = new AnnualSubscription(103, "Priya Sharma", 999, 1);

        subscriptions[3] = new AnnualSubscription(104, "Amit Verma", 1999, 2);

        double totalRevenue = 0;
        double highestCost = Double.NEGATIVE_INFINITY;
        double lowestCost = Double.POSITIVE_INFINITY;

        Subscription mostExpensive = null;
        Subscription leastExpensive = null;

        int validSubscriptions = 0;

        // Display subscription records
        System.out.println("\n========== SUBSCRIPTION RECORDS ==========");

        for (int i = 0; i < subscriptions.length; i++) {

            Subscription subscription = subscriptions[i];

            if (subscription == null) {
                continue;
            }

            System.out.println("\n" + subscription.displaySubscriptionDetails());

            // Runtime polymorphism
            double cost = subscription.calculateSubscriptionCost();

            totalRevenue += cost;
            validSubscriptions++;

            if (cost > highestCost) {
                highestCost = cost;
                mostExpensive = subscription;
            }

            if (cost < lowestCost) {
                lowestCost = cost;
                leastExpensive = subscription;
            }
        }

        // Revenue analysis
        System.out.println("\n========== SUBSCRIPTION REVENUE REPORT ==========");

        System.out.printf("Total Revenue: ₹%.2f%n", totalRevenue);

        if (validSubscriptions > 0) {

            double averageCost = totalRevenue / validSubscriptions;

            System.out.printf("Average Subscription Cost: ₹%.2f%n", averageCost);

            System.out.println("Total Subscriptions: " + validSubscriptions);

            // Most expensive subscription
            System.out.println("\n========== MOST EXPENSIVE SUBSCRIPTION ==========");

            System.out.println(mostExpensive.displaySubscriptionDetails());

            // Least expensive subscription
            System.out.println("\n========== LEAST EXPENSIVE SUBSCRIPTION ==========");

            System.out.println(leastExpensive.displaySubscriptionDetails());

        } else {
            System.out.println("No subscriptions available.");
        }

        // Search subscription
        System.out.println("\n========== SUBSCRIPTION SEARCH ==========");

        int searchId = 103;

        Subscription searchedSubscription = null;

        for (int i = 0; i < subscriptions.length; i++) {

            if (subscriptions[i] != null && subscriptions[i].getSubscriptionId() == searchId) {

                searchedSubscription = subscriptions[i];
                break;
            }
        }

        if (searchedSubscription != null) {

            System.out.println("Subscription Found!");

            System.out.println(searchedSubscription.displaySubscriptionDetails());

        } else {
            System.out.println("Subscription ID " + searchId + " not found.");
        }

        // Static subscription count
        System.out.println("\n========== SYSTEM INFORMATION ==========");

        System.out.println("Company: " + Subscription.getCompanyName());

        System.out.println("Total Created Subscriptions: " + Subscription.getTotalSubscriptions());
    }
}