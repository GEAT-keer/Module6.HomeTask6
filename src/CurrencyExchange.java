import java.util.ArrayList;
import java.util.List;

public class CurrencyExchange implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private double rate;

    public void setRate(double rate) {
        this.rate = rate;
        notifyObservers();
    }

    public double getRate() {
        return rate;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(rate);
        }
    }

}
