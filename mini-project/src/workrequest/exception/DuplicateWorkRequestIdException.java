package workrequest.exception;

public class DuplicateWorkRequestIdException extends RuntimeException {
    public DuplicateWorkRequestIdException(Long id) {
        super("이미 존재하는 업무 요청 id입니다. id=" + id);
    }
}
