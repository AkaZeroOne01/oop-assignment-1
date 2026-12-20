package gamestore;

public class Player {
    private String username;
    private double balance;
    private int level;
    private boolean vip;

    // No-argument constructor
    public Player() {
        this.username = "Guest";
        this.balance = 0.0;
        this.level = 1;
        this.vip = false;
    }

    // Parameterized constructor
    public Player(String username, double balance, int level, boolean vip) {
        this.username = username;
        setBalance(balance);
        setLevel(level);
        this.vip = vip;
    }

    // Getters and Setters
    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()) {
            this.username = username;
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative. Setting to 0.");
            this.balance = 0.0;
        }
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        if (level >= 1) {
            this.level = level;
        } else {
            System.out.println("Level must be at least 1. Setting to 1.");
            this.level = 1;
        }
    }

    public boolean isVip() {
        return this.vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    // Non-static method returning a value
    public boolean canAfford(double amount) {
        return this.balance >= amount;
    }

    // Non-static method changing object state
    public void topUpBalance(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(this.username + " topped up $" + amount + ". New balance: $" + this.balance);
        } else {
            System.out.println("Top-up amount must be positive.");
        }
    }
}
