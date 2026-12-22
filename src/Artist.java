public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutyear){
        if (name == null || name.isBlank()) {
            this.name = "Unknown artist";
        } else {
            this.name = name;
        }

        if (genre == null || genre.isBlank()){
            this.genre = "other";
        } else {
            this.genre = genre;
        }

        if (debutyear>=1900 && debutyear<=2026){
            this.debutYear = debutyear;
        } else {
            this.debutYear = 0;

        }

    }
    public String getName() {
        return name;
    }
    public String getGenre() {
        return genre;
    }
    public int getDebutyear() {
        return debutYear;
    }
    public boolean isActiveIn( int year) {
        return debutYear != 0 && year>= debutYear;
    }
    @Override
    public String toString() {
        if (debutYear == 0) {
            return String.format("%s (%s)", name, genre);
        }
        return String.format("%s (%s, since %d)", name, genre, debutYear);
    }
}
