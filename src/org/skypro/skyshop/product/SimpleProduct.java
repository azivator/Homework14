package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private final int Price;

    public SimpleProduct(String ProductName, int Price) {
        super(ProductName);
        this.Price = Price;
    }

    @Override
    public int getPrice() {
        return Price;
    }

    @Override
    public String toString() {
        return getProductName() + ": " + Price;
    }

}
