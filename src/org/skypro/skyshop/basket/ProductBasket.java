package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ProductBasket {

    private final Map<String, List<Product>> products = new HashMap<>();

    /// Добавление продукта в корзину
    public void addProductToBasket(Product product) {
        if (product == null) {
            return;
        }
        String name = product.getProductName();
        if (name == null || name.isBlank()) {
            return;
        }

        /// получаем список по имени или создаём новый
        List<Product> list =
                products.computeIfAbsent(name, k -> new ArrayList<>());
        list.add(product);
    }

    /// Расчёт цены корзины
    public int productBasketPrice() {
        int sum = 0;

        /// перебираем все списки (values), затем каждый продукт внутри списка
        for (List<Product> list : products.values()) {
            if (list == null) {
                continue;
            }
            for (Product p : list) {
                if (p != null) {
                    sum += p.getPrice();
                }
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

        for (List<Product> list : products.values()) {
            if (list == null) {
                continue;
            }
            for (Product p : list) {
                System.out.println(p);
            }
        }

        System.out.println("Итого: " + productBasketPrice());
    }

    /// Проверка наличия конкретного продукта в корзине
    public boolean isProductInBasket(String productName) {
        if (productName == null || productName.isBlank()) {
            return false;
        }

        List<Product> list = products.get(productName);
        return list != null && !list.isEmpty();
    }

    /// Удаление продукта из корзины по имени
    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new ArrayList<>();

        if (name == null || name.isBlank()) {
            return removed;
        }

        List<Product> list = products.remove(name);
        if (list != null) {
            removed.addAll(list);
        }

        return removed;
    }
    public void clearBasket() {
        products.clear();
    }
}