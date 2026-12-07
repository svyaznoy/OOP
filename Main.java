public class Main {
    public static void main(String[] args) {
        FinancialOperation op = new FinancialOperation("OP-101", 5000.0);
        op.applyPenalty(200.0); //метод штрафа
        op.confirmOperation(); //метод статус

        Transaction tx = new Transaction("TX-202", 10000.0, "408178100001", "408178100099", 0.05); //счет отправителя счет получателя
        tx.applyCommissionDiscount(50.0); //скидка на комиссию
        tx.deductCommission();
        tx.confirmOperation();

        InternationalTransaction intlTx = new InternationalTransaction(
                "INTL-303", 1000.0, "RU123456789", "DE987654321",
                0.02, "USD", "EUR", 0.90, "DEUTDEFF"
        );
        intlTx.routeThroughCorrespondentBank("COBADEFF", 20.0);
        intlTx.updateExchangeRate(0.95);
        intlTx.convertToTargetCurrency();
        intlTx.confirmOperation();

        // Полиморфизм
        FinancialOperation[] operations = { op, tx, intlTx };

        System.out.println("Итоговый список операций:");
        for (FinancialOperation item : operations) {
            System.out.println(item.getInfo());
        }
    }
}