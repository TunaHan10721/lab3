/**
 * Represents the doubly linked list for the music playlist.
 *
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  240446033
 * Your Date:        25.12.2026
 */
public class MusicPlaylist {

    private SongNode head;
    private SongNode tail;
    private SongNode current;

    public MusicPlaylist() {
        head = null;
        tail = null;
        current = null;
    }

    // Add a song to the end of the playlist
    public void addSong(String title) {
        SongNode newNode = new SongNode(title);

        // If playlist is empty
        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
            return;
        }

        // Add after tail
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    // Add a new song after an existing song (from Lab 3 slides)
    public void addSongAfter(String existingTitle, String newTitle) {
        if (head == null) {
            System.out.println("Playlist is empty.");
            return;
        }

        SongNode search = head;
        while (search != null && !search.title.equals(existingTitle)) {
            search = search.next;
        }

        if (search == null) {
            System.out.println("Song not found: " + existingTitle);
            return;
        }

        SongNode newNode = new SongNode(newTitle);
        newNode.prev = search;
        newNode.next = search.next;

        if (search.next != null) {
            search.next.prev = newNode;
        } else {
            tail = newNode;
        }
        search.next = newNode;
    }

    // Remove a song from the playlist
    public void removeSong(String title) {
        if (head == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        SongNode target = head;
        while (target != null && !target.title.equals(title)) {
            target = target.next;
        }

        if (target == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        // Update current if the removed song is currently playing
        if (target == current) {
            if (current.next != null) {
                current = current.next;
            } else {
                current = current.prev;
            }
        }

        // Only one node in playlist
        if (head == tail && target == head) {
            head = null;
            tail = null;
            current = null;
        }
        // Removing head
        else if (target == head) {
            head = head.next;
            head.prev = null;
        }
        // Removing tail
        else if (target == tail) {
            tail = tail.prev;
            tail.next = null;
        }
        // Removing a song in the middle
        else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }

        System.out.println("Removed: " + title);
    }

    // Move to the next song
    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }

    // Move to the previous song
    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }

    // Display the current song
    public void displayCurrentSong() {
        if (current != null) {
            System.out.println("Current Song: " + current.title);
        } else {
            System.out.println("Playlist is empty.");
        }
    }

    // Display all songs
    public void displayPlaylist() {
        SongNode temp = head;
        while (temp != null) {
            System.out.print(temp.title + " <-> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
}
