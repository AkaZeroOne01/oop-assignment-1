package gamestore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. No-argument constructor
        Game defaultGame = new Game();
        System.out.println("=== Default Game (before setters) ===");
        System.out.println("Title: " + defaultGame.getTitle() + ", Price: $" + defaultGame.getPrice()
                + ", Stock: " + defaultGame.getCopiesInStock() + ", Released: " + defaultGame.isReleased());

        // Modify using setters (including validation test)
        defaultGame.setTitle("Fusion Force: Out of Control");
        defaultGame.setPrice(-10.0); // triggers validation
        defaultGame.setPrice(29.99);
        defaultGame.setCopiesInStock(5);
        defaultGame.setReleased(true);

        System.out.println("=== Default Game (after setters) ===");
        System.out.println("Title: " + defaultGame.getTitle() + ", Price: $" + defaultGame.getPrice()
                + ", Stock: " + defaultGame.getCopiesInStock() + ", Released: " + defaultGame.isReleased());

        // 2. Parameterized constructors + Scanner input
        System.out.println("\n=== Create a Player using Scanner ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter starting balance: ");
        double balance = scanner.nextDouble();
        System.out.print("Enter level: ");
        int level = scanner.nextInt();
        System.out.print("Is VIP (true/false): ");
        boolean vip = scanner.nextBoolean();

        Player player1 = new Player(username, balance, level, vip);
        System.out.println("Player created: " + player1.getUsername() + " | Balance: $" + player1.getBalance()
                + " | Level: " + player1.getLevel() + " | VIP: " + player1.isVip());

        // 3. Demonstrate Player methods
        System.out.println("\n=== Player Methods ===");
        double gameCost = defaultGame.calculateDiscountedPrice(10.0);
        System.out.println("Discounted price (10% off): $" + gameCost);
        System.out.println("Can " + player1.getUsername() + " afford it? " + player1.canAfford(gameCost));
        player1.topUpBalance(50.0);

        // 4. Create StoreOrder and demonstrate methods
        System.out.println("\n=== StoreOrder Demo ===");
        StoreOrder order1 = new StoreOrder(101, defaultGame.getTitle(), 2, defaultGame.getPrice(), false);
        System.out.println("Order #" + order1.getOrderId() + " total: $" + order1.calculateTotal());
        System.out.println("Is paid? " + order1.isPaid());
        order1.markAsPaid();
        defaultGame.sellCopy();

        // 5. Array of 3 Game objects + loop
        System.out.println("\n=== Game Catalog (Array & Loop) ===");
        Game game2 = new Game("Starlight Odyssey", 39.99, 10, true);
        Game game3 = new Game("Cyber Drift", 19.99, 3, true);
        Game[] catalog = { defaultGame, game2, game3 };

        for (int i = 0; i < catalog.length; i++) {
            Game g = catalog[i];
            System.out.println((i + 1) + ". " + g.getTitle()
                    + " | $" + g.getPrice()
                    + " | Stock: " + g.getCopiesInStock()
                    + " | Released: " + g.isReleased());
        }

        // 6. Access static method via class name
        System.out.println("\nTotal Game objects created: " + Game.getTotalGamesCreated());

        scanner.close();
    }
}
