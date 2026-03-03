package model;

import java.io.Serializable;

public class InvoiceItem implements Serializable {
    private String productName;
    private double price;
    private int quantity;

    public InvoiceItem(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotal() {
        return price * quantity;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
}
