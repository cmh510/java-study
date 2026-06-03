package workrequest.repository;

import workrequest.domain.WorkRequest;

import java.util.ArrayList;
import java.util.List;

public class WorkRequestRepository {

    private List<WorkRequest> requests = new ArrayList<>();

    public void save(WorkRequest request) {
        requests.add(request);
    }

    public List<WorkRequest> findAll() {
        return requests;
    }

    public WorkRequest findById(Long id) {
        for (WorkRequest request : requests) {
            if (request.getId().equals(id)) {
                return request;
            }
        }

        return null;
    }

    public void deleteById(Long id) {
        WorkRequest foundRequest = findById(id);

        if (foundRequest != null) {
            requests.remove(foundRequest);
        }
    }
}

// 업무 요청 저장
// id로 업무 요청 찾기
// 전체 업무 요청 조회
// 업무 요청 삭제

// save(WorkRequest request)
// findById(Long id)
// findAll()
// deleteById(Long id)
// existsById(Long id)