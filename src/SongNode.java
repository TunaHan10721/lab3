/**
 * SongNode.java
 *
 * Represents a song of a playlist.
 *
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  220446033
 * Your Date:        25.12.2026
 */
public class SongNode {

    String title;
    SongNode prev;
    SongNode next;

    public SongNode(String title) {
        this.title = title;
        this.prev = null;
        this.next = null;
    }
}
