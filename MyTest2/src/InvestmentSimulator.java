import java.util.*;

class Stock {

    String name;
    double price;
    boolean bankrupt = false;

    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void update(Random rand, double marketTrend) {
        if (bankrupt) return;

        double change = (rand.nextDouble() - 0.5) * 0.15;
        price = price * (1 + change + marketTrend);
        if (price < 1) price = 1;
    }
}

public class InvestmentSimulator {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static double money = 20000;
    static Map<String, Integer> portfolio = new HashMap<>();
    static List<Stock> market = new ArrayList<>();
    static double marketTrend = 0;

    public static void main(String[] args) {
        market.add(new Stock("TECH", 120));
        market.add(new Stock("AI", 150));
        market.add(new Stock("AUTO", 80));
        market.add(new Stock("FOOD", 60));
        market.add(new Stock("BIO", 90));

        for (Stock s : market) {
            portfolio.put(s.name, 0);
        }

        System.out.println("=== Java 投資模擬器 ===");
        int day = 1;
        while (day <= 30) {
            System.out.println("\n===== 第 " + day + " 天 =====");
            marketEvent();
            updateMarket();
            showMarket();
            showPortfolio();

            System.out.println("\n1 買股票");
            System.out.println("2 賣股票");
            System.out.println("3 下一天");

            int choice = sc.nextInt();

            if (choice == 1) buy();
            if (choice == 2) sell();
            if (choice == 3) day++;
        }

        System.out.println("\n=== 遊戲結束 ===");
        System.out.println("總資產: $" + totalAssets());
    }

    static void updateMarket() {
        for (Stock s : market) {
            s.update(rand, marketTrend);
        }
    }

    static void showMarket() {
        System.out.println("\n--- 股票市場 ---");

        for (int i = 0; i < market.size(); i++) {
            Stock s = market.get(i);

            if (s.bankrupt)
                System.out.println((i + 1) + " " + s.name + " 破產");
            else
                System.out.printf("%d %s $%.2f\n", i + 1, s.name, s.price);
        }
    }

    static void showPortfolio() {
        System.out.println("\n--- 投資組合 ---");
        System.out.println("現金: $" + money);

        for (Stock s : market) {
            int qty = portfolio.get(s.name);
            double value = qty * s.price;

            System.out.printf("%s : %d 股  (價值 %.2f)\n", s.name, qty, value);
        }

        System.out.println("總資產: $" + totalAssets());
    }

    static double totalAssets() {
        double total = money;

        for (Stock s : market) {
            int qty = portfolio.get(s.name);
            total += qty * s.price;
        }

        return total;
    }

    static void buy() {
        System.out.println("選擇股票:");
        int id = sc.nextInt() - 1;
        Stock s = market.get(id);

        if (s.bankrupt) {
            System.out.println("公司已破產!");
            return;
        }

        System.out.println("買幾股?");
        int qty = sc.nextInt();

        double cost = qty * s.price;

        if (cost > money) {
            System.out.println("資金不足");
            return;
        }

        money -= cost;

        portfolio.put(s.name, portfolio.get(s.name) + qty);

        System.out.println("買入成功");
    }

    static void sell() {
        System.out.println("選擇股票:");
        int id = sc.nextInt() - 1;
        Stock s = market.get(id);

        System.out.println("賣幾股?");
        int qty = sc.nextInt();
        int owned = portfolio.get(s.name);

        if (qty > owned) {
            System.out.println("股票不足");
            return;
        }

        money += qty * s.price;
        portfolio.put(s.name, owned - qty);
        System.out.println("賣出成功");
    }

    static void marketEvent() {
        int event = rand.nextInt(6);

        switch (event) {
            case 0:
                marketTrend = 0.05;
                System.out.println("📈 牛市來臨! 市場上漲");
                break;
            case 1:
                marketTrend = -0.05;
                System.out.println("📉 熊市來臨! 市場下跌");
                break;
            case 2:
                Stock boom = market.get(rand.nextInt(market.size()));
                boom.price *= 1.5;
                System.out.println("🚀 " + boom.name + " 技術突破 股價暴漲");
                break;
            case 3:
                Stock crash = market.get(rand.nextInt(market.size()));
                crash.price *= 0.6;
                System.out.println("⚠️ " + crash.name + " 醜聞 股價暴跌");
                break;
            case 4:
                Stock bankrupt = market.get(rand.nextInt(market.size()));
                bankrupt.bankrupt = true;
                bankrupt.price = 0;
                System.out.println("💀 " + bankrupt.name + " 公司破產!");
                break;
            default:
                System.out.println("市場平穩");
        }
    }
}