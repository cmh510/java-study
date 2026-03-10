// 변수 이름은 일반적으로 명사를 사용 ex) customerName, totalSum
// 메서드 이름은 일반적으로 동사로 시작 ex) printReport(), calculateSum()

// 메서드 사용의 장점
// 코드 재사용, 코드 가독성, 코드 유지 관리 등

// 메서드 호출과 용어정리
// 호출: call("hello", 20)
// 메서드 정의: public static int call(String str, int age)
// 인수: "hello", 20처럼 넘기는 값을 Argument(아규먼트), 인수 또는 인자라 함.
// 매개변수: 메서드를 정의할 때 선언한 변수 String str, int age를 매개변수, 파라미터라 함

// 메서드 오버로딩 규칙
// 매개변수의 타입 및 순서가 다르면 오버로딩 가능
// 변환 타입은 인정하지 않음.
// 메서드 시그니처 = 메서드 이름 + 매개변수 타입(순서)

// 문제: ArrayStats를 메서드로 분리해서 합/평균/최솟값/최댓값/최댓값 인덱스 출력
// 메서드 분리 목록:
    readNumbers(sc, n) -> int[]
    sum(numbers) -> int
    average(sum, n) -> double
    min(numbers) -> int
    max(numbers) -> int
    maxIndex(numbers) -> int
    printResult(...) -> void

// main은 “입력 -> 계산 호출 -> 출력”만 남기기

// 마무리
// 다음 단계: 실전 자바 기본편 -> 중급2 -> HTTP -> MVC -> JPA 이후 스프링 등
