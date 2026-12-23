public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Alan", "pop", 2020);
        Song song1 = new Song("Dream", artist, 185);
        Song song2 = new Song("Freedom", artist, 200);
        Song song3 = new Song("Sunrise", artist, 300);

        check("Artist name", artist.getName().equals("Alan"));

        check("Artist active", artist.isActiveIn(2025));

        check("Song duration", song1.duration().equals("3:05"));

        song1.play();
        check("Song play", song1.getPlays() == 1);

        check("Song like", song1.like());

        check("Like limit", !song1.like());

        check("Like rate", song1.likeRate() == 1.0);

        Artist invalidArtist = new Artist(null, "", 1800);

        check("Invalid artist",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0);

        Song invalidSong = new Song("", null, -5);

        check("Invalid song",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getSeconds() == 0
                        && invalidSong.getArtist().getName()
                        .equals("Unknown artist"));

        check("Minimum debut year",
                new Artist("A", "pop", 1900).getDebutYear() == 1900);

        check("Maximum debut year",
                new Artist("A", "pop", 2026).getDebutYear() == 2026);

        check("Maximum song duration",
                new Song("A", artist, 3600).getSeconds() == 3600);

        check("Minimum capacity",
                new Playlist("A", 0).getCapacity() == 1);

        check("Maximum capacity",
                new Playlist("A", 200).getCapacity() == 100);

        Playlist playlist = new Playlist("Test", 2);

        check("Add song", playlist.add(song1));

        check("Duplicate song", !playlist.add(song1));

        check("Add null", !playlist.add(null));

        check("Add second song", playlist.add(song2));

        check("Full playlist", !playlist.add(song3));

        check("Invalid index", playlist.get(-1) == null);

        check("Total seconds", playlist.totalSeconds() == 385);

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("Array copy", playlist.get(0) == song1);

        check("Move up",
                playlist.moveUp(1) && playlist.get(0) == song2);

        check("Most played", playlist.mostPlayed() == song1);

        check("Remove song",
                playlist.remove(0) == song2
                        && playlist.getCount() == 1
                        && playlist.get(0) == song1);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}