package model;

public class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    // Default constructor
    public Product() {
    }

    // Constructor WITHOUT id (for inserting)
    public Product(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // Constructor WITH id (for retrieving)
    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }


    @Override
    public String toString() {
        String msg;
        msg = "Product Name: " + name + "\n";
        msg += "Quantity: " + quantity + "\n";
        msg += "Price: " + price + "\n";
        msg += "ID: " + id + "\n";
        return msg;

    }







}
