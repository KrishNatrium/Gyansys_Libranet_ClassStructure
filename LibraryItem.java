// Common operations for all library items

import java.util.HashMap;
import java.util.Map;

public abstract class LibraryItem {
    protected int itemId;
    protected String title;
    protected String author;
    protected boolean isAvailable;
    protected Map<Integer, Double> fines = new HashMap<>(); // itemId -> fine

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public boolean borrow(String durationStr) throws IllegalArgumentException {
        if (!isAvailable)
            return false;
        int days = parseDuration(durationStr);
        isAvailable = false;
        fines.put(itemId, calculateFine(days));
        return true;
    }

    public boolean returnItem() {
        if (isAvailable)
            return false;
        isAvailable = true;
        return true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    protected int parseDuration(String durationStr) throws IllegalArgumentException {
        try {
            return Integer.parseInt(durationStr.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid duration format");
        }
    }

    protected double calculateFine(int days) {
        return days * 10.0; // 10 rs/day
    }
}