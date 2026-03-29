package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Collection;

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
        return products.values().stream()
                .filter(list -> list != null)
                .flatMap(Collection::stream)
                .filter(p -> p != null)
                .mapToInt(Product::getPrice)
                .sum();
    }
    /// Подсчёт специальных продуктов в корзине
    private long getSpecialCount() {
        return products.values().stream()
                .filter(list -> list != null)
                .flatMap(Collection::stream)
                .filter(product -> product != null && product.isSpecial())
                .count();
    }

    /// Вывод информации о корзине
    public void productBasketInfo() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        products.values().stream()
                .filter(list -> list != null)
                .flatMap(Collection::stream)
                .forEach(System.out::println);

        System.out.println("Итого: " + productBasketPrice());
        System.out.println("Специальных товаров: " + getSpecialCount());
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