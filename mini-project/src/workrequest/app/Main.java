package workrequest.app;

import workrequest.domain.WorkRequest;
import workrequest.repository.WorkRequestRepository;

public class Main {

    public static void main(String[] args) {
        WorkRequestRepository repository = new WorkRequestRepository();


        WorkRequest request1 = new WorkRequest(1L, "로그인 오류 수정", "로그인이 안 됨");
        WorkRequest request2 = new WorkRequest(2L, "버튼 색상 변경", "저장 버튼 색상 변경 요청");

        repository.save(request1);
        repository.save(request2);

        printRequests(repository);

        WorkRequest foundRequest = repository.findById(1L);

        if (foundRequest != null) {
            foundRequest.update("로그인 오류 수정 완료", "비밀번호 검증 로직 수정 필요");
        }

        printRequests(repository);

        repository.deleteById(1L);

        printRequests(repository);
    }

    private static void printRequests(WorkRequestRepository repository) {
        for (WorkRequest request : repository.findAll()) {
            System.out.println(request.getId() + " / " + request.getTitle() + " / " + request.getDescription());
        }
    }
}
