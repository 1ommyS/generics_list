package homeworkExample;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Transaction {
    enum TransactionStatus {
        SUCCESS,
        WAITING,
        FAILED;
    }

    private String transactionId;
    private BigDecimal amount;
    private LocalDate date;
    private TransactionStatus status;

    public Transaction(String transactionId, BigDecimal amount, LocalDate date, TransactionStatus status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public void applyFee() {
        /*
        0.1+0.2
        0.30000000000000004
         */

        if (status != TransactionStatus.SUCCESS) return;

        amount = amount.multiply(new BigDecimal("0.9")).setScale(2, RoundingMode.HALF_UP);
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                ", status=" + status +
                '}';
    }

    public String toCsv() {
        return transactionId + ";" + amount + ";" + date + ";" + status + "\n";
    }
}
