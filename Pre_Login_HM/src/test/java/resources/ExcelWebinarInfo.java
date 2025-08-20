package resources;

public class ExcelWebinarInfo {
    private String planType;
    private String title;
    private String date;
    private String time;
    private String description;
    private String imageUrl;
    private String expectedRedirectUrl;
    private String liveBadge;

    public ExcelWebinarInfo(String planType, String title, String date, String time,
            String description,
            String imageUrl,String expectedRedirectUrl, String liveBadge) {
        this.planType = planType;
        this.title = title;
        this.date = date;
        this.time = time;
        this.description = description;
        this.imageUrl = imageUrl;
        this.expectedRedirectUrl = expectedRedirectUrl;
        this.liveBadge = liveBadge;
    }

    public String getPlanType() { return planType; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getExpectedRedirectUrl() { return expectedRedirectUrl; }
    public String getLiveBadge() { return liveBadge; }
}
