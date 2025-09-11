package app;

import engine.SearchEngine;
import article.Article;
import engine.Searchable;
import product.Product;

import java.util.Set;
import java.util.SortedSet;

public class Main {
    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine();
        engine.addItem(new Product("Телефон"));
        engine.addItem(new Product("Компьютер"));
        engine.addItem(new Article("Статическая проверка кода"));
        engine.addItem(new Article("Статья о динамических языках программирования"));

        // Получаем отсортированный набор, а не список
        Set<engine.Searchable> result = engine.search("стат");

        // Перебираем результаты и выводим их
        for (Searchable item : result) {
            System.out.println(item.getName());
        }
    }
}