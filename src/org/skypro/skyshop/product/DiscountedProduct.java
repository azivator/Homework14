package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private final int basePrice;
    private final int discountPercent;

    public DiscountedProduct(String ProductName, int basePrice, int discountPercent) {
        super(ProductName);
        if (basePrice <= 0 ) {
            throw new IllegalArgumentException("Цена не может бы 0 или меньше");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Скидка не может быть меньше 0% или больше 100%");
        }
        this.basePrice = basePrice;
        this.discountPercent = discountPercent;
    }

    @Override
    public int getPrice() {
        return basePrice * (100 - discountPercent) / 100;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String toString() {
        return getProductName() + ": " + getPrice() + " ( С скидкой в " + discountPercent + "%)";
    }
}
