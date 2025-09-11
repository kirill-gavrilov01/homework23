import java.util.*;

// Интерфейс Searchable определяет методы для поиска по названию
interface Searchable {
    String getName(); // Возвращаем название элемента
}

// Статья реализует интерфейс Searchable
class Article implements Searchable {
    private String name;

    public Article(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}

// Поисковая система
public class SearchEngine {
    private final Set<Article> items = new HashSet<>();

    // Добавляем статью в индекс
    public void addItem(Searchable item) {
        if (item instanceof Article article) { // Проверяем тип и добавляем
            items.add(article);
        }
    }

    // Выполняем поиск по ключевому слову
    public List<Article> search(String keyword) {
        List<Article> result = new ArrayList<>(); // Используем список для хранения результата
        for (Article item : items) {
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())) { // Игнорируем регистр символов
                result.add(item); // Добавляем подходящую статью в результат
            }
        }
        Collections.sort(result, Comparator.comparing(Article::getName)); // Сортируем по алфавиту
        return result;
    }
}
