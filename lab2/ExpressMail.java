public class ExpressMail extends MailShipment {
    private String flightCode;
    private double insuranceValue;
    private boolean courierDoorToDoor;

    public ExpressMail(String trackingNumber, double weightKg, String destination) {
        super(trackingNumber, weightKg, destination);
        this.flightCode = "SU-102";
        this.insuranceValue = 5000.0;
        this.courierDoorToDoor = true;
    }

    @Override
    public double calculateShippingCost() {
        double base = 600.0 + getWeightKg() * 120.0 + (insuranceValue * 0.01);
        return courierDoorToDoor ? base + 250.0 : base;
    }

    public void assignFlight(String newFlightCode) {
        if (newFlightCode != null && !newFlightCode.trim().isEmpty()) {
            this.flightCode = newFlightCode;
        }
    }

    public void increaseInsurance(double additionalAmount) {
        if (additionalAmount > 0) {
            this.insuranceValue += additionalAmount;
        }
    }

    public String getExpressInfo() {
        return "Авиа-экспресс (рейс " + flightCode + "), страховка: " + insuranceValue + " руб.";
    }

    public String getFlightCode() {
        return flightCode;
    }

    public void setFlightCode(String flightCode) {
        this.flightCode = flightCode;
    }

    public double getInsuranceValue() {
        return insuranceValue;
    }

    public void setInsuranceValue(double insuranceValue) {
        this.insuranceValue = insuranceValue;
    }

    public boolean isCourierDoorToDoor() {
        return courierDoorToDoor;
    }

    public void setCourierDoorToDoor(boolean courierDoorToDoor) {
        this.courierDoorToDoor = courierDoorToDoor;
    }
}
