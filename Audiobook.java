public class Audiobook extends LibraryItem implements Playable {
    private int durationMinutes;

    public Audiobook(int itemId, String title, String author, int durationMinutes) {
        super(itemId, title, author);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public void play() {
        // Playback logic
        System.out.println("Playing audiobook: " + title);
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}