public class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(int itemId, String title, String author, int issueNumber) {
        super(itemId, title, author);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void archiveIssue() {
        // Archive logic
        System.out.println("Archiving issue #" + issueNumber);
    }
}