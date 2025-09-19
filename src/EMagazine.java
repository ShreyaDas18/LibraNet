public class EMagazine extends LibraryItem {
    private String issueNumber;

    public EMagazine(int itemId, String title, String author, String issueNumber) {
        super(itemId, title, author);
        this.issueNumber = issueNumber;
    }

    public void archiveIssue() {
        System.out.println("Archiving issue: " + issueNumber + " of " + getTitle());
    }

    @Override
    public void showDetails() {
        System.out.println("E-Magazine: " + getTitle() + " by " + getAuthor() +
                " | Issue: " + issueNumber + " | Available: " + isAvailable());
    }
}
