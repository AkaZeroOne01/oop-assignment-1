package gamestore;

public class Game {
    private String title;
    private double price;
    private int copiesInStock;
    private boolean released;

    private static int totalGamesCreated = 0;

    // No-argument constructor
    public Game() {
        this.title = "Untitled Game";
        this.price = 0.0;
        this.copiesInStock = 0;
        this.released = false;
        totalGamesCreated++;
    }

    // Parameterized constructor
    public Game(String title, double price, int copiesInStock, boolean released) {
        this.title = title;
        setPrice(price);
        setCopiesInStock(copiesInStock);
        this.released = released;
        totalGamesCreated++;
    }

    // Getters and Setters
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Invalid title. Keeping previous value.");
        }
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative. Setting price to 0.");
            this.price = 0.0;
        }
    }

    public int getCopiesInStock() {
        return this.copiesInStock;
    }

    public void setCopiesInStock(int copiesInStock) {
        if (copiesInStock >= 0) {
            this.copiesInStock = copiesInStock;
        } else {
            System.out.println("Stock cannot be negative. Setting stock to 0.");
            this.copiesInStock = 0;
        }
    }

    public boolean isReleased() {
        return this.released;
    }

    public void setReleased(boolean released) {
        this.released = released;
    }

    // Non-static method returning a value based on attributes
    public double calculateDiscountedPrice(double discountPercent) {
        if (discountPercent > 0 && discountPercent <= 100) {
            return this.price * (1 - discountPercent / 100.0);
        }
        return this.price;
    }

    // Non-static method changing object state
    public void sellCopy() {
        if (this.released && this.copiesInStock > 0) {
            this.copiesInStock--;
            System.out.println("Sold 1 copy of " + this.title + ". Remaining: " + this.copiesInStock);
        } else if (!this.released) {
            System.out.println("Cannot sell " + this.title + ": not released yet.");
        } else {
            System.out.println("Cannot sell " + this.title + ": out of stock.");
        }
    }

    // Static method
    public static int getTotalGamesCreated() {
        return totalGamesCreated;
    }
}
