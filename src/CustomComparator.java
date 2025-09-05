import java.util.Collection;
import java.util.Comparator;

class CustomComparator implements Comparator<Searchable> {
    @Override
    public int compare(Searchable o1, Searchable o2) {
        // Сначала сравниваем длину названий
        int lengthComparison = Integer.compare(o2.getName().length(), o1.getName().length());

        // Если длина совпадает, производим лексическое сравнение строк
        if (lengthComparison == 0) {
            return o1.getName().compareTo(o2.getName());
        }

        return lengthComparison;
    }
}
