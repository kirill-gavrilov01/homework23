package engine;

import searchable.Searchable;

import java.util.*;

public class SearchEngine {
    private final Set<Searchable> items = new HashSet<>();

    public void addItem(Searchable item) {
        items.add(item);
    }

    public List<Searchable> search(String keyword) {
        List<Searchable> results = new ArrayList<>();
        for (Searchable item : items) {
            if (item.matches(keyword)) {
                results.add(item);
            }
        }
        results.sort(Comparator.comparingInt(this::calculateLength));
        return results;
    }

    private int calculateLength(Searchable searchable) {
        return searchable.getName().length();
    }
}
