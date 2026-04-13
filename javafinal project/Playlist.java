import java.util.Random;

class Playlist {
    private Song[] songs;
    private int count;

    // Constructor
    public Playlist(int size) {
        songs = new Song[size];
        count = 0;
    }

    // Add song to playlist
    public void addSong(Song s) {
        if (count < songs.length) {
            songs[count] = s;
            count++;
            System.out.println("Song added successfully.");
        } else {
            System.out.println("Playlist is full.");
        }
    }

    // Shuffle playlist using Fisher-Yates Shuffle
    public void shufflePlaylist() {
        Random random = new Random();

        for (int i = count - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            // Swap songs[i] and songs[j]
            Song temp = songs[i];
            songs[i] = songs[j];
            songs[j] = temp;
        }

        System.out.println("\nPlaylist shuffled successfully.");
    }

    // Display playlist
    public void displayPlaylist() {
        if (count == 0) {
            System.out.println("Playlist is empty.");
            return;
        }

        System.out.println("\nPlaylist Queue:");
        int i = 1;

        for (Song s : songs) {
            if (s != null) {
                System.out.println(i + ". " + s.getTitle() + " - " + s.getArtist());
                i++;
            }
        }
    }
}