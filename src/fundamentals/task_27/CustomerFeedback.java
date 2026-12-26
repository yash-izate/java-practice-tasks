package fundamentals.task_27;

public class CustomerFeedback {

    private int feedbackId;
    private String customerName;
    private String feedbackMessage;
    private int rating;

    public CustomerFeedback(int feedbackId, String customerName,
                            String feedbackMessage, int rating) {
        setFeedbackId(feedbackId);
        setCustomerName(customerName);
        setFeedbackMessage(feedbackMessage);
        setRating(rating);
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(int feedbackId) {
        if (feedbackId <= 0) {
            throw new IllegalArgumentException("Invalid feedback ID");
        }
        this.feedbackId = feedbackId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Invalid customer name");
        }
        this.customerName = customerName;
    }

    public String getFeedbackMessage() {
        return feedbackMessage;
    }

    public void setFeedbackMessage(String feedbackMessage) {
        if (feedbackMessage == null || feedbackMessage.isBlank()) {
            throw new IllegalArgumentException("Invalid feedback message");
        }
        this.feedbackMessage = feedbackMessage;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = rating;
    }

    public String displayFeedbackDetails() {
        return """
                --------------------------------
                Feedback ID: %d
                Customer Name: %s
                Feedback Message: %s
                Rating: %d
                --------------------------------
                """.formatted(feedbackId, customerName, feedbackMessage, rating);
    }
}