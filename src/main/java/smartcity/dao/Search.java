package smartcity.dao;
import java.util.ArrayList;
import java.util.List;
import smartcity.model.Searchable;
public class Search {
    public static <T extends Searchable> List<T> filter(List<T> items, String word) {
        if (word.isEmpty()) {
            return items;
        }
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (item.matches(word)) {
                result.add(item);
            }
        }
        return result;
    }
}
