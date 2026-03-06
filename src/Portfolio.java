import java.util.ArrayList;
    
public class Portfolio {

    private ArrayList<Holding> holdings = new ArrayList<>();

   
    public void buyStock(Stock stock, int quantity) {

    Holding holding = new Holding(stock, quantity);

    holdings.add(holding);

    System.out.println("Bought " + quantity + " shares of " + stock.getSymbol());

    }

    public void showPortfolio() {

    System.out.println("\nYour Portfolio:");

    for (Holding h : holdings) {

        System.out.println(
            h.getStock().getSymbol() +
            " - " +
            h.getQuantity() +
            " shares"
        );

    }

    }
}
