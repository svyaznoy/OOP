public class Transaction extends FinancialOperation {
    // Атрибуты
    private String senderAccount;
    private String receiverAccount;
    private double commissionRate;

    // Конструктор
    public Transaction(String operationId, double amount, String senderAccount,
                       String receiverAccount, double commissionRate) {
        super(operationId, amount);
        setSenderAccount(senderAccount);
        setReceiverAccount(receiverAccount);
        setCommissionRate(commissionRate);
    }

    // Метод 1
    public void deductCommission() {
        double commission = getAmount() * commissionRate;
        setAmount(getAmount() - commission);
    }

    // Метод 2
    public void applyCommissionDiscount(double discountPercent) {
        if (discountPercent > 0 && discountPercent <= 100) {
            this.commissionRate = this.commissionRate * (1 - discountPercent / 100.0);
        }
    }

    // Метод 3
    public void redirectReceiver(String newReceiverAccount) {
        setReceiverAccount(newReceiverAccount);
    }

    // getInfo
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Счета: %s -> %s | Комиссия: %.1f%%",
                senderAccount, receiverAccount, commissionRate * 100);
    }

    // Геттеры и сеттеры
    public String getSenderAccount() {
        return senderAccount;
    }

    public void setSenderAccount(String senderAccount) {
        validateString(senderAccount, "Счет отправителя не может быть пустым");
        if (senderAccount.equals(this.receiverAccount)) {
            throw new IllegalArgumentException("Нельзя перевести деньги самому себе");
        }
        this.senderAccount = senderAccount;
    }

    public String getReceiverAccount() {
        return receiverAccount;
    }

    public void setReceiverAccount(String receiverAccount) {
        validateString(receiverAccount, "Счет получателя не может быть пустым");
        if (receiverAccount.equals(this.senderAccount)) {
            throw new IllegalArgumentException("Нельзя перевести деньги самому себе");
        }
        this.receiverAccount = receiverAccount;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        if (commissionRate < 0 || commissionRate >= 1) {
            throw new IllegalArgumentException("Комиссия должна быть от 0 до 1");
        }
        this.commissionRate = commissionRate;
    }
}