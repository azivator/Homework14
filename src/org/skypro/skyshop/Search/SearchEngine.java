package org.skypro.skyshop.Search;

import org.skypro.skyshop.Article.Searchable;

public class SearchEngine {

    private final Searchable[] items;

    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
    }

    public void add(Searchable searchable) {
        if (searchable == null) {
            return;
        }

        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = searchable;
                return;
            }
        }

        System.out.println("Невозможно добавить объект в SearchEngine: массив переполнен");
    }

    public Searchable[] search(String query) {
        Searchable[] result = new Searchable[5];

        if (query == null || query.isBlank()) {
            return result;
        }

        int found = 0;

        for (int i = 0; i < items.length; i++) {
            Searchable item = items[i];
            if (item == null) {
                continue;
            }

            if (item.getSearchTerm().contains(query)) {
                result[found++] = item;

                if (found == 5) {
                    break;
                }
            }
        }

        return result;
    }
}