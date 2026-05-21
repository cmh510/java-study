// - 제네릭 -

    public class GenericBox<T> {
        private T value;
    
        public void set(T value) {
             this.value = value;
        }
    
        public T get() {
            return value;
        }
    }
// <>를 사용한 클래스를 제네릭 클래스라 한다. 이 기호(<>)를 보통 다이아몬드라 한다.
// 제네릭 클래스를 사용할 때는 Integer, String 같은 타입을 미리 결정하지 않는다.
// 대신에 클래스명 오른쪽에 <T>와 같이 선언하면 제네릭 클래스가 된다.
    // 여기서 T를 타입 매개변수라 한다. 이 타입 매개변수는 이후에 Integer, String으로 변할 수 있다.
// 그리고 클래스 내부에 T 타입이 필요한 곳에 T value와 같이 타입 매개변수를 적어두면 된다.

// - 제네릭의 핵심 목적 -
// 1. 타입 안정성 제공
// 2. 캐스팅 제거

// - 제네릭 용어와 관례 -
// 제네릭(Generic)단어
    // 제네릭이라는 단어는 일반적인, 범용적인이라는 영어 단어 뜻이다.
    // 풀어보면 특정 타입에 속한 것이 아니라 일반적으로, 범용적으로 사용할 수 있다는 뜻이다.
// 제네릭 타입(Generic Type)
    // 클래스나 인터페이스를 정의할 때 타입 매개변수를 사용하는 것을 말한다.
    // 제네릭 클래스, 제네릭 인터페이스를 모두 합쳐서 제네릭 타입이라 한다.
        // 타입은 클래스, 인터페이스, 기본형(int 등)을 모두 합쳐서 부르는 말
    // 예: class GenericBox<T> { private T t; }
    // 여기에서 GenericBox<T>를 제네릭 타입이라 한다 
// 타입 매개변수(Type Parameter)
    // 제네릭 타입이나 메서드에서 사용되는 변수로, 실제 타입으로 대체된다.
    // 예: GenericBox<T>
    // 여기에서 T를 타입 매개변수라 한다.
// 타입 인자(Type Argument)
    // 제네릭 타입을 사용할 때 제공되는 실제 타입이다.
    // 예: GenericBox<Integer>
    // 여기에서 Integer를 타입 인자라 한다.

// - 제네릭 명명 관례 -
// 타입 매개변수는 일반적인 변수명처럼 소문자로 사용해도 문제는 없다.
// 하지만 일반적으로 대문자를 사용하고 용도에 맞는 단어의 첫글자를 사용하는 관례를 따른다.
// 주로 사용하는 키워드
// E - Element
// K - Key
// N - Number
// T - Type
// V - Value
// S, U, V etc. - 2nd, 3rd, 4th types

// - 제네릭 기타 -
// 다음과 같이 한 번에 여러 타입 매개변수를 선언할 수 있다.

    class Data<K, V> {}

// - 타입 매개변수 제한 -

    class AnimalHospital<T extends Animal> {}
// 타입 매개변수 T를 Animal과 그 자식만 받을 수 있도록 제한을 두는 것
// extends는 클래스뿐 아니라 인터페이스에도 사용 가능

// - 제네릭 메서드 -
// 제네릭 타입
    // 정의: GenericClass<T>
    // 타입 인자 전달: 객체를 생성하는 시점
        // 예) new GenericClass<String>
// 제네릭 메서드
    // 정의: <T> T genericMethod(T t)
    // 타입 인자 전달: 메서드를 호출하는 시점
        // 예) GenericMethod.<Integer>genericMethod(i)
// 제네릭 메서드는 클래스 전체가 아니라 특정 메서드 단위로 제네릭을 도입할 때 사용한다.
// 제네릭 메서드를 정의할 때는 메서드의 반환 타입 왼쪽에 다이아몬드를 사용해서 <T>와 같이 타입 매개변수를 적어준다.
// 제네릭 메서드는 메서드를 호출하는 시점에 <Integer>와 같이 타입을 전달할 수 있다.

// - 인스턴스 메서드, static 메서드 -
// 제네릭 메서드는 인스턴스 메서드와 static 메서드에 모두 적용할 수 있다.

    class Box<T> { // 제네릭 타입
        static <V> V staticMethod(V t) {}   // static 메서드에 제네릭 메서드 도입
        <Z> Z instanceMethod2(Z z) {}       // 인스턴스 메서드에 제네릭 메서드 도입 가능
    }

// 참고
// 제네릭 타입은 static 메서드에 타입 매개변수를 사용할 수 없다.
// 제네릭 타입은 객체를 생성하는 시점에 타입이 정해지지만,
// static 메서드는 인스턴스 단위가 아니라 클래스 단위로 작동하기 때문에 제네릭 타입과는 무관하다.
// 따라서 static 메서드에 제네릭을 도입하려면 제네릭 메서드를 사용해야 한다.

    class Box<T> {
        T instanceMethod(T t) {}    // 가능
        static T staticMethod1(T t) {}  // 제네릭 타입의 T 사용 불가능
    }
// static은 객체 생성 이전 시점에 메모리에 올라간다.
// 따라서 인스턴스 생성 시 결정되는 T를 사용할 수 없다.

// - 메서드 타입 매개변수 제한 -
// 제네릭 메서드도 제네릭 타입과 마찬가지로 타입 매개변수를 제한할 수 있다.
// 다음 코드는 타입 매개변수를 Number로 제한했다. 따라서 Number와 그 자식만 받을 수 있다.
// 참고로 Integer, Double, Long과 같은 숫자 타입이 Number의 자식이다.

    public static <T extends Number> T numberMethod(T t) {}

    //GenericMethod.numberMethod("Hello");  // 컴파일 오류 Number의 자식만 입력 가능

// - 와일드카드 -

    static <T> void printGenericV1(Box<T> box) {} // 제네릭 메서드
    static void printWildcardV1(Box<?> box) {}  // 와일드카드
// 와일드카드는 제네릭 메서드와 거의 동일하다.
// 와일드카드가 제네릭 메서드보다 조금 더 단순하게 사용 가능
// 와일드카드를 일반상황에서 사용하고, 와일드카드만으로 해결이 안되는 경우 제네릭 메서드 사용

// 상한 와일드카드
    
    static void printWildcardV1(Box<? extends Animal> box) {}
// 기존 제네릭 메서드와 마찬가지로 상한 제한을 둘 수 있다.

// 하한 와일드카드
// 와일드카드는 상한 뿐만 아니라 하한도 지정할 수 있다.

    static void writeBox(Box<? super Animal> box) {}

    writeBox(objBox);
    writeBox(animalBox);
    // writeBox(dogBox);    // 하한이 Animal, 컴파일 오류
    // writeBox(catBox);    // 하한이 Animal, 컴파일 오류

// 참고
// 와일드카드는 제네릭 타입이나, 제네릭 메서드를 선언하는 것이 아니다.
// 이미 만들어진 제네릭 타입을 활용할 때 사용한다.

// 타입 이레이저
// 이레이저(eraser)는 지우개라는 뜻이다.
// 제네릭은 자바 컴파일 단계에서만 사용되고, 컴파일 이후에는 제네릭 정보가 삭제된다.
// .java에는 제네릭의 타입 매개변수가 존재하지만, 컴파일 이후인 자바 바이트코드.class에는 타입 매개변수가 존재하지 않는다.
// 타입 매개변수 제한의 경우 제한한 타입으로 코드를 변경한다.

// 타입 이레이저 방식의 한계
// 컴파일 이후에는 제네릭의 타입 정보가 존재하지 않는다.
// .class로 자바를 실행하는 런타임에는 우리가 지정한 Box<Integer>, Box<String>의 타입 정보가 모두 제거된다.
// 따라서 런타임에 타입을 활용하는 다음과 같은 코드는 작성할 수 없다.

    public class EraserBox<T> {

        public boolean instanceCheck(Object param) {
            return param instanceof T;
       }
    
        public void create() {
            return new T(); // 오류
        }
    }

// 여기서 T는 런타임에 모두 Object가 되어버린다.
// instanceof는 항상 Object와 비교하게 된다. 이렇게 되면 항상 참이 반환되는 문제가 발생한다.
// new T는 항상 new Object가 되어버린다. 개발자가 의도한 것과는 다른 결과가 되어버린다.
// 따라서 자바는 타입 매개변수에 instanceof와 new를 허용하지 않는다.