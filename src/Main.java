public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Alan", "rock", 2020);

        Song song1 = new Song("Bakytbek", artist1, 185);
        Song song2 = new Song("Sunrise", artist1, 210);
        Song song3 = new Song("Freedom", artist2, 240);
        Song song4 = new Song("Dream", artist2, 195);

        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("Artists:");
        System.out.println(artist1);
        System.out.println(artist2);

        System.out.println("\nInvalid objects:");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist playlist1 = new Playlist("My Favorites", 5);
        Playlist playlist2 = new Playlist("Daily Music", 5);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);

        playlist2.add(song1);
        playlist2.add(song4);

        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();

        song1.like();
        song1.like();
        song2.like();
        song4.like();

        System.out.println("\nFirst playlist:");
        playlist1.printReport();

        System.out.println("\nSecond playlist:");
        playlist2.printReport();

        System.out.println("\nShared song plays:");
        System.out.println(playlist1.get(0).getPlays());
        System.out.println(playlist2.get(0).getPlays());

        playlist1.moveUp(1);

        System.out.println("\nAfter moving up:");
        playlist1.printReport();

        Song removed = playlist1.remove(2);

        System.out.println("\nRemoved song:");
        System.out.println(removed.getTitle());

        System.out.println("\nMost played song:");
        System.out.println(playlist1.mostPlayed());

        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        System.out.println("\nCopy test:");
        System.out.println("Copy: " + copy[0]);
        System.out.println("Original: " + playlist1.get(0));
    }
}