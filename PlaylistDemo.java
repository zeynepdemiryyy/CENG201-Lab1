/**
 * Demonstrates Track constructors, getters, formatting, and validation.
 *
 * Name: SAFİYE ZEYNEP DEMİRYÜLEK
 * Student ID: 240440010
 * Date: 28/12/2026
 */
public class PlaylistDemo {
    public static void main(String[] args) {
        System.out.println("=== Exercise 1: Playlist Track ===");

        // Exercise all four constructors.
        Track fullTrack = new Track("Night Drive", "The Comets", 245, true);
        Track twoArgumentTrack = new Track("Blue Skies", "Mira");
        Track oneArgumentTrack = new Track("First Light");
        Track defaultTrack = new Track();

        System.out.println("\n-- Constructor and toString tests --");
        System.out.println(fullTrack);
        System.out.println(twoArgumentTrack);
        System.out.println(oneArgumentTrack);
        System.out.println(defaultTrack);

        System.out.println("\n-- Getter tests (fullTrack) --");
        System.out.println("Title: " + fullTrack.getTitle());
        System.out.println("Artist: " + fullTrack.getArtist());
        System.out.println("Duration seconds: " + fullTrack.getDurationSeconds());
        System.out.println("Explicit: " + fullTrack.isExplicit());
        System.out.println("Formatted duration: " + fullTrack.getDurationFormatted());

        System.out.println("\n-- Negative duration test --");
        Track invalidTrack = new Track("Broken Clock", "Test Artist", -30, false);
        System.out.println(invalidTrack);
        System.out.println("Stored duration: " + invalidTrack.getDurationSeconds());

        // The assignment's sample output spells this as "Unknowm Title".
        // The implementation intentionally uses the correct spelling: "Unknown Title".
    }
}
