package model;

public class Sale {

    private int id;
    private int productId;
    private int quantity;
    private double total;
    private double subtotal;
    private double discount;

    public Sale(int productId, int quantity, double total) {
        this.productId = productId;
        this.quantity = quantity;
        this.total = total;
    }
    public Sale(int productId, int quantity, double subtotal, double discount, double total) {
        this.productId = productId;
        this.quantity = quantity;
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = total;
    }

    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }
}