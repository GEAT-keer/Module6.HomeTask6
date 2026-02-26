public class WebSiteObserver implements Observer {
    @Override
    public void update(double rate) {
        System.out.println("Сайт показал новый курс: " + rate);
    }
}
