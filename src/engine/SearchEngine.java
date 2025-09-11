package engine;

import product.Product;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SearchEngine {
    private final SortedSet<Searchable> items = new TreeSet<>(
            Comparator.comparingInt(Searchable::getNameLength)
                    .thenComparing(Searchable::getName)
    );

    public void addItem(Searchable item) {
        items.add(item);
    }

    public Set<Searchable> search(String keyword) {
        SortedSet<Searchable> results = new TreeSet<>(items.comparator());
        for (Searchable item : items) {
            if (item.matches(keyword)) {
                results.add(item);
            }
        }
        return results;
    }


    public void addItem(Product телефон) {}
}

