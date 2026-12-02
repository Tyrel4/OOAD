import java.math.*;

class BankTransaction {

    private String transactionId;
    private String transactionType;
    private BigDecimal amount;

    public BankTransaction(String id, String type,
                           BigDecimal amount) {
        this.transactionId = id;
        this.transactionType = type;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
