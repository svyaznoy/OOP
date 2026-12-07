public class ExpressPostalFactory extends PostalFactory {
    private String airlinePartner;
    private double priorityFeeMultiplier;
    private boolean vipHandling;

    public ExpressPostalFactory(String branchCode, String operatorName) {
        super(branchCode, operatorName);
        this.airlinePartner = "Aeroflot Cargo";
        this.priorityFeeMultiplier = 1.15;
        this.vipHandling = true;
    }

    @Override
    public MailShipment createShipment(String trackingNumber, double weightKg, String destination) {
        registerOrder();
        ExpressMail mail = new ExpressMail(trackingNumber, weightKg, destination);
        if (vipHandling) {
            mail.increaseInsurance(10000.0);
        }
        return mail;
    }

    @Override
    public Packaging createPackaging() {
        ExpressPackaging pkg = new ExpressPackaging();
        if (vipHandling) {
            pkg.addShockLayer();
        }
        return pkg;
    }

    public void changeAirlinePartner(String partner) {
        this.airlinePartner = partner;
    }

    public void enableVipMode(boolean enabled) {
        this.vipHandling = enabled;
    }

    public String getExpressFactoryInfo() {
        return "Экспресс-фабрика | Партнер: " + airlinePartner + " | VIP: " + vipHandling;
    }

    public String getAirlinePartner() {
        return airlinePartner;
    }

    public void setAirlinePartner(String airlinePartner) {
        this.airlinePartner = airlinePartner;
    }

    public double getPriorityFeeMultiplier() {
        return priorityFeeMultiplier;
    }

    public void setPriorityFeeMultiplier(double priorityFeeMultiplier) {
        this.priorityFeeMultiplier = priorityFeeMultiplier;
    }

    public boolean isVipHandling() {
        return vipHandling;
    }

    public void setVipHandling(boolean vipHandling) {
        this.vipHandling = vipHandling;
    }
}
