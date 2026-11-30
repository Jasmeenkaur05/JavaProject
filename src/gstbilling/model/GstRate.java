package gstbilling.model;

public class GstRate {

    private int rateId;
    private String rateName;
    private double percentage;

    // Constructor
    public GstRate(int rateId, String rateName, double percentage) {
        this.rateId = rateId;
        this.rateName = rateName;
        this.percentage = percentage;
    }

    // Getters
    public int getRateId() {
        return rateId;
    }

    public String getRateName() {
        return rateName;
    }

    public double getPercentage() {
        return percentage;
    }

    // Setters
    public void setRateName(String rateName) {
        this.rateName = rateName;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    // Display GST details
    @Override
    public String toString() {
        return "Rate ID: " + rateId
                + "\nRate Name: " + rateName
                + "\nGST Percentage: " + percentage + "%";
    }
}

