package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductBasket {

    private final List<Product> products = new ArrayList<>();

    /// Добавление продукта в корзину
    public void addProductToBasket(Product product) {
        if (product == null) {
            return;
        }
        products.add(product);
    }

    /// Подсчёт цены корзины
    public int productBasketPrice() {
        int sum = 0;
        for (Product p : products) {
            if (p != null) {
                sum += p.getPrice();
            }
        }
        return sum;
    }

    /// Вывод информации о корзине
    public void productBasketInfo() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Итого: " + productBasketPrice());
    }

    /// Проверка наличия конкретного продукта в корзине
    public boolean isProductInBasket(String productName) {
        if (productName == null || productName.isBlank()) {
            return false;
        }

        for (Product product : products) {
            if (product != null && product.getProductName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
/// удаление продукта из корзины по имени
    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new ArrayList<>();

        if (name == null || name.isBlank()) {
            return removed;
        }

        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if (p != null && p.getProductName().equalsIgnoreCase(name)) {
                removed.add(p);
                it.remove();
            }
        }

        return removed;
    }

    /// Очистка корзины
    public void clearBasket() {
        products.clear();
        System.out.println("Корзина очищена");
    }
}