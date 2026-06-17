# 업무 요청 관리 미니프로젝트 노트

## 프로젝트 목표

Java에서 배운 객체지향 개념과 컬렉션을 사용해서 업무 요청을 등록, 조회, 수정, 삭제할 수 있는 작은 프로그램을 만든다.

이 프로젝트는 Spring을 배우기 전에 도메인, 저장소, CRUD 흐름을 순수 Java로 먼저 이해하기 위한 목적이다.

## 현재 패키지 구조

```text
workrequest
 ├─ app
 │   └─ Main
 ├─ domain
 │   ├─ WorkRequest
 │   └─ WorkRequestStatus
 ├─ exception
 │   ├─ DuplicateWorkRequestIdException
 │   └─ WorkRequestNotFoundException
 └─ repository
     └─ WorkRequestRepository
```

## 2026-06-03 WorkRequest 도메인과 ArrayList Repository 구현

### `WorkRequest`

`WorkRequest`는 업무 요청 한 건을 표현하는 클래스다.

현재 필드:

```java
private Long id;
private String title;
private String description;
```

각 필드는 다음 의미를 가진다.

- `id`: 업무 요청을 구분하는 값
- `title`: 업무 요청 제목
- `description`: 업무 요청 상세 내용

생성자를 통해 객체를 만들고, getter로 값을 조회한다.

```java
WorkRequest request = new WorkRequest(1L, "로그인 오류 수정", "로그인이 안 됨");
```

`update()` 메서드는 제목과 설명을 수정한다.

```java
public void update(String title, String description) {
    this.title = title;
    this.description = description;
}
```

객체의 내부 값을 출력하기 위해 `toString()`을 재정의했다.

## `WorkRequestRepository`

`WorkRequestRepository`는 여러 개의 `WorkRequest`를 저장하고 조회하는 역할을 한다.

```java
private List<WorkRequest> requests = new ArrayList<>();
```

처음에는 데이터베이스를 사용하지 않고, `ArrayList`에 객체를 저장한다.

구현한 기능:

- `save()`: 업무 요청 저장
- `findAll()`: 전체 업무 요청 조회
- `findById()`: id로 업무 요청 하나 조회
- `deleteById()`: id로 업무 요청 삭제

### `save()`

```java
public void save(WorkRequest request) {
    requests.add(request);
}
```

`ArrayList`의 `add()`를 사용해서 요청을 저장한다.

### `findAll()`

```java
public List<WorkRequest> findAll() {
    return requests;
}
```

저장된 전체 요청 목록을 반환한다.

### `findById()`

```java
public WorkRequest findById(Long id) {
    for (WorkRequest request : requests) {
        if (request.getId().equals(id)) {
            return request;
        }
    }

    return null;
}
```

`ArrayList`는 id로 바로 찾을 수 없기 때문에 처음부터 끝까지 반복문으로 확인한다.

못 찾으면 `null`을 반환한다.

### `deleteById()`

```java
public void deleteById(Long id) {
    WorkRequest foundRequest = findById(id);

    if (foundRequest != null) {
        requests.remove(foundRequest);
    }
}
```

먼저 `findById()`로 삭제할 대상을 찾고, 존재하면 `remove()`로 삭제한다.

## `Main`에서 확인한 흐름

`Main` 클래스에서는 직접 객체를 만들고 Repository 메서드를 호출해서 동작을 확인했다.

확인한 흐름:

1. `WorkRequest` 객체 2개 생성
2. Repository에 저장
3. 전체 조회
4. id로 하나 조회
5. 조회한 객체 수정
6. 수정 후 전체 조회
7. id로 삭제
8. 삭제 후 전체 조회

## 오늘 배운 점

`ArrayList`를 사용하면 여러 객체를 순서대로 저장할 수 있다.

`Repository` 클래스를 따로 만들면 저장, 조회, 삭제 역할을 한 곳에 모을 수 있다.

`findById()`는 리스트 전체를 순회해야 하므로 데이터가 많아질수록 조회 시간이 늘어난다.

나중에 `Map`을 배우면 id를 key로 사용해서 더 빠르게 조회하도록 개선할 수 있다.

## 다음 작업

상태와 우선순위를 문자열이 아니라 enum으로 관리한다.

예정 클래스:

```java
RequestStatus
Priority
```

예정 기능:

```java
changeStatus()
changePriority()
```

## 2026-06-18 enum과 exception 적용

### 변경한 내용

- `WorkRequestStatus` enum 추가
- `WorkRequest`에 `status` 필드 추가
- `start()`, `complete()` 메서드 추가
- `WorkRequestNotFoundException` 추가
- `DuplicateWorkRequestIdException` 추가
- `findById()`가 `null` 대신 예외를 던지도록 변경
- `save()`에서 중복 id 저장을 막도록 변경
- `findAll()`이 내부 리스트 대신 복사본을 반환하도록 변경

### 변경 이유

업무 요청은 요청됨, 진행 중, 완료처럼 정해진 상태를 가진다.

문자열보다 `enum`을 사용하면 정해진 값만 사용할 수 있어 상태 관리가 더 안전하다.

또한 없는 id를 조회하거나 중복 id로 저장하는 상황은 정상 흐름이 아니므로, `null` 반환이나 조용한 무시 대신 예외로 명확하게 표현하도록 변경했다.

### 변경 후 패키지 구조

```text
workrequest
 ├─ app
 │   └─ Main
 ├─ domain
 │   ├─ WorkRequest
 │   └─ WorkRequestStatus
 ├─ exception
 │   ├─ DuplicateWorkRequestIdException
 │   └─ WorkRequestNotFoundException
 └─ repository
     └─ WorkRequestRepository
```

### 변경 후 흐름

업무 요청 생성 시 기본 상태는 `REQUESTED`이다.

```java
WorkRequest request = new WorkRequest(1L, "로그인 오류 수정", "로그인이 안 됨");
```

업무 요청을 처리할 때는 다음 흐름으로 상태가 바뀐다.

```java
WorkRequest foundRequest = repository.findById(1L);
foundRequest.start();
foundRequest.update("로그인 오류 수정 완료", "비밀번호 검증 로직 수정 필요");
foundRequest.complete();
```

상태 흐름:

```text
REQUESTED -> IN_PROGRESS -> COMPLETED
```

없는 id를 조회하면 예외가 발생한다.

```java
repository.findById(999L);
```

중복 id로 저장하려고 해도 예외가 발생한다.

```java
repository.save(new WorkRequest(2L, "중복 요청", "이미 존재하는 id로 저장"));
```

### 오늘 배운 점

배운 내용을 프로젝트에 모두 넣는 것보다, 현재 요구사항에 자연스럽게 맞는지 판단하는 것이 중요하다.

`enum`은 업무 요청 상태를 표현하는 데 잘 맞았고, `exception`은 잘못된 조회와 저장 상황을 명확하게 표현하는 데 잘 맞았다.

반면 `Priority` enum은 아직 실제 요구사항이 부족하다고 판단해서 보류했다.

### 다음 작업

Service 계층을 추가해서 `Main`이 Repository를 직접 사용하는 구조를 개선한다.