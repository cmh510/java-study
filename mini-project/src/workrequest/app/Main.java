package workrequest.app;

import workrequest.domain.WorkRequest;
import workrequest.exception.WorkRequestNotFoundException;
import workrequest.repository.WorkRequestRepository;

public class Main {

    public static void main(String[] args) {
        WorkRequestRepository repository = new WorkRequestRepository();


        WorkRequest request1 = new WorkRequest(1L, "로그인 오류 수정", "로그인이 안 됨");
        WorkRequest request2 = new WorkRequest(2L, "버튼 색상 변경", "저장 버튼 색상 변경 요청");

        repository.save(request1);
        repository.save(request2);

        System.out.println("=== 전체 조회 ===");
        printRequests(repository);

        WorkRequest foundRequest = repository.findById(1L);
        foundRequest.start();
        foundRequest.update("로그인 오류 수정 완료", "비밀번호 검증 수정 필요");
        foundRequest.complete();

        System.out.println("=== 수정 후 조회 ===");
        printRequests(repository);

        repository.deleteById(1L);

        System.out.println("=== 삭제 후 조회 ===");
        printRequests(repository);

        System.out.println("=== 예외 확인 ===");

        try {
            repository.findById(999L);
        } catch (WorkRequestNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printRequests(WorkRequestRepository repository) {
        for (WorkRequest request : repository.findAll()) {
            System.out.println(request);
        }
    }
}
