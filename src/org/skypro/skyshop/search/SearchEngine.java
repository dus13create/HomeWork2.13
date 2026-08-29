package org.skypro.skyshop.search;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import org.skypro.skyshop.search.Searchable;

public class SearchEngine {
    private final Set<Searchable> items = new HashSet<>();

    public void add(Searchable item) {
        items.add(item);
    }


    public Set<Searchable> search(String term) {
        // Создаём TreeSet с компаратором: сначала по убыванию длины имени, потом по алфавиту
        Set<Searchable> result = new TreeSet<>((a, b) -> {
            int cmp = Integer.compare(b.getName().length(), a.getName().length());
            if (cmp == 0) {
                return a.getName().compareTo(b.getName());
            }
            return cmp;
        });
        for (Searchable item : items) {
            if (item.matches(term)) {
                result.add(item);
            }
        }
        return result;
    }
}