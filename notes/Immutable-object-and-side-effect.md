// 기본형과 참조형의 공유
// 자바의 데이터 타입을 가장 크게 보면 기본형과 참조형으로 나눌 수 있다.
// 기본형: 하나의 값을 여러 변수에서 절대로 공유하지 않는다.
    // 기본형 변수는 값을 직접 복사해서 가지므로 서로 영향을 주지 않는다.
// 참조형: 하나의 객체를 참조값을 통해 여러 변수에서 공유할 수 있다.
    // 참조형 변수는 참조값을 복사하므로, 같은 객체를 여러 변수가 함께 참조할 수 있다.

// 공유 참조와 사이드 이펙트
// 사이드 이펙트(Side Effect)는 프로그래밍에서 어떤 계산이 주된 작업 외에 추가적인 부수 효과를 일으키는 것을 말한다.

    b.setValue("부산");   // b의 값을 부산으로 변경해야함.
    System.out.println("부산 -> b");
    System.out.println("a = " + a); // 사이드 이펙트 발생
    System.out.println("b = " + b);
// 이렇게 주된 작업 외에 추가적인 부수 효과를 일으키는 것을 사이드 이펙트라 함.
// 프로그래밍에서 사이드 이펙트는 보통 부정적인 의미로 사용됨.
// 사이드 이펙트는 프로그램의 특정 부분에서 발생한 변경이 의도치 않게 다른 부분에 영향을 미치는 경우에 발생.
// 이로 인해 디버깅이 어려워지고 코드의 안정성이 저하될 수 있다.
// 특히 공유 참조 상태에서 객체 값을 변경하면 사이드 이펙트가 발생하기 쉽다.

// 사이드 이펙트 해결 방안
// 단순한 해결방안: a와 b가 처음부터 서로 다른 인스턴스를 참조하면 됨.
    
    Address a = new Address("서울");
    Address b = new Address("서울");

// 하지만 실수로라도 여러 변수가 하나의 객체를 공유하는 것을 막을 방법이 없다.
// 문법상 아무런 문제가 없기 때문에 객체의 값에만 문제가 일어나고,
// 컴파일 오류 없이 런타임에서 의도치 않은 문제를 만들 수 있어 개발자가 사전에 막을 방법이 없다.

// 불변객체 - 도입
// 지금까지 발생한 문제를 보면 문제의 직접적인 원인은 공유된 객체의 값을 변경한 것에 있다.
// 객체의 상태(객체 내부의 값, 필드, 멤버 변수)가 변하지 않는 객체를 불변 객체(Immutable Object)라 한다.
// String도 대표적인 불변 객체다.

    public class ImmutableAddress {

        private final String value;
    
        public ImmutableAddress(String value) {
            this.value = value;
        }
    
        public String getValue() {
            return value;
        }
    
        @Override
        public String toString() {
            return "Address{" +
                    "value='" + value + '\'' +
                    '}';
        }
    }
// final은 참조 또는 변수 재할당을 막아주고, setter 제거는 상태 변경 자체를 막아준다.
// 이 클래스는 생성자를 통해서만 값을 설정할 수 있고, 이후에는 값을 변경하는 것이 불가능하다.
// final만으로 항상 완전한 불변이 되는 것은 아니고, 내부 상태도 변경 불가능해야 한다.

    public class RefMain2 {

    public static void main(String[] args) {
        ImmutableAddress a = new ImmutableAddress("서울");
        ImmutableAddress b = a; // 참조값 대입을 막을 수 있는 방법이 없다.
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // b.setValue("부산"); // 컴파일 오류 발생
        b = new ImmutableAddress("부산");
        System.out.println("부산 -> b");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        }
    }
// 정리
// 불변이라는 단순한 제약을 사용해서 사이드 이펙트라는 큰 문제를 막을 수 있다.
    // 사이드 이펙트가 발생하면 안 되는 상황이라면 불변 객체를 만들어서 사용하면 된다.
    // 불변 객체는 값을 변경할 수 없기 때문에 사이드 이펙트가 원천 차단된다.
    // 불변 객체의 값을 변경하고 싶다면 변경하고 싶은 값으로 새로운 불변 객체를 생성해야 한다.

