package app;

import engine.SearchEngine;
import article.Article;
import product.Product;
import searchable.Searchable;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine();
        engine.addItem(new Product("Телефон"));
        engine.addItem(new Product("Компьютер"));
        engine.addItem(new Article("Статическая проверка кода"));
        engine.addItem(new Article("Статья о динамических языках программирования"));

        List<Searchable> result = engine.search("стат");
        for (Searchable item : result) {
            System.out.println(item.getName());
        }
    }
}
