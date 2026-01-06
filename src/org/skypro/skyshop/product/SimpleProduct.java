package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private final int Price;

    public SimpleProduct(String ProductName, int price) {
        super(ProductName);
        if (price <= 0 ) {
            throw new IllegalArgumentException("Цена не может бы 0 или меньше");
        }
        this.Price = price;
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
