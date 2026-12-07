public abstract class PostalFactory {
    private String branchCode;
    private String operatorName;
    private int createdOrdersCount;

    public PostalFactory(String branchCode, String operatorName) {
        this.branchCode = branchCode;
        this.operatorName = operatorName;
        this.createdOrdersCount = 0;
    }

    public abstract MailShipment createShipment(String trackingNumber, double weightKg, String destination);
    public abstract Packaging createPackaging();

    public void registerOrder() {
        this.createdOrdersCount++;
    }

    public void resetCounter() {
        this.createdOrdersCount = 0;
    }

    public String getFactoryStats() {
        return String.format("Отделение: %s | Оператор: %s | Оформлено отправлений: %d",
                branchCode, operatorName, createdOrdersCount);
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public int getCreatedOrdersCount() {
        return createdOrdersCount;
    }

    public void setCreatedOrdersCount(int createdOrdersCount) {
        this.createdOrdersCount = createdOrdersCount;
    }
}
