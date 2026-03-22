/// Java Collections Framework: Set

package org.skypro.skyshop;

import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.Article.Searchable;
import org.skypro.skyshop.Article.Article;
import org.skypro.skyshop.Search.BestResultNotFound;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {

    public static void main(String[] args) {

            System.out.println();

            /// Создание продуктов
            Product moloko = new SimpleProduct("Молоко", 100);
            Product shokolad = new FixPriceProduct("Шоколад");
            Product peljmeni = new FixPriceProduct("Пельмени");
            Product kvas = new DiscountedProduct("Квас", 80, 10);
            Product sirok = new SimpleProduct("Сырок", 15);
            Product pechenki = new DiscountedProduct("Печеньки", 20, 25);

            /// Search engine
            SearchEngine searchEngine = new SearchEngine(20);
            searchEngine.add(moloko);
            searchEngine.add(shokolad);
            searchEngine.add(peljmeni);
            searchEngine.add(kvas);
            searchEngine.add(sirok);
            searchEngine.add(pechenki);

            /// Создание Статьи
            Article article1 = new Article(
                    "Как выбрать молоко",
                    "Обращайте внимание на срок годности, состав и жирность"
            );

            Article article2 = new Article(
                    "Про шоколад",
                    "Хороший шоколад содержит какао-масло, так же чем выше процент какао в шоколаде, тем он более горький"
            );

            /// добавление статей в Search engine
            searchEngine.add(article1);
            searchEngine.add(article2);

            /// Проверяем вывод статей
            System.out.println("Проверяем вывод статей:");
            System.out.println();
            System.out.println(article1);
            System.out.println();
            System.out.println(article2);

            /// Создаём Product basket
            ProductBasket basket = new ProductBasket();

            /// добавляем в корзину продукты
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
            System.out.println("Выводим список продуктов в корзине:");
            basket.productBasketInfo();
            System.out.println();

            /// Проверяем, есть ли в корзине продукт
            System.out.println("Проверяем, есть ли в корзине продукт:");
            System.out.println("Есть ли Шоколад в корзине? -" + basket.isProductInBasket("Шоколад"));
            System.out.println("Есть ли Молоко в корзине? -" + basket.isProductInBasket("Молоко"));
            System.out.println();

            ///  удаление продукта по имени
            System.out.println("Удаляем продукт 'Молоко' из корзины:");
            List<Product> removedMilk = basket.removeProductsByName("Молоко");

            if (removedMilk.isEmpty()) {
                System.out.println("Список пуст");
            } else {
                System.out.println("Удалённые продукты:");
                for (Product p : removedMilk) {
                    System.out.println(p);
                }
            }

            System.out.println();
            System.out.println("Содержимое корзины после удаления:");
            basket.productBasketInfo();
            System.out.println();

            /// Удаление несуществующего продукта
            System.out.println("Удаляем несуществующий продукт 'Рыба':");
            List<Product> removedFish = basket.removeProductsByName("Рыба");

            if (removedFish.isEmpty()) {
                System.out.println("Список пуст");
            } else {
                for (Product p : removedFish) {
                    System.out.println(p);
                }
            }

            System.out.println();
            System.out.println("Содержимое корзины после попытки удаления:");
            basket.productBasketInfo();
            System.out.println();

            /// Очищаем корзину
            System.out.println("Очищаем корзину:");
            basket.clearBasket();
            System.out.println();

            /// Проверяем состояние корзины после очистки
            System.out.println("Проверяем состояние корзины после очистки:");
            basket.productBasketInfo();
            System.out.println();

            /// Проверяем, есть ли в пустой корзине продукт
            System.out.println("Проверяем, есть ли в пустой корзине продукт:");
            System.out.println("Есть ли Шоколад в корзине? -" + basket.isProductInBasket("Шоколад"));
            System.out.println("Есть ли Молоко в корзине? -" + basket.isProductInBasket("Молоко"));
            System.out.println();

            /// проверка Search Engine
            System.out.println("Результаты поиска по слову 'Молоко':");
        Set<Searchable> result1 =
                searchEngine.search("Молоко");

        for (Searchable item : result1) {
            System.out.println(item.getStringRepresentation());
        }
            System.out.println();

            System.out.println("Результаты поиска по слову 'Шоколад':");
        Set<Searchable> result2 =
                searchEngine.search("Шоколад");

        for (Searchable item : result2) {
            System.out.println(item.getStringRepresentation());
        }
            System.out.println();

///  Проверка данных при создании продукта
        try {
            Product incorrectName = new SimpleProduct("   ", 10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        try {
            Product incorrectPrice = new SimpleProduct("Тесто", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        try {
            Product incorrectDiscount = new DiscountedProduct("Тесто", 100, 150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        /// Проверка метода по поиску самого подходящего элемента
        try {
            Searchable best = searchEngine.findBestMatch("Молоко");
            System.out.println("Лучший результат для 'Молоко': " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            Searchable best = searchEngine.findBestMatch("Рыба");
            System.out.println("Лучший результат для 'Рыба': " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

}