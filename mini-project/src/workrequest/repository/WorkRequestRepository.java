package workrequest.repository;

import workrequest.domain.WorkRequest;
import workrequest.exception.DuplicateWorkRequestIdException;
import workrequest.exception.WorkRequestNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class WorkRequestRepository {

    private final List<WorkRequest> requests = new ArrayList<>();

    public void save(WorkRequest request) {
        if (existsById(request.getId())) {
            throw new DuplicateWorkRequestIdException(request.getId());
        }

        requests.add(request);
    }

    public List<WorkRequest> findAll() {
        return new ArrayList<>(requests);
    }

    public WorkRequest findById(Long id) {
        for (WorkRequest request : requests) {
            if (request.getId().equals(id)) {
                return request;
            }
        }

        throw new WorkRequestNotFoundException(id);
    }

    public void deleteById(Long id) {
        WorkRequest foundRequest = findById(id);
        requests.remove(foundRequest);
    }

    private boolean existsById(Long id) {
        for (WorkRequest request : requests) {
            if (request.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}