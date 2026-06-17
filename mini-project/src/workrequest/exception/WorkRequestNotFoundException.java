package workrequest.exception;

public class WorkRequestNotFoundException extends RuntimeException {
    public WorkRequestNotFoundException(Long id) {
        super("업무 요청을 찾을 수 없습니다. id=" + id);
    }
}
