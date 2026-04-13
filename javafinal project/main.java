public class MusicPlaylistSystem {
    public static void main(String[] args) {

        // Create playlist with capacity 5
        Playlist playlist = new Playlist(5);

        // Add songs
        playlist.addSong(new Song("Believer", "Imagine Dragons"));
        playlist.addSong(new Song("Shape of You", "Ed Sheeran"));
        playlist.addSong(new Song("Blinding Lights", "The Weeknd"));
        playlist.addSong(new Song("Perfect", "Ed Sheeran"));
        playlist.addSong(new Song("Levitating", "Dua Lipa"));

        // Display original playlist
        System.out.println("\nOriginal Playlist:");
        playlist.displayPlaylist();

        // Shuffle playlist
        System.out.println("\nShuffling Playlist...");
        playlist.shufflePlaylist();

        // Display shuffled playlist
        System.out.println("\nShuffled Playlist:");
        playlist.displayPlaylist();
    }
}