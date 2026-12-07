public class InternationalTransaction extends Transaction {
    // Атрибуты
    private String sourceCurrency;
    private String targetCurrency;
    private double exchangeRate;
    private String swiftCode;

    // Конструктор
    public InternationalTransaction(String operationId, double amount, String senderAccount,
                                    String receiverAccount, double commissionRate,
                                    String sourceCurrency, String targetCurrency,
                                    double exchangeRate, String swiftCode) {
        super(operationId, amount, senderAccount, receiverAccount, commissionRate);
        setSourceCurrency(sourceCurrency);
        setTargetCurrency(targetCurrency);
        setExchangeRate(exchangeRate);
        setSwiftCode(swiftCode);
    }

    // Метод 1
    public void convertToTargetCurrency() {
        if (!sourceCurrency.equals(targetCurrency)) {
            setAmount(getAmount() * exchangeRate);
            this.sourceCurrency = this.targetCurrency;
            this.exchangeRate = 1.0;
        }
    }

    // Метод 2
    public void updateExchangeRate(double newRate) {
        setExchangeRate(newRate);
    }

    // Метод 3
    public void routeThroughCorrespondentBank(String correspondentSwift, double bankFee) {
        setSwiftCode(correspondentSwift);
        if (bankFee > 0 && getAmount() > bankFee) {
            setAmount(getAmount() - bankFee);
        }
    }

    // getInfo
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Валюта: %s -> %s (курс %.2f) | SWIFT: %s",
                sourceCurrency, targetCurrency, exchangeRate, swiftCode);
    }

    // Геттеры и сеттеры
    public String getSourceCurrency() {
        return sourceCurrency;
    }

    public void setSourceCurrency(String sourceCurrency) {
        validateString(sourceCurrency, "Исходная валюта не может быть пустой");
        this.sourceCurrency = sourceCurrency;
    }

    public String getTargetCurrency() {
        return targetCurrency;
    }

    public void setTargetCurrency(String targetCurrency) {
        validateString(targetCurrency, "Целевая валюта не может быть пустой");
        this.targetCurrency = targetCurrency;
    }

    public double getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(double exchangeRate) {
        if (exchangeRate <= 0) {
            throw new IllegalArgumentException("Курс валют должен быть больше 0");
        }
        this.exchangeRate = exchangeRate;
    }

    public String getSwiftCode() {
        return swiftCode;
    }

    public void setSwiftCode(String swiftCode) {
        validateString(swiftCode, "SWIFT-код не может быть пустым");
        this.swiftCode = swiftCode;
    }
}