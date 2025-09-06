package engine;

// Класс Searchable должен иметь метод getNameLength():
public interface Searchable {
    boolean matches(String keyword);
    String getName();
    default int getNameLength() {
        return getName().length();
    }
}
