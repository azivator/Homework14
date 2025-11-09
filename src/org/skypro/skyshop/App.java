package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

public class App {

    public static void main(String[] args) {

        Product moloko = new SimpleProduct("Молоко", 100);
        Product shokolad = new FixPriceProduct("Шоколад");
        Product peljmeni = new FixPriceProduct("Пельмени");
        Product kvas = new DiscountedProduct("Квас", 80,10);
        Product sirok = new SimpleProduct("Сырок", 15);
        Product pechenki = new DiscountedProduct("Печеньки", 20,25);

        ProductBasket basket = new ProductBasket(5);
        basket.addProductToBasket(moloko);
        basket.addProductToBasket(kvas);
        basket.addProductToBasket(peljmeni);
        basket.addProductToBasket(moloko);
//        basket.addProductToBasket(sirok);
        basket.addProductToBasket(pechenki);
        System.out.println();


///// проверка продуктов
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