# Java Study

Java 백엔드 개발을 위한 Java 기초 및 객체지향 프로그래밍 학습 저장소입니다.

김영한의 Java 강의를 기반으로 주요 개념을 학습하고, 실습 코드와 학습 노트를 정리했습니다.

## 학습 과정

- 자바 입문 - 코드로 시작하는 자바 첫걸음
- 실전 자바 - 기본편
- 실전 자바 - 중급 1편
- 실전 자바 - 중급 2편

## 주요 학습 내용

### Java 기초 및 객체지향

- 변수, 연산자, 조건문, 반복문, 배열
- 클래스와 객체, 생성자, 접근 제어자
- 상속, 다형성, 추상 클래스, 인터페이스
- 객체지향 설계와 역할 및 구현 분리

### Java 중급

- `Object` 클래스와 `equals()`, `hashCode()`
- 불변 객체, 문자열 처리, 래퍼 클래스
- 열거형(Enum), 날짜와 시간 API
- 예외 처리 및 사용자 정의 예외
- 제네릭(Generic)과 타입 안전성
- JVM 메모리 구조와 `static`

### 자료구조 및 컬렉션

- 배열 리스트와 연결 리스트의 기본 구조
- 시간 복잡도(Big-O)
- 해시 자료구조와 해시 충돌 처리
- 컬렉션 프레임워크 (`List`, `Set`, `Map`)
- `Stack`, `Queue`, `Deque`
- `Iterable`, `Iterator`
- `Comparable`, `Comparator`를 이용한 정렬

## 저장소 구조

```text
java-study/
├── practice/
│   ├── java-start/      # Java 입문 실습
│   ├── java-basic/      # Java 기본편 실습
│   ├── java-mid1/       # Java 중급 1편 실습
│   ├── java-mid2/       # Java 중급 2편 실습
│   └── my-practice/     # 개인 연습 코드
├── notes/               # 학습 개념 정리
├── mini-project/        # Java 미니 프로젝트
└── README.md
```

### 실습 코드

| 폴더 | 내용 |
|---|---|
| [java-start](./practice/java-start) | Java 기본 문법과 프로그래밍 입문 |
| [java-basic](./practice/java-basic) | 객체지향 프로그래밍과 Java 기본 기능 |
| [java-mid1](./practice/java-mid1) | Java 중급 개념과 주요 클래스 |
| [java-mid2](./practice/java-mid2) | 제네릭, 자료구조 및 컬렉션 프레임워크 |
| [my-practice](./practice/my-practice) | 학습 내용을 활용한 개인 연습 코드 |

### 학습 노트

[notes](./notes) 폴더에는 강의에서 학습한 개념을 주제별 Markdown 문서로 정리했습니다.

주요 정리 내용은 다음과 같습니다.

- 객체지향 프로그래밍과 설계
- 메모리 구조, 문자열, 불변 객체
- 예외 처리, 제네릭
- 리스트와 해시 자료구조
- 컬렉션 프레임워크와 순회 및 정렬

## 미니 프로젝트

### WorkRequest - 작업 요청 관리 프로그램

Java 객체지향 개념을 적용하여 작업 요청을 관리하는 콘솔 프로그램을 작성한 학습 프로젝트입니다.

**현재 구성**

- `app`: 프로그램 실행 진입점
- `domain`: 작업 요청 객체와 상태 정의
- `repository`: 작업 요청 데이터를 관리하기 위한 클래스
- `exception`: 작업 요청 ID 중복 및 조회 실패 관련 사용자 정의 예외

현재까지 작성한 코드를 보관한 **미완성 학습 프로젝트**이며, Service 계층을 포함한 전체 기능 구현은 완료되지 않았습니다.

- [프로젝트 코드 및 학습 기록](./mini-project)

## 연계 학습

Java 학습 이후 Spring Framework와 Spring Boot를 학습하고 있습니다.

- [Spring Study](https://github.com/cmh510/spring-study) - Spring Boot, 웹 MVC, 의존성 주입, DB 접근 기술 및 테스트 학습

## 참고 강의

- 김영한 - Java 입문 및 실전 Java 강의 (인프런)