public class StandardMail extends MailShipment {
    private String transportType;
    private int estimatedDays;
    private boolean registeredNotice;

    public StandardMail(String trackingNumber, double weightKg, String destination) {
        super(trackingNumber, weightKg, destination);
        this.transportType = "Железнодорожный / Авто";
        this.estimatedDays = 7;
        this.registeredNotice = false;
    }

    @Override
    public double calculateShippingCost() {
        double base = 150.0 + getWeightKg() * 40.0;
        return registeredNotice ? base + 50.0 : base;
    }

    public void enableRegisteredNotice() {
        this.registeredNotice = true;
    }

    public void extendDeliveryEstimate(int extraDays) {
        if (extraDays > 0) {
            this.estimatedDays += extraDays;
        }
    }

    public String getDeliveryDetails() {
        return "Обычное отправление (" + transportType + "), срок: ~" + estimatedDays + " дн.";
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public int getEstimatedDays() {
        return estimatedDays;
    }

    public void setEstimatedDays(int estimatedDays) {
        this.estimatedDays = estimatedDays;
    }

    public boolean isRegisteredNotice() {
        return registeredNotice;
    }

    public void setRegisteredNotice(boolean registeredNotice) {
        this.registeredNotice = registeredNotice;
    }
}
