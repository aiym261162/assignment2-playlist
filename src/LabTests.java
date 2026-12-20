public class LabTests {

    static int passed = 0;
    static int failed = 0;

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    public static void main(String[] args) {

        // ARTIST TESTS

        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // 1. Normal test
        check("Artist name",
                artist.getName().equals("Aru Nova"));

        // 2. Normal test
        check("Artist genre",
                artist.getGenre().equals("pop"));

        // 3. Boundary test
        Artist boundaryArtist = new Artist("Singer", "rock", 1900);
        check("Minimum debut year",
                boundaryArtist.getDebutYear() == 1900);

        // 4. Invalid test
        Artist invalidArtist = new Artist(null, null, 3000);
        check("Invalid artist values",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0);


        // SONG TESTS

        Song song = new Song("Summer", artist, 185);

        // 5. Normal test
        song.play();
        check("Play count",
                song.getPlays() == 1);

        // 6. Normal test
        check("Like works after play",
                song.like() && song.getLikes() == 1);

        // 7. Boundary test
        Song boundarySong = new Song("Long Song", artist, 3600);
        check("Maximum song duration",
                boundarySong.getSeconds() == 3600);

        // 8. Invalid test
        Song invalidSong = new Song(null, null, -10);
        check("Invalid song values",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getArtist().getName().equals("Unknown artist")
                        && invalidSong.getSeconds() == 0);

        // 9. Invalid test: cannot like twice after one play
        check("Cannot like twice",
                !song.like() && song.getLikes() == 1);


        // PLAYLIST TESTS

        Playlist playlist = new Playlist("Favorites", 2);

        Song song1 = new Song("Dream", artist, 200);
        Song song2 = new Song("Perfect", artist, 240);

        // 10. Normal test
        check("Add song",
                playlist.add(song1));

        // 11. Boundary test
        check("Add second song",
                playlist.add(song2));

        // 12. Invalid test
        check("Cannot add when full",
                !playlist.add(new Song("Extra", artist, 100)));

        // 13. Invalid test
        check("Invalid index returns null",
                playlist.get(5) == null);

        // 14. getSongs copy test
        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("getSongs returns a copy",
                playlist.get(0) == song1);

        // 15. Remove test
        check("Remove song",
                playlist.remove(0) == song1
                        && playlist.getCount() == 1);

        check("Year 1899 becomes 0", new Artist("A", "pop", 1899).getDebutYear() == 0);
        check("3601 seconds becomes 0", new Song("S", artist, 3601).getSeconds() == 0);
        check("Capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
        check("Capacity 101 becomes 100", new Playlist("P", 101).getCapacity() == 100);
        check("duration 185 is 3:05", new Song("S", artist, 185).duration().equals("3:05"));

        // RESULTS

        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}

