package ss7_03;

public class PaymentProcessor {

    public void processPayment(PaymentMethod method, double amount) {

        if (method instanceof CODPayable cod) {
            cod.processCOD(amount);
        }

        else if (method instanceof CardPayable card) {
            card.processCreditCard(amount);
        }

        else if (method instanceof EWalletPayable wallet) {
            wallet.processMomo(amount);
        }

    }
}