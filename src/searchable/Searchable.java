package searchable;


public interface Searchable {
    String getName(); // Метод для получения имени

    default boolean matches(String keyword) { // Поиск совпадений
        return getName().contains(keyword);
    }
}
