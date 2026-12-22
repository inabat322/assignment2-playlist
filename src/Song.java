public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        }else {
            this.title = title;
        }

        if (artist ==null) {
            this.artist = new Artist(null, null, 0);
        }else {
            this.artist = artist;
        }

        if (seconds>=1 && seconds<=3600){
            this.seconds = seconds;
        }else {
            this.seconds = 0;
        }
        this.plays = 0;
        this.likes = 0;
    }
    public String getTitle() {
        return title;
    }
    public Artist getArtist() {
        return artist;
    }
    public int getSeconds() {
        return seconds;
    }
    public int getPlays() {
        return plays;
    }
    public int getLikes() {
        return likes;
    }
    public void play() {
        plays+=1;
    }
    public boolean like() {
        if (getLikes() == getPlays()) {
            return false;
        }else {
            likes+=1;
            return true;
        }
    }
    public double likeRate() {
        if (getPlays() == 0) {
            return 0.0;
        }else {
            return (double) likes/plays;
        }
    }
    public String duration() {
        if (getSeconds() == 0) {
            return "-:--";
        }else {
            int m = getSeconds()/60;
            int s = getSeconds()%60;
            return String.format("%d:%02d", m, s);
        }
    }
    @Override
    public String toString() {
        return String.format("%s -%s (%s), plays: %d, likes: %d",
                title, artist.getName(), duration(), plays, likes);
    }
}
