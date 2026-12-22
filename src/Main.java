public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("fakemink", "cloud rap", 2019);
        Artist a2 = new Artist("Young Thug", "trap", 2011);

        Song s1 = new Song("Easter Pink", a1, 85);
        Song s2 = new Song("Night, Blooming Jasmine.", a1, 180);
        Song s3 = new Song("pick up the phone", a2, 252);
        Song s4 = new Song("Wyclef Jean", a2, 236);
        Song s5 = new Song("Inabat", a2, 322);

        Artist invalidArtist = new Artist(null,"",1500);
        System.out.println(invalidArtist);
        Song invalidSong = new Song(null, null, -322);
        System.out.println(invalidSong);

        Playlist p1 = new Playlist("Favourites", 10);
        Playlist p2 = new Playlist("For crying", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s5);
        p2.add(s3);
        p2.add(s4);
        p2.add(s1);

        p1.printReport();
        p2.printReport();

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("\n= After playing and liking =");
        p1.printReport();
        p2.printReport();

        System.out.println("\n= Shared song =");

        System.out.println("Favourites plays: " + p1.get(0).getPlays());
        System.out.println("For crying plays: " + p2.get(2).getPlays());

        System.out.println("Same object: " + (p1.get(0) == p2.get(2)));

        System.out.println("\n= Most played song =");
        System.out.println(p1.mostPlayed());

        System.out.println("\n= Moving a song up =");
        p1.moveUp(2);
        p1.printReport();

        System.out.println("\n= Removing a song =");
        System.out.println("Removed: " + p1.remove(2));
        p1.printReport();

        System.out.println("\n= Defensive copy =");

        Song[] copy = p1.getSongs();

        System.out.println("Copy length: " + copy.length);

        copy[0] = null;

        System.out.println("Copy first song: " + copy[0]);
        System.out.println("Original first song: " + p1.get(0));

        p1.printReport();



    }

}

