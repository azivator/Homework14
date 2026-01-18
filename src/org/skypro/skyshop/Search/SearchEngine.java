package org.skypro.skyshop.Search;

import org.skypro.skyshop.Article.Searchable;
import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    private final List<Searchable> items = new ArrayList<>();

    public SearchEngine(int capacity) {
    }

    public void add(Searchable searchable) {
        if (searchable == null) {
            return;
        }
        items.add(searchable);
    }

    /// Поиск продуктов и статей
    public List<Searchable> search(String query) {
        List<Searchable> result = new ArrayList<>();

        if (query == null || query.isBlank()) {
            return result;
        }

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            if (item.getSearchTerm().contains(query)) {
                result.add(item);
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