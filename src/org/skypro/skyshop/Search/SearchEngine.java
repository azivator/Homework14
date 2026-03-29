package org.skypro.skyshop.Search;

import org.skypro.skyshop.Article.Searchable;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SearchEngine {

    private final Set<Searchable> items = new HashSet<>();

    public SearchEngine(int capacity) {
    }

    public void add(Searchable searchable) {
        if (searchable == null) {
            return;
        }
        items.add(searchable);
    }

    /// Поиск продуктов и статей
    public Set<Searchable> search(String query) {
        if (query == null || query.isBlank()) {
            return new TreeSet<>(
                    (o1, o2) -> {
                        int lengthCompare = Integer.compare(o2.getName().length(), o1.getName().length());
                        if (lengthCompare != 0) {
                            return lengthCompare;
                        }
                        return o1.getName().compareTo(o2.getName());
                    }
            );
        }

        return items.stream()
                .filter(item -> item != null && item.getSearchTerm().contains(query))
                .collect(Collectors.toCollection(() ->
                        new TreeSet<>(
                                (o1, o2) -> {
                                    int lengthCompare = Integer.compare(o2.getName().length(), o1.getName().length());
                                    if (lengthCompare != 0) {
                                        return lengthCompare;
                                    }
                                    return o1.getName().compareTo(o2.getName());
                                }
                        )
                ));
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