package fundamentals.task_22;

public final class SubscriptionConfiguration {

    private final String companyName;
    private final String supportEmail;
    private final int maximumAllowedSubscriptions;

    public SubscriptionConfiguration(String companyName,
                                     String supportEmail,
                                     int maximumAllowedSubscriptions) {

        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException("Invalid company name!");
        }

        if (supportEmail == null || !supportEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Invalid support email!");
        }

        if (maximumAllowedSubscriptions <= 0) {
            throw new IllegalArgumentException("Invalid subscription limit!");
        }

        this.companyName = companyName;
        this.supportEmail = supportEmail;
        this.maximumAllowedSubscriptions = maximumAllowedSubscriptions;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getSupportEmail() {
        return supportEmail;
    }

    public int getMaximumAllowedSubscriptions() {
        return maximumAllowedSubscriptions;
    }

    public String displayConfiguration() {

        return "========== SYSTEM CONFIGURATION ==========\n"
                + "Company Name: " + companyName + "\n"
                + "Support Email: " + supportEmail + "\n"
                + "Maximum Subscriptions: " + maximumAllowedSubscriptions + "\n"
                + "==========================================";
    }
}