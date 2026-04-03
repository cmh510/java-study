// java.lang 패키지
// 자바가 기본으로 제공하는 라이브러리(클래스 모음) 중에 가장 기본이 되는 것.
// lang은 language(언어)의 준말, 자바 언어를 이루는 가장 기본이 되는 클래스들을 보관하는 패키지
// 대표적인 클래스들
    // Object: 모든 자바 객체의 부모 클래스
    // String: 문자열
    // Integer, Long, Double: 래퍼 타입, 기본형 데이터 타입을 객체로 만든 것
    // Class: 클래스 메타 정보
    // System: 시스템과 관련된 기본 기능들을 제공
// java.lang은 자바에서 가장 기본적인 클래스들이 들어 있어서 import 없이 바로 사용할 수 있다.

// Object 클래스
// 자바에서 모든 클래스의 최상위 부모 클래스는 항상 Object 클래스이며, 묵시적 상속을 받음.
// 쉽게 이야기해서 모든 클래스는 명시적으로 다른 부모를 상속하더라도, 결국 최상위에는 Object가 있다.
    // 묵시적: 개발자가 코드에 직접 기술하지 않아도 시스템 또는 컴파일러에 의해 자동으로 수행되는 것
    // 명시적: 개발자가 코드에 직접 기술해서 작동하는 것.

// 자바에서 Object 클래스가 최상위 부모 클래스인 이유
// 공통 기능 제공
    // toString() 객체의 정보를 제공
    // equals() 객체의 같음을 비교
    // getClass() 객체의 클래스 정보를 제공
    // 기타 여러가지 기능
// 다형성의 기본 구현
    // 부모는 자식을 담을 수 있고, Object는 모든 클래스의 부모 클래스이기에 모든 객체를 참조 가능.
    // Object 클래스는 다형성을 지원하는 기본적인 메커니즘 제공. 모든 자바 객체는 Object 타입으로 처리 가능.
    // 이는 다양한 타입의 객체를 통합적으로 처리할 수 있게 해줌.
    // 쉽게 이야기해서 Object는 모든 객체를 다 담을 수 있기에 타입이 다른 객체들을 어딘가에 보관해야 한다면 Object에 보관.

// Object의 다형성
// 장점

    action(dog) // main에서 dog 전달
    void action(Object obj = dog(Dog))  // Object는 자식인 Dog 타입 참조 가능.

    action(car) // main에서 car 전달
    void action(Object obj = car(Car)) // Object
// Object는 모든 객체의 부모이므로 어떤 객체든 매개변수로 받을 수 있다.
// 다만 Object 타입으로는 Object에 정의된 메서드만 직접 호출할 수 있다.

// 한계

    action(dog) // main에서 dog 전달
    private static void action(Object obj) {
        obj.sound();    // 컴파일 오류, Object는 sound()가 없음.
    }
// action() 메서드안에서 obj.sound()를 호출하면 오류가 발생한다.
// 매개변수인 obj는 Object 타입이기 때문이고, Object에는 sound() 메서드가 없다.(다운캐스팅으로 해결)

// Object 배열
// Object는 모든 타입의 객체를 담을 수 있기에 세상의 모든 객체를 담을 수 있는 배열을 만들 수 있다.
// Object는 여러 타입의 객체를 함께 보관할 수 있지만, 꺼낼 때는 구체 타입 정보가 부족해서 불편할 수 있다.

// Object가 없다면?
// Object가 없으면 모든 객체를 공통으로 다루는 기준 타입이 없어서, 서로 다른 클래스들을 통합적으로 처리하기 힘들다.
// 물론 Object가 없어도 직접 MyObject와 같은 클래스를 만들고 모든 클래스에서 직접 정의한 MyObject를 상속 받으면 됨.
// 하지만 하나의 프로젝트를 넘어서 전세계 모든 개발자가 비슷한 클래스를 만들 것이고,
// 서로 호환되지 않는 수 만큼 XxxObject들이 만들어질 것이다.

// Object의 나머지 메서드
// clone() -> 객체를 복사할 때 사용. 잘 사용하지 않음
// hashCode() -> equals()와 hashCode()는 종종 함께 사용됨. hashCode()는 컬렉션 프라임워크에서 자세히 배움.
// getClass() -> Class에서 배움.
// notify(), notifyAll(), wait() -> 멀티쓰레드용 메서드.

// toString()
// Object.toString() 메서드는 객체의 정보를 문자열 형태로 제공함.
// 디버깅과 로깅에 유용하게 사용됨.
// 이 메서드는 Object 클래스에 정의되므로 모든 클래스에서 상속받아 사용 할 수 있음.
// Object가 제공하는 toString() 메서드는 기본적으로 패키지를 포함한 객체의 이름과 객체의 참조값(해시코드)를 16진수로 제공.
    // 클래스 이름 + @ + 해시코드의 1진수 형태를 반환함.
    // ex) lang.object.toString.Parent@1ab3c

// println()과 toString()
// System.out.println(객체)는 내부적으로 객체의 toString() 결과를 사용해서 출력한다.
// 항상 직접 toString()을 부른다고 단정하기보다, 출력 시 문자열 표현으로 변환한다고 이해하면 됨.

// toString() 오버라이딩
// Object.toString() 메서드가 클래스 정보와 참조값을 제공하지만, 이 정보만으로는 객체의 상태를 적절히 나타내지 못함.
// 보통 toString()을 재정의(오버라이딩)해서 보다 유용한 정보를 제공하는 것이 일반적임.
// toString() 메서드는 IDE의 도움을 받아서 작성하는 것이 매우 편리.
    // generator 단축키: Alt+Insert(Windows/Linux)

// 참고 - 객체의 참조값 직접 출력
// toString()은 기본으로 객체의 참조값을 출력한다. 그런데 toString()이나 hashCode()를 재정의하면 객체의 참조값을 출력할 수 없다.
    // 기본 Object.toString()은 객체를 구분할 수 있는 문자열(클래스명 + 해시코드)을 반환한다.
    // 진짜 메모리 주소를 직접 보여주는 것은 아니다.
// 다음 코드를 사용하면 객체의 참조값을 출력할 수 있다.

    String refValue = Integer.toHexString(System.identityHashCode(dog1));
    System.out.println("refValue = " + refValue);

// equals() - 1. 동일성과 동등성
// Object는 동등성 비교를 위한 equals()메서드를 제공한다.


// 자바는 두 객체가 같다라는 표현을 2가지로 분리해서 제공한다.
    // 동일성(Identity): == 연산자를 사용해서 두 객체의 참조가 동일한 객체를 가리키고 있는지 확인
    // 동등성(Equality): equals() 메서드를 사용하여 두 객체가 논리적으로 동등한지 확인

// 단어 정리
// 동일: 완전히 같음을 의미
// 동등: 같은 가치나 수준을 의미하지만, 그 형태나 외관 등이 완전히 같지는 않을 수 있음.

// Object.equals() 메서드
    
    public boolean equals(Object obj) {
        return (this == obj);
    }
// Object가 기본으로 제공하는 equals()는 ==와 같은 기준(동일성 비교)을 사용한다.
// 따라서 동등성 비교를 사용하고 싶으면 equals() 메서드를 재정의(오버라이딩)해서 사용하면 된다.
    // 동등성을 위해 equals()를 오버라이딩했다면, 보통 hashCode()도 함께 오버라이딩해야 한다.
// 정확한 equals() 구현(오버라이딩)
// 대부분의 IDE는 정확한 equals() 코드를 자동으로 만들어준다.
    // generator 단축키: Alt + Insert(Windows/Linux)