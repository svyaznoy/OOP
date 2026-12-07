public class StandardPostalFactory extends PostalFactory {
    private double maxAllowedWeight;
    private String tariffZone;
    private boolean autoStampEnabled;

    public StandardPostalFactory(String branchCode, String operatorName) {
        super(branchCode, operatorName);
        this.maxAllowedWeight = 5.0;
        this.tariffZone = "Внутренняя РФ";
        this.autoStampEnabled = true;
    }

    @Override
    public MailShipment createShipment(String trackingNumber, double weightKg, String destination) {
        if (weightKg > maxAllowedWeight) {
            throw new IllegalArgumentException("Превышен лимит веса для обычного отправления");
        }
        registerOrder();
        return new StandardMail(trackingNumber, weightKg, destination);
    }

    @Override
    public Packaging createPackaging() {
        StandardPackaging pkg = new StandardPackaging();
        if (autoStampEnabled) {
            pkg.applyPostalStamp("Красный приоритетный");
        }
        return pkg;
    }

    public void updateTariffZone(String newZone) {
        this.tariffZone = newZone;
    }

    public void toggleAutoStamp() {
        this.autoStampEnabled = !this.autoStampEnabled;
    }

    public String getStandardFactoryInfo() {
        return "Фабрика стандартных отправлений | Зона: " + tariffZone + " | Лимит: " + maxAllowedWeight + " кг";
    }

    public double getMaxAllowedWeight() {
        return maxAllowedWeight;
    }

    public void setMaxAllowedWeight(double maxAllowedWeight) {
        this.maxAllowedWeight = maxAllowedWeight;
    }

    public String getTariffZone() {
        return tariffZone;
    }

    public void setTariffZone(String tariffZone) {
        this.tariffZone = tariffZone;
    }

    public boolean isAutoStampEnabled() {
        return autoStampEnabled;
    }

    public void setAutoStampEnabled(boolean autoStampEnabled) {
        this.autoStampEnabled = autoStampEnabled;
    }
}
