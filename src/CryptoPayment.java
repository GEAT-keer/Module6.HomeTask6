public class CryptoPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Олпата криптовалютой на сумму: " + amount + " тенге");
    }
}
