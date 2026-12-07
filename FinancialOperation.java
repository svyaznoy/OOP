import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FinancialOperation {
    // Атрибуты
    private String operationId;
    private double amount;
    private LocalDateTime timestamp;
    private String status;

    // Конструктор
    public FinancialOperation(String operationId, double amount) {
        setOperationId(operationId);
        setAmount(amount);
        this.timestamp = LocalDateTime.now();
        this.status = "CREATED";
    }

    protected void validateString(String value, String errorMessage) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // Метод 1
    public void confirmOperation() {
        this.status = "COMPLETED";
    }

    // Метод 2
    public void cancelOperation(String reason) {
        validateString(reason, "Нужно указать причину отмены");
        if (!"COMPLETED".equals(this.status)) {
            this.status = "CANCELLED (" + reason + ")";
        }
    }

    // Метод 3
    public void applyPenalty(double penaltyAmount) {
        if (penaltyAmount > 0 && this.amount > penaltyAmount) {
            this.amount -= penaltyAmount;
            this.status = "PENALTY_APPLIED";
        }
    }

    // getInfo
    public String getInfo() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return String.format("[Операция] ID: %s | Сумма: %.2f | Дата: %s | Статус: %s",
                operationId, amount, timestamp.format(fmt), status);
    }

    // Геттеры и сеттеры
    public String getOperationId() {
        return operationId;
    }

    public void setOperationId(String operationId) {
        validateString(operationId, "ID операции не может быть пустым");
        this.operationId = operationId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше 0");
        }
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        if (timestamp == null) {
            throw new IllegalArgumentException("Дата не может быть null");
        }
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        validateString(status, "Статус не может быть пустым");
        this.status = status;
    }
}