public class LabTests {
    private static int passed = 0;
    private static int failed = 0;
    private static void check(String name, boolean condition){
        if(condition){
            passed++;
            System.out.println("PASS: " + name);
        }
        else{
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
    public static void main(String[] args){
        Artist artist = new Artist("Aru Nova", "Pop", 2018);
        check("Artist name", artist.getName().equals("Aru Nova"));
        check("Artist is active", artist.isActiveIn(2020));
        Song song = new Song("My Song", artist, 185);
        check("Song duration", song.duration().equals("3:05"));
        song.play();;
        check("Play counter", song.getPlays() == 1);
        check("Like works", song.like() && song.getLikes() == 1);
        Artist oldArtist = new Artist("Old Artist", "Rock", 1900);
        Artist newArtist = new Artist("New Artist", "Pop", 2026);
        check("Minimum debut year", oldArtist.getDebutYear() == 1900);
        check("Maximum debut year", newArtist.getDebutYear() == 2026);
        Song shortSong = new Song("Short", artist, 1);
        Song longSong = new Song("Long", artist, 3600);
        check("Minimum song duration", shortSong.getSeconds() == 1);
        check("Maximum song duration", longSong.getSeconds() == 3600);
        Playlist playlist = new Playlist("Test Playlist", 1);
        check("Playlist minimum capacity", playlist.getCapacity() == 1);
        Artist invalidArtist = new Artist("", " ", 1800);
        check("Invalid artist name", invalidArtist.getName().equals("Unknown artist"));
        check("Invalid artist genre", invalidArtist.getGenre().equals("other"));
        check("Invalid debut year", invalidArtist.getDebutYear() == 0);
        Song invaildSong = new Song("", null, -5);
        check("Invalid song title", invaildSong.getTitle().equals("Untitled"));
        check("Invalid artist in song", invaildSong.getArtist().getName().equals("Unknown artist"));
        check("Invalid song duration", invaildSong.getSeconds() == 0);
        check("Like without play", !invaildSong.like());
        Song first = new Song("First", artist, 100);
        Song second = new Song("Second", artist, 200);
        Playlist testPlaylist = new Playlist("Test", 3);
        check("Add song", testPlaylist.add(first));
        check("Cannot add same object twice", !testPlaylist.add(first));
        testPlaylist.add(second);
        check("Move song up", testPlaylist.moveUp(1) && testPlaylist.get(0) == second);
        check("Remove song", testPlaylist.remove(0) == second && testPlaylist.getCount() == 1);
        check("Invalid index", testPlaylist.get(10) == null);
        Song[] copy = testPlaylist.getSongs();
        copy[0] = second;
        check("getSongs returns a copy", testPlaylist.get(0) == first);
        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
