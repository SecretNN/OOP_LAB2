public class InternationalAuthor extends Publication {
    private String nationality;
    private String language;

    public InternationalAuthor(String title, String genre, Date publishDate, String nationality, String language) {
        super(title, genre, publishDate);
        this.nationality = nationality;
        this.language = language;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "International Author: nationality: %s, language: %s,".formatted(nationality, language) +
                "\n" + super.toString();
    }
}
