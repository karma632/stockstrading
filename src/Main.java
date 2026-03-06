import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void showMarket(ArrayList<Stock> market) {
        System.out.println("\nAvailable Stocks:");
        for (int i = 0; i < market.size(); i++) {
            Stock s = market.get(i);
            System.out.println((i + 1) + ". " + s.getSymbol() + " - $" + s.getPrice());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Stock> market = new ArrayList<>();
        Portfolio portfolio = new Portfolio();

        market.add(new Stock("AAPL", 180));
        market.add(new Stock("TSLA", 250));
        market.add(new Stock("MSFT", 320));
        market.add(new Stock("GOOG", 2700));

        while (true) {
            System.out.println("\n--- Stock Trading Menu ---");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) {
                System.out.println("Exiting... Goodbye!");
                break;
            }

            switch (choice) {
                case 1:
                    showMarket(market);
                    break;
                case 2:
                    showMarket(market);
                    System.out.print("Enter stock number to buy: ");
                    int stockNum = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();

                    Stock selectedStock = market.get(stockNum - 1);
                    portfolio.buyStock(selectedStock, quantity);
                    break;
                case 3:
                    portfolio.showPortfolio();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }
}