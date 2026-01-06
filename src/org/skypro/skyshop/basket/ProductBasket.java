package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private Product[] products;
    private int count;

    /// Создание корзины и принимаем её обЪём из Main
    public ProductBasket(int capacity){
        this.products = new Product[capacity];  // Массив с заданной ёмкостью
        this.count = 0;
    }

    /// Добавление продукта в корзину
    public void addProductToBasket(Product product){
        if (count < products.length) {
            products[count] = product;
            count++;
        } else {
            System.out.println("Невозможно добавить продукт");
        }

    }

    /// Подсчёт цены корзины
    public int productBasketPrice(){
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += products[i].getPrice();
        }
        return total;
    }

    ///Подсчёт продуктов в корзине
    public void productBasketInfo(){
        if (count == 0) {
            System.out.println("в корзине пусто");
            return;
        }

            int specialCount = 0;
            for (int i = 0; i < count; i++) {
                System.out.println(products[i]);
                if (products[i].isSpecial()) {
                    specialCount++;
                }
        }
            System.out.println("Итого: " + productBasketPrice());
            System.out.println("Специальных товаров: " + specialCount);
        }
        /// Проверка наличия конкретного продукта в корзине
    public boolean isProductInBasket(String productName) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
    /// Очистка корзины
    public void clearBasket() {
        for (int i = 0; i < count; i++) {
            products[i] = null;
        }
        count = 0;
        System.out.println("Корзина очищена.");
    }
}
