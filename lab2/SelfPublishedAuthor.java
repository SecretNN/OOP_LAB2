public class SelfPublishedAuthor extends Publication {
    private String platform;
    private String website;

    public SelfPublishedAuthor(String title, String genre, Date publishDate,
                               String platform, String website) {
        super(title, genre, publishDate);
        this.platform = platform;
        this.website = website;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    @Override
    public String toString() {
        return "SelfPublishedAuthor info: platform: %s, website: %s".formatted(platform, website) +
                "\nPublication info: " + super.toString();
    }

    public void printWarning() {
        System.out.println("Warning: SelfPublishedAuthor has been created");
        System.out.println("Platform: " + platform);
        System.out.println("website: " + website);
        System.out.println("Publication info: " + this.getPublishDate().toString());
    }
}
