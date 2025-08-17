package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

public class App {

    public static void main(String[] args) {
        Product moloko = new Product("Молоко", 100);
        Product shokolad = new Product("Шоколад", 50);
        Product peljmeni = new Product("Пельмени", 150);
        Product kvas = new Product("Квас", 80);
        Product sirok = new Product("Сырок", 15);
        Product pechenki = new Product("Печеньки", 20);

        ProductBasket basket = new ProductBasket(5);
        basket.addProductToBasket(moloko);
        basket.addProductToBasket(kvas);
        basket.addProductToBasket(peljmeni);
        basket.addProductToBasket(moloko);
        basket.addProductToBasket(sirok);
        basket.addProductToBasket(pechenki);
        System.out.println();


/// проверка продуктов
//        System.out.println(moloko);
//        System.out.println(shokolad);
//        System.out.println(peljmeni);
//        System.out.println(kvas);
//        System.out.println(sirok);
//        System.out.println(pechenki);
//        System.out.println();

        /// Выводим список продуктов в корзине
        basket.productBasketInfo();
        System.out.println();

        /// Проверяем, есть ли в корзине продукт
        System.out.println("Есть ли Шоколад в корзине? " + basket.isProductInBasket("Шоколад"));
        System.out.println("Есть ли Молоко в корзине? " + basket.isProductInBasket("Молоко"));
        System.out.println();

        /// Очищаем корзину
        basket.clearBasket();
        System.out.println();

        /// Проверяем состояние корзины после очистки
        basket.productBasketInfo();
        System.out.println();
        /// Проверяем, есть ли в пустой корзине продукт
        System.out.println("Есть ли Шоколад в корзине? " + basket.isProductInBasket("Шоколад"));
        System.out.println("Есть ли Молоко в корзине? " + basket.isProductInBasket("Молоко"));
        System.out.println();

    }

}