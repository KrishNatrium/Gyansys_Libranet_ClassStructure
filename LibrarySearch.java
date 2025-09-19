import java.util.List;
import java.util.stream.Collectors;

public class LibrarySearch {
    public static List<LibraryItem> searchByType(List<LibraryItem> items, Class<?> type) {
        return items.stream()
                .filter(item -> type.isInstance(item))
                .collect(Collectors.toList());
    }
}