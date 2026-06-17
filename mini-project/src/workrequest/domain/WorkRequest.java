package workrequest.domain;

public class WorkRequest {
    private final Long id;
    private String title;
    private String description;
    private WorkRequestStatus status;

    public WorkRequest(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = WorkRequestStatus.REQUESTED;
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

    public WorkRequestStatus getStatus() {
        return status;
    }

    public void update(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public void start() {
        this.status = WorkRequestStatus.IN_PROGRESS;
    }

    public void complete() {
        this.status = WorkRequestStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "WorkRequest{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                '}';
    }
}
