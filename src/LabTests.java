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
        Artist a = new Artist("fakemink", "cloud rap", 2019);
        check("Artist is active in 2026", a.isActiveIn(2026));

        Song s = new Song("Easter Pink", a, 85);
        s.play();
        s.play();
        check("Song play count",s.getPlays() == 2);

        Playlist p = new Playlist("Favourites", 5);
        p.add(s);
        check("Playlist song count", p.getCount() == 1);

        Playlist small = new Playlist("Small", 0);
        check("Minimum playlist capacity", small.getCapacity() == 1);

        Playlist large = new Playlist("Large", 150);
        check("Maximum playlist capacity", large.getCapacity() == 100);

        Song limited = new Song("Test song", a, 60);

        limited.play();
        limited.like();

        check("Like limit", limited.like() == false);

        Artist badArtist = new Artist(null, "", 1800);

        check("Invalid artist",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0);
        Song badSong = new Song(null, null, -100);

        check("Invalid song",
                badSong.getTitle().equals("Untitled")
                        && badSong.getSeconds() == 0
                        && badSong.getArtist().getName().equals("Unknown artist"));
        check("Reject null song", !p.add(null));
        Song[] copy = p.getSongs();
        copy[0] = null;

        check("Defensive copy", p.get(0) == s);



        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}