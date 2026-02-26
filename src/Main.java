import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//-- Strategy --
        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("Выберите способ оплаты: ");
        System.out.println("1 - Банковская карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");

        int choice = scanner.nextInt();

        System.out.println("Введите сумму оплаты: ");
        double amount = scanner.nextDouble();

        switch (choice) {
            case 1:
                context.setStrategy(new CardPayment());
                break;
            case 2:
                context.setStrategy(new PayPalPayment());
                break;
            case 3:
                context.setStrategy(new CryptoPayment());
                break;
            default:
                System.out.println("Ошибка выбора!");
                return;
        }

        context.executePayment(amount);

//-- Observer --
        CurrencyExchange exchange = new CurrencyExchange();

        Observer bank = new BankObserver();
        Observer mobile = new MobileAppObserver();
        Observer website = new WebSiteObserver();

        exchange.addObserver(bank);
        exchange.addObserver(mobile);
        exchange.addObserver(website);

        System.out.println("Установка курса: 450");
        exchange.setRate(450);

        System.out.println("\nУдаляем мобильное приложение... \n");
        exchange.removeObserver(mobile);

        System.out.println("Установка курса: 470");
        exchange.setRate(470);
    }
}
