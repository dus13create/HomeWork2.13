package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;
import java.util.HashSet;
import java.util.Set;

public class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // если это один и тот же объект
        if (o == null || getClass() != o.getClass()) return false; // если объект другого типа
        Article article = (Article) o; // приводим к Article
        return title.equals(article.title); // сравниваем только по названию (заголовку)
    }

    @Override
    public int hashCode() {
        return title.hashCode(); // хэш-код только по названию
    }

    @Override
    public String getSearchTerm() {
        return title + " " + text;
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String getName() {
        return title;
    }
    @Override
    public boolean matches(String term) {
        return title.toLowerCase().contains(term.toLowerCase()) ||
                text.toLowerCase().contains(term.toLowerCase());
    }
}

