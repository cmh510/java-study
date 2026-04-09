// 문자열과 타입 안정성

    public class DiscountService {
        public int discount(String grade, int price) {
            int discountPercent = 0;
    
            if (grade.equals("BASIC")) {
                discountPercent = 10;
            } else if (grade.equals("GOLD")) {
                discountPercent = 20;
            } else if (grade.equals("DIAMOND")) {
                discountPercent = 30;
            } else {
                System.out.println(grade + ": 할인X");
            }
            return price * discountPercent / 100;
        }
    }

    public class StringGradeEx0_2 {
        public static void main(String[] args) {
            int price = 10000;
    
            DiscountService discountService = new DiscountService();
    
            // 존재하지 않는 등급
            int vip = discountService.discount("VIP", price);
            System.out.println("VIP 등급의 할인 금액: " + vip);
    
            // 오타
            int diamondd = discountService.discount("DIAMONDD", price);
            System.out.println("DIAMONDD 등급의 할인 금액: " + diamondd);
    
            // 소문자 입력
            int gold = discountService.discount("gold", price);
            System.out.println("gold 등급의 할인 금액: " + gold);
        }
    }
// 예제에서는 다음과 같은 문제가 발생한다.
    // 존재하지 않는 VIP라는 등급을 입력했다.
    // 오타: DIAMOND 마지막에 D가 하나 추가되었다.
    // 소문자 입력: 등급은 모두 대문자인데, 소문자를 입력했다.

// 타입 안정성 부족: 문자열은 오타가 발생하기 쉽고, 유효하지 않은 값이 입력될 수 있다.
// 데이터 일관성: "GOLD", "gold", "Gold" 등 다양한 형식으로 문자열을 입력할 수 있어 일관성이 떨어진다.

// String 사용 시 타입 안정성 부족 문제
    // 값의 제한 부족: String으로 상태나 카테고리를 표현하면, 잘못된 문자열을 실수로 입력할 가능성이 있다.
    // 오타나 잘못된 값이 입력될 위험이 있다.
// 컴파일 시 오류 감지 불가: 이러한 잘못된 값은 컴파일 시에는 감지되지 않고, 런타임에서만 문제가 발견되기 때문에 디버깅이 어려워질 수 있다.

// 정리
// 문자열은 어떤 값이든 넣을 수 있기 때문에 컴파일 시점에 제약을 걸기 어렵다.
// 즉, 문자열은 표현은 쉽지만 도메인 값(등급, 상태, 권한 등)을 표현하기엔 안전하지 않을 수 있다.

// 타입 안전 열거형 패턴(Type-Safe Enum Pattern)
// 외부에서 생성자를 호출하지 못하도록 private 생성자를 두고
// 미리 정해진 상수 인스턴스만 사용하게 만든다.

    public class ClassGrade {
        public static final ClassGrade BASIC = new ClassGrade();
        public static final ClassGrade GOLD = new ClassGrade();
        public static final ClassGrade DIAMOND = new ClassGrade();
    
        private ClassGrade() {}
    }
    public class ClassGradeEx2_2 {

        public static void main(String[] args) {
            int price = 10000;
            DiscountService discountService = new DiscountService();
            /*
            ClassGrade classGrade = new ClassGrade();
            int result = discountService.discount(classGrade, price);
            System.out.println("newClassGrade 등급의 할인 금액: " + result);
            */
        }
    }
// 장점
// 타입 안정성 향상: 정해진 객체만 사용할 수 있기 때문에, 잘못된 값을 입력하는 문제를 근본적으로 방지할 수 있다.
// 데이터 일관성: 정해진 객체만 사용하므로 데이터의 일관성이 보장된다.

// 조금 더 자세히
// 제한된 인스턴스 생성: 클래스는 사전에 정의된 몇 개의 인스턴스만 생성하고
    //외부에서는 이 인스턴스들만 사용할 수 있도록 한다. 이를 통해 미리 정의된 값들만 사용하도록 보장한다.
// 타입 안정성: 잘못된 값이 할당되거나 사용되는 것을 컴파일 시점에 방지할 수 있다.
    // 예를 들어, 특정 메서드가 특정 열거형 타입의 값을 요구한다면, 오직 그 타입의 인스턴스만 전달할 수 있다.
    // 여기서는 메서드의 매개변수로 ClassGrade를 사용하는 경우, 앞서 열거한 BASIC, GOLD, DIAMOND만 사용할 수 있다.

// 단점: 이 패턴을 구현하려면 많은 코드를 작성해야 하고, private 생성자를 추가하는 등 유의해야 하는 부분들도 있다.

// 열거형 - Enum Type
// 열거형은 앞서 배운 안전 열거형 패턴을 쉽게 사용할 수 있도록 프로그래밍 언어에서 지원하는 것이다.

    public enum Grade {
        BASIC, GOLD, DIAMOND
    }
// 열거형의 장점
// 타입 안정성 향상: 열거형은 사전에 정의된 상수들로만 구성되므로, 유효하지 않은 값이 입력될 가능성이 없다.
    // 이런 경우 컴파일 오류가 발생한다.
// 간결성 및 일관성: 코드가 더 간결하고 명확해지며, 데이터의 일관성이 보장된다.
// 확장성: 새로운 회원 등급의 타입을 추가하고 싶을 때
    // ENUM에 새로운 상수를 추가하면 관련 코드를 더 안전하게 확장할 수 있다.

// 참고: 열거형을 사용하는 경우 static import를 적절하게 사용하면 더 읽기 좋은 코드를 만들 수 있다.

// 열거형 - 주요 메서드
// values(): 모든 ENUM 상수를 포함하는 배열을 반환한다.
// valueOf(String name): 주어진 이름과 일치하는 ENUM 상수를 반환한다.
    // 일치하는 상수가 없으면 예외가 발생한다.
// name(): ENUM 상수의 이름을 문자열로 반환한다.
// ordinal(): ENUM 상수의 선언 순서(0부터 시작)를 반환한다.
// toString(): ENUM 상수의 이름을 문자열로 반환한다. name() 메서드와 유사하지만, toString()은 직접 오버라이드 할 수 있다.
    // 디버깅/출력용으로 toString()을 재정의할 수 있지만, 내부 식별용으로는 보통 name()을 더 신뢰한다.

// 주의 ordinal()은 가급적 사용하지 않는 것이 좋다.
// 이 값을 사용하다가 중간에 상수를 선언하는 위치가 변경되면 전체 상수의 위치가 모두 변경될 수 있다.
// 예를 들어 중간에 BASIC 다음에 SILVER 등급이 추가되는 경우 GOLD, DIAMOND의 값이 하나씩 추가된다.
// 기존: BASIC: 0, GOLD: 1, DIAMOND: 2
// 추가: BASIC: 0, SILVER: 1, GOLD: 2, DIAMOND: 3

// 참고
// 열거형은 java.lang.Enum를 자동(강제)으로 상속 받는다.
// 열거형은 이미 java.lang.Enum을 상속 받았기 때문에 추가로 다른 클래스를 상속 받을 수 없다.
// 열거형은 인터페이스를 구현할 수 있다.
// 열거형에 추상 메서드를 선언하고, 구현할 수 있다.