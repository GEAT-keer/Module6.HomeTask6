public class BankObserver implements Observer {
    @Override
    public void update(double rate) {
        System.out.println("Банк получил новый курс: " + rate);
    }
}
