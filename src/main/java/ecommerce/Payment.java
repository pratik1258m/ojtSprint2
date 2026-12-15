package ecommerce;

public class Payment {

    private String cardNumber;
    private double amount;
    private boolean paid;

    public Payment() {
    }

    public Payment(String cardNumber, double amount, boolean paid) {
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.paid = paid;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
