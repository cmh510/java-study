// 래퍼 클래스
// 기본형의 한계
// 객체가 아님: 기본형 데이터는 객체가 아니기 때문에, 객체 지향 프로그래밍의 장점을 살리 수 없다.
    // 추가로 객체 참조가 필요한 컬렉션 프레임워크를 사용할 수 없다. 그리고 제네릭도 사용할 수 없다.
// null 값을 가질 수 없음: 기본형 데이터 타입은 null 값을 가질 수 없다.

// 직접 만든 래퍼 클래스
// int는 클래스가 아니지만, int 값을 가지고 클래스를 만들면 된다.
// 특정 기본형을 감싸서 만드는 클래스를 래퍼 클래스라 한다.

// 래퍼 클래스 - 자바 래퍼 클래스
// 자바는 기본형에 대응하는 래퍼 클래스를 기본으로 제공한다.
// byte -> Byte
// short -> Short
// int -> Integer
// long -> Long
// float -> Float
// double -> Double
// char -> Character
// boolean -> Boolean
// 자바가 제공하는 기본 래퍼 클래스는 다음과 같은 특징을 가지고 있다.
    // 불변이다.
    // equals로 비교해야 한다.

    public class WrapperClassMain {

        public static void main(String[] args) {
            Integer newInteger = new Integer(10);   // 미래에 삭제 예정, 대신에 valueOf()를 사용
            Integer integerObj = Integer.valueOf(10);   // -128 ~ 127 자주 사용하는 숫자 값 재사용, 불변
            Long longObj = Long.valueOf(100);
            Double doubleObj = Double.valueOf(10.5);
            System.out.println("newInteger = " + newInteger);
            System.out.println("integerObj = " + integerObj);
            System.out.println("longObj = " + longObj);
            System.out.println("doubleObj = " + doubleObj);
    
            System.out.println("내부 값 읽기");
            int intValue = integerObj.intValue();
            System.out.println("intValue = " + intValue);
            long longValue = longObj.longValue();
            System.out.println("longValue = " + longValue);
    
            System.out.println("비교");
            System.out.println("==: " + (newInteger == integerObj));
            System.out.println("equals: " + (newInteger.equals(integerObj)));
        }
    }
// 래퍼 클래스 생성 - 박싱
// 기본형을 래퍼 클래스로 변경하는 것을 마치 박스에 물건을 넣은 것 같다고 해서 박싱(Boxing)이라 한다.
// new Integer(10)은 직접 사용하면 안된다. 작동은 하지만, 향후 자바에서 제거될 예정이다.
// 대시낭 Integer.valueOf(10)을 사용하면 된다.
    // 내부에서 new Integer(10)을 사용해서 객체를 생성하고 돌려준다.
// 추가로 Integer.valueOf()에는 성능 최적화 기능이 있다.
// 개발자들이 일반적으로 사용하는 -128 ~ 127 범위의 Integer 클래스를 미리 생성해준다.
// 해당 범위의 값을 조회하면 미리 생성된 Integer 객체를 반환한다. 해당 범위의 값이 없으면 new Integer()를 호출한다.
    // 마치 문자열 풀과 비슷하게 자주 사용하는 숫자를 미리 생성해두고 재사용한다.

// intValue() - 언박싱(Unboxing)
// 래퍼 클래스에 들어있는 기본형 값을 다시 꺼내는 메서드이다.
// 박스에 들어있는 물건을 꺼내는 것 같다고 해서 언박싱(Unboxing)이라 한다.

// 비교는 equals() 사용
// 래퍼 클래스는 객체이기 때문에 == 비교를 하면 인스턴스의 참조값을 비교한다.
// 래퍼 클래스는 내부의 값을 비교하도록 equals() 를 재정의 해두었다. 따라서 값을 비교하려면 equals()를 사용해야 한다.

// 참고로 래퍼 클래스는 객체를 그대로 출력해도 내부에 있는 값을 문자로 출력하도록 toString()을 재정의 해두었다.

// 래퍼 클래스 - 오토 박싱

    public class AutoboxingMain1 {

        public static void main(String[] args) {
            // Primitive -> Wrapper
            int value = 7;
            Integer boxedValue = Integer.valueOf(value);
    
            // Wrapper -> Primitive
            int unboxedValue = boxedValue.intValue();
    
            System.out.println("boxedValue = " + boxedValue);
            System.out.println("unboxedValue = " + unboxedValue);
        }
    }
// 박싱: valueOf()
// 언박싱: xxxValue() (예: intValue(), doubleValue())

    public class AutoboxingMain2 {

        public static void main(String[] args) {
            // Primitive -> Wrapper
            int value = 7;
            Integer boxedValue = value; // 오토 박싱(Auto-boxing)
    
            // Wrapper -> Primitive
            int unboxedValue = boxedValue;  // 오토 언박싱(Auto-Unboxing)
    
            System.out.println("boxedValue = " + boxedValue);
            System.out.println("unboxedValue = " + unboxedValue);
        }
    }
// 오토 박싱과 오토 언박싱은 컴파일러가 개발자 대신 valueOf, xxxValue() 등의 코드를 추가해주는 기능이다.

// Integer boxedValue = value;  // 오토 박싱(Auto-boxing)
// Integer boxedValue = Integer.valueOf(value); // 컴파일 단계에서 추가

// int unboxedValue = boxedValue;   // 오토 언박싱(Auto-Unboxing)
// int unboxedValue = boxedValue.intValue();    // 컴파일 단계에서 추가

// 래퍼 클래스 - 주요 메서드와 성능
// valueOf(): 래퍼 타입을 반환한다. 숫자, 문자열을 모두 지원한다.
// parseInt(): 문자열을 기본형으로 반환한다.
// compareTo(): 내 값과 인수로 넘어온 값을 비교한다. 내 값이 크면 1, 같으면 0, 내 값이 작으면 -1을 반환한다.
// Integer.sum()., Integer.min(), Integer..max(), static 메서드이다. 간단한 덧셈, 작은 값, 큰 값 연산을 수행한다.

// parseInt() vs valueOf()
// 원하는 타입에 맞게 메서드를 사용하면 된다.
// valueOf("10")는 래퍼 타입을 반환한다.
// parseInt("10")는 기본형을 반환한다.
    //Long.parseLong()처럼 각 타입에 parseXxx()가 존재한다.

// 래퍼 클래스 성능
// 기본형 연산이 래퍼 클래스보다 대략 2배에서 5배 정도까지도 빠르다.

// 기본형, 래퍼 클래스 어떤 것을 사용?
// 기본형이든 래퍼 클래스든 왠만한 코드를 매우 빠르게 수행할 수 있다.
// 일반적인 애플리케이션을 만드는 관점에서 보면 이런 부분을 최적화해도 사막의 모래알 하나 정도의 차이가 날 뿐이다.
// CPU 연산을 아주 많이 수행하는 특수한 경우이거나
// 수만~수십만 이상 연속해서 연산을 수행해야 하는 경우라면 기본형을 사용해서 최적화를 고려하자.
// 그렇지 않은 일반적인 경우라면 코드를 유지보수하기 더 나은 것을 선택하면 된다.

// 유지보수 vs 최적화
// 유지보수 vs 최적화를 고려해야 하는 상황이라면 유지보수하기 좋은 코드를 먼저 고민해야 한다.
// 최신 컴퓨터는 매우 빠르기 때문에 메모리 상에서 발생하는 연산을 몇 번 줄인다고해도 실질적인 도움이 되지 않는 경우가 많다.

// Class 클래스
// 자바에서 Class 클래스는 클래스의 정보를 다루는데 사용된다.
// Class 클래스의 주요 기능은 다음과 같다.
// 타입 정보 얻기: 클래스의 이름, 슈퍼클래스, 인터페이스, 접근 제한자 등과 같은 정보를 조회할 수 있다.
// 리플렉션: 클래스에 정의된 메서드, 필드, 생성자, 등을 조회하고
    // 이들을 통해 객체 인스턴스를 생성하거나 메서드를 호출하는 등의 작업을 할 수 있다.
// 동적 로딩과 생성: Class.forName() 메서드를 사용하여 클래스를 동적으로 로드하고
    // newInstance() 메서드를 통해 새로운 인스턴스를 생성할 수 있다.
// 애노테이션 처리: 클래스에 적용된 애노테이션(annotation)을 조회하고 처리하는 기능을 제공한다.

// Random 클래스
// 랜덤의 경우 Math.random()을 사용해도 되지만 Random 클래스를 사용하면 더욱 다양한 랜덤값을 구할 수 있다.
// 참고로 Math.random()도 내부에서는 Random 클래스를 사용한다.