package workrequest.domain;

public class WorkRequest {
    private Long id;
    private String title;
    private String description;

    public WorkRequest(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public void update(String title, String description) {
        this.title = title;
        this.description = description;
    }

    @Override
    public String toString() {
        return "WorkRequest{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
