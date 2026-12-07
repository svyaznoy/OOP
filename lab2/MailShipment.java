public abstract class MailShipment {
    private String trackingNumber;
    private double weightKg;
    private String destination;
    private boolean isDispatched;

    public MailShipment(String trackingNumber, double weightKg, String destination) {
        setTrackingNumber(trackingNumber);
        setWeightKg(weightKg);
        setDestination(destination);
        this.isDispatched = false;
    }

    public abstract double calculateShippingCost();

    public void dispatch() {
        this.isDispatched = true;
    }

    public void applyWeightSurcharge(double extraKg) {
        if (extraKg <= 0) {
            throw new IllegalArgumentException("Дополнительный вес должен быть больше 0");
        }
        this.weightKg += extraKg;
    }

    public String getSummary() {
        return String.format("[%s] Куда: %s | Вес: %.2f кг | Статус: %s | Стоимость: %.2f руб.",
                trackingNumber, destination, weightKg,
                isDispatched ? "Отправлено" : "Ожидает", calculateShippingCost());
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        if (trackingNumber == null || trackingNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Трек-номер не может быть пустым");
        }
        this.trackingNumber = trackingNumber;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным");
        }
        this.weightKg = weightKg;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }
        this.destination = destination;
    }

    public boolean isDispatched() {
        return isDispatched;
    }

    public void setDispatched(boolean dispatched) {
        this.isDispatched = dispatched;
    }
}
