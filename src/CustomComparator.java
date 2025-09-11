import java.util.Comparator;

class CustomComparator implements Comparator<Searchable> {
    @Override
    public int compare(Searchable o1, Searchable o2) {
        // Сначала сравниваем длину названий
        int lengthComparison = Integer.compare(o1.getName().length(), o2.getName().length());

        // Если длина совпадает, проводим лексическое сравнение строк
        if (lengthComparison == 0) {
            return o1.getName().compareTo(o2.getName()); // Сравниваем сами строки
        }

        return lengthComparison;
    }
}
