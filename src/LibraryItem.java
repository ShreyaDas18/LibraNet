import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public abstract class LibraryItem {
    private int itemId;
    private String title;
    private String author;
    private boolean available = true;
    private LocalDate borrowedDate;

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public int getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowItem(String borrowDateString) {
        if (!available) {
            System.out.println("Item already borrowed.");
            return;
        }
        try {
            borrowedDate = LocalDate.parse(borrowDateString);
            available = false;
            System.out.println(title + " borrowed successfully on " + borrowedDate);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    public void returnItem(double finePerDay) {
        if (available) {
            System.out.println("Item was not borrowed.");
            return;
        }
        LocalDate returnDate = LocalDate.now();
        long daysLate = java.time.temporal.ChronoUnit.DAYS.between(borrowedDate.plusDays(14), returnDate);
        if (daysLate > 0) {
            double fine = daysLate * finePerDay;
            System.out.println("Returned late. Fine: Rs " + fine);
        } else {
            System.out.println("Returned on time. No fine.");
        }
        available = true;
        borrowedDate = null;
    }

    public abstract void showDetails();
}
