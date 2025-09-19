public class LibraNet {
    public static void main(String[] args) {
        Library library = new Library(10); // fine Rs 10/day late

        Book book1 = new Book(1, "Effective Java", "Joshua Bloch", 416);
        Audiobook audio1 = new Audiobook(2, "Atomic Habits", "James Clear", 5.5);
        EMagazine emag1 = new EMagazine(3, "Tech Today", "Tech Media", "Issue-45");

        library.addItem(book1);
        library.addItem(audio1);
        library.addItem(emag1);

        library.borrowItem(1, "2025-09-10"); // borrow book
        library.returnItem(1); // return book (will calculate fine)

        audio1.play();
        emag1.archiveIssue();

        System.out.println("\nSearch for Books:");
        library.searchByType(Book.class);
    }
}
