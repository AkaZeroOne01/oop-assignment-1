package gamestore;

public class StoreOrder {
    private int orderId;
    private String gameTitle;
    private int quantity;
    private double unitPrice;
    private boolean paid;

    // No-argument constructor
    public StoreOrder() {
        this.orderId = 0;
        this.gameTitle = "Unknown";
        this.quantity = 1;
        this.unitPrice = 0.0;
        this.paid = false;
    }

    // Parameterized constructor
    public StoreOrder(int orderId, String gameTitle, int quantity, double unitPrice, boolean paid) {
        this.orderId = orderId;
        this.gameTitle = gameTitle;
        setQuantity(quantity);
        setUnitPrice(unitPrice);
        this.paid = paid;
    }

    // Getters and Setters
    public int getOrderId() {
        return this.orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getGameTitle() {
        return this.gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity must be at least 1. Setting to 1.");
            this.quantity = 1;
        }
    }

    public double getUnitPrice() {
        return this.unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice >= 0) {
            this.unitPrice = unitPrice;
        } else {
            this.unitPrice = 0.0;
        }
    }

    public boolean isPaid() {
        return this.paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    // Non-static method returning a value
    public double calculateTotal() {
        return this.quantity * this.unitPrice;
    }

    // Non-static method changing object state
    public void markAsPaid() {
        if (!this.paid) {
            this.paid = true;
            System.out.println("Order #" + this.orderId + " is now paid.");
        } else {
            System.out.println("Order #" + this.orderId + " was already paid.");
        }
    }
}

