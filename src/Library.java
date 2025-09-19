import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<Integer, LibraryItem> items = new HashMap<>();
    private double finePerDay;

    public Library(double finePerDay) {
        this.finePerDay = finePerDay;
    }

    public void addItem(LibraryItem item) {
        items.put(item.getItemId(), item);
    }

    public void borrowItem(int itemId, String date) {
        LibraryItem item = items.get(itemId);
        if (item != null) {
            item.borrowItem(date);
        } else {
            System.out.println("Item not found.");
        }
    }

    public void returnItem(int itemId) {
        LibraryItem item = items.get(itemId);
        if (item != null) {
            item.returnItem(finePerDay);
        } else {
            System.out.println("Item not found.");
        }
    }

    public void searchByType(Class<?> type) {
        for (LibraryItem item : items.values()) {
            if (type.isInstance(item)) {
                item.showDetails();
            }
        }
    }
}
