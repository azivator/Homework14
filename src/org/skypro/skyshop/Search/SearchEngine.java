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
    /// Поиск продуктов и статей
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
    /// Поиск самого подходящего результата
    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }

        Searchable best = null;
        int bestCount = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }

            int count = countOccurrences(item.getSearchTerm(), search);
            if (count > bestCount) {
                bestCount = count;
                best = item;
            }
        }

        if (best == null || bestCount == 0) {
            throw new BestResultNotFound(search);
        }

        return best;
    }

    /// Подсчёт сходств
    private int countOccurrences(String str, String substring) {
        if (str == null || substring == null || substring.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;
        int foundIndex = str.indexOf(substring, index);

        while (foundIndex != -1) {
            count++;
            index = foundIndex + substring.length();
            foundIndex = str.indexOf(substring, index);
        }

        return count;
    }
}