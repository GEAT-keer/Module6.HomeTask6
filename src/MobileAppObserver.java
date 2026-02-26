public class MobileAppObserver implements Observer {
    @Override
    public void update(double rate) {
        System.out.println("Мобильное приложение обновило курс:  " + rate);
    }
}
