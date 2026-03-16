package ss7_03;

public interface CardPayable extends PaymentMethod {

    void processCreditCard(double amount);

}