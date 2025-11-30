public class Publication {
    private String title;
    private String genre;
    private Date publishDate;

    public Publication() {
        this.title = "";
        this.genre = "";
        this.publishDate = new Date();
    }

    public Publication(String title, String genre, Date publishDate) {
        this.title = title;
        this.genre = genre;
        this.publishDate = publishDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    @Override
    public String toString() {
        return "Publication: title: %s, Publication Genre: %s".formatted(title, genre) +
                "\npublishDate: " +  publishDate.toString();

    }


}
