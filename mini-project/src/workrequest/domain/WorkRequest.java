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
}

// 업무 요청의 데이터를 가진다
// 업무 요청의 상태를 바꾼다
// 업무 요청 내용을 수정한다

// id
// title
// description
// status
// priority
// dueDate
// createdAt
// updatedAt