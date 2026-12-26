package fundamentals.task_26;

public class CustomerFeedback {
    private int feedbackId;
    private String customerName;
    private String feedbackMessage;
    private int rating;

    public CustomerFeedback(int feedbackId, String customerName, String feedbackMessage, int rating) {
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
            throw new IllegalArgumentException("Enter valid feedback id!");
        }
        this.feedbackId = feedbackId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Enter valid customer name!");
        }
        this.customerName = customerName;
    }

    public String getFeedbackMessage() {
        return feedbackMessage;
    }

    public void setFeedbackMessage(String feedbackMessage) {
        if (feedbackMessage == null || feedbackMessage.isBlank()) {
            throw new IllegalArgumentException("Enter valid feedback message!");
        }
        this.feedbackMessage = feedbackMessage;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Enter valid rating!");
        }
        this.rating = rating;
    }

    public String displayFeedbackDetails() {
        return "\n-------------------------------\n" + "Feedback Id: " + feedbackId + "\n" + "Customer Name: " + customerName + "\n" + "Feedback Message: " + feedbackMessage + "\n" + "Rating: " + rating + "\n" + "---------------------------------\n";
    }
}