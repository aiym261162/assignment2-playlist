public class Main {

    public static void main(String[] args) {

        // 1. Create two artists
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Ed Sheeran", "pop", 2004);

        // 2. Create at least four songs
        Song s1 = new Song("Summer", a1, 185);
        Song s2 = new Song("Dream", a1, 200);
        Song s3 = new Song("Perfect", a2, 260);
        Song s4 = new Song("Aiym", a2, 240);

        // 3. Create an invalid artist and song
        Artist invalidArtist = new Artist(null, null, 0);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("Invalid artist:");
        System.out.println(invalidArtist);

        System.out.println("Invalid song:");
        System.out.println(invalidSong);

        // 4. Create two playlists
        Playlist p1 = new Playlist("Favorites", 5);
        Playlist p2 = new Playlist("Chill Music", 5);

        // 5. Add songs
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        // 6. Play all songs at least three times
        p1.playAll();
        p1.playAll();
        p2.playAll();

        // 7. Add some likes
        s1.like();
        s1.like();
        s2.like();
        s3.like();
        s4.like();

        // 8. Show shared song plays
        System.out.println("\nShared song proof:");

        System.out.println("Plays in playlist 1: "
                + p1.get(0).getPlays());

        System.out.println("Plays in playlist 2: "
                + p2.get(0).getPlays());

        System.out.println("Same object: "
                + (p1.get(0) == p2.get(0)));

        // 9. Use moveUp()
        p1.moveUp(2);

        // 10. Use remove()
        Song removed = p1.remove(1);

        System.out.println("\nRemoved song: " + removed);

        // 11. Use mostPlayed()
        System.out.println("\nMost played song:");
        System.out.println(p1.mostPlayed());

        // 12. Print reports
        System.out.println("\nPlaylist 1:");
        p1.printReport();

        System.out.println("\nPlaylist 2:");
        p2.printReport();

        // 13. Prove getSongs() returns a copy
        Song[] copy = p1.getSongs();

        if (copy.length > 0) {
            copy[0] = null;
        }

        System.out.println("\nCopy proof:");

        System.out.println("Copy first song: " + copy[0]);

        System.out.println("Original playlist first song: "
                + p1.get(0));
    }
}
