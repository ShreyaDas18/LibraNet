public class Audiobook extends LibraryItem implements Playable {
    private double duration; // in hours

    public Audiobook(int itemId, String title, String author, double duration) {
        super(itemId, title, author);
        this.duration = duration;
    }

    public double getDuration() {
        return duration;
    }

    @Override
    public void play() {
        System.out.println("Playing audiobook: " + getTitle() + " (" + duration + " hrs)");
    }

    @Override
    public void showDetails() {
        System.out.println("Audiobook: " + getTitle() + " by " + getAuthor() +
                " | Duration: " + duration + " hrs | Available: " + isAvailable());
    }
}
