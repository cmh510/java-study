// 자바 예외 처리1 - 예외 계층
// 자바는 프로그램 실행 중에 발생할 수 있는 예상치 못한 상황, 즉 예외(Exception)를 처리하기 위한 메커니즘을 제공한다.
// 이는 프로그램의 안정성과 신뢰성을 높이는 데 중요한 역할을 한다.

// 자바의 예외 처리 키워드
// try, catch, finally, throw, throws

// 예외를 다루기 위한 예외 처리용 객체들을 제공한다.
// Object: 자바에서 기본형을 제외한 모든 것의 객체다. 예외도 객체이다.
    // 모든 객체의 최상위 부모는 Object이므로 예외의 최상위 부모도 Object이다.
// Throwable: 최상위 예외이다. 하위에 Exception과 Error가 있다.
// Error: 메모리 부족이나 심각한 시스템 오류와 같이 애플리케이션에서 복구가 불가능한 시스템 예외이다.
    // 애플리케이션 개발자는 이 예외를 잡으려고 해서는 안된다.
// Exception 체크 예외
    // 애플리케이션 로직에서 사용할 수 있는 실질적인 최상위 예외이다.
    // Exception과 그 하위 예외는 모두 컴파일러가 체크하는 체크 예외이다. 단 RuntimeException은 예외로 한다.
// RuntimeException: 언체크 예외, 런타임 예외
    // 컴파일러가 체크 하지 않는 언체크 예외이다.
    // RuntimeException과 그 자식 예외는 모두 언체크 예외이다.
    // RuntimeException의 이름을 따라서 RuntimeException과 그 하위 언체크 예외를 런타임 예외라고 많이 부른다.

// 체크 예외 vs 언체크 예외(런타임 제외)
// 체크 예외는 발생한 예외를 개발자가 명시적으로 처리해야 한다. 그렇지 않으면 컴파일 오류가 발생한다.
// 언체크 예외는 개발자가 발생한 예외를 명시적으로 처리하지 않아도 된다.
// 체크 예외: 예외를 잡아서 처리하지 않으면 항상 throws 키워드를 사용해서 던지는 예외를 선언해야 한다.
// 언체크 예외: 체크 예외와 기본적으로 동일하다.
    // 차이가 있다면 예외를 던지는 throws를 선언하지 않고, 생략할 수 있다. 생략한 경우 자동으로 예외를 던진다.

// 주의
// 상속 관계에서 부모 타입은 자식을 담을 수 있다. 이 개념이 예외 처리에도 적용이 된다. 상위 예외를 catch로 잡으면 그 하위 예외까지 함께 잡는다.
// 따라서 애플리케이션 로직에서는 Throwable 예외를 잡으면 안되는데, 앞서 이야기한 잡으면 안되는 Error 예외도 함께 잡을 수 있기 때문이다.
// 애플리케이션 로직은 이런 이유로 Exception부터 필요한 예외로 생각하고 잡으면 된다.

// 예외 기본 규칙
// 예외가 발생하면 잡아서 처리하거나, 처리할 수 없으면 밖으로 던져야한다.
// 예외를 잡거나 던질 때 지정한 예외뿐만 아니라 그 예외의 자식들도 함께 처리할 수 있다.
    // 예를 들어서 Exception을 catch로 잡으면 그 하위 예외들도 모두 잡을 수 있다.
    // 예를 들어서 Exception을 throws로 던지면 그 하위 예외들도 모두 던질 수 있다.
// 참고: 예욀르 처리하지 못하고 계속 던지면 어떻게 될까?
    // 자바 main() 밖으로 예외를 던지면 예외 로그를 출력하면서 시스템이 종료된다.

// 언체크 예외의 장단점
// 언체크 예외는 예외를 잡아서 처리할 수 없을 때, 예외를 밖으로 던지는 throws 예외를 생략할 수 있다.
// 이것 때문에 장점과 단점이 동시에 존재한다.
// 장점: 신경쓰고 싶지 않은 언체크 예외를 무시할 수 있다.
// 체크 예외의 경우 처리할 수 없는 예외를 밖으로 던지려면 항상 throws 예외를 선언해야 하지만, 언체크 예외는 이 부분을 생략할 수 있다.
// 단점: 언체크 예외는 개발자가 실수로 예외를 누락할 수 있다. 반면에 체크 예외는 컴파일러를 통해 에외 누락을 잡아준다.

// 정리
// 체크 예외와 언체크 예외의 차이는 에외를 처리할 수 없을 때 예외를 밖으로 던지는 부분에 있다.
// 이 부분을 필수로 선언해야 하는가 생략할 수 있는가의 차이다.

// 예외 처리 도입5 - finally
// 자바는 어떤 경우라도 반드시 호출되는 finally 기능을 제공한다.

    try {
        // 정상 흐름
    } catch (Exception e) {
        // 예외 흐름
    } finally {
        // 반드시 호출해야 하는 마무리 흐름
    }
// try ~ catch ~ finally 구조는 정상 흐름, 예외 흐름, 마무리 흐름을 제공한다.
// 여기서 try를 시작하기만 하면, finally 코드 블럭은 어떤 경우라도 반드시 호출된다.
// 심지어 try, catch 안에서 잡을 수 없는 예외가 발생해도 finally는 반드시 호출된다.

// 예외 계층
// 예외를 단순히 오류 코드로 분류하는 것이 아니라, 예외를 계층화해서 다양하게 만들면 더 세밀하게 예외를 처리할 수 있다.
// NetworkClientExceptionV3: NetworkClient에서 발생하는 모든 예외는 이 예외의 자식이다.
    // ConnectExceptionV3: 연결 실패시 발생하는 예외이다. 내부에 연결을 시도하는 address를 보관한다.
    // SendExceptionV3: 전송 실패시 발생하는 예외이다. 내부에 전송을 시도한 데이터인 sendData를 보관한다.

// 예외를 계층화하면 다음과 같은 장점이 있다.
// 자바에서 예외는 객체이다. 따라서 부모 예외를 잡거나 던지면, 자식 예외도 함께 잡거나 던질 수 있다. 예를 들어서
    // NetworkClientExceptionV3 예외를 잡으면 그 하위인 ConnectExceptionV3, SendExceptionV3 예외도 함께 잡을 수 있다.
    // 특정 예외를 잡아서 처리하고 싶으면 ConnectExceptionV3, SendExceptionV3와 같은 하위 예외를 잡아서 처리하면 된다.

    try {
        client.connect();
        client.send(data);
    } catch (ConnectExceptionV3 e) {
        System.out.println("[연결 오류] 주소: " + e.getAddress() + ", 메시지: " + e.getMessage());
    } catch (SendExceptionV3 e) {
        System.out.println("[전송 오류] 전송 데이터: " + e.getSendData() + ", 메시지: " + e.getMessage());
    } finally {
        client.disconnect();
    }
// 활용

    try {
        client.connect();
        client.send(data);
    } catch (ConnectExceptionV3 e) {        // 하위
        System.out.println("[연결 오류] 주소: " + e.getAddress() + ", 메시지: " + e.getMessage());
    } catch (NetworkClientExceptionV3 e) {  // 상위
        System.out.println("[네트워크 오류] 메시지: " + e.getMessage());
    } catch (Exception e) {                 // 최상위
        System.out.println("[알 수 없는 오류] 메시지: " + e.getMessage());
    } finally {
        client.disconnect();
    }
// 여러 예외를 한 번에 잡는 기능
// 다음과 같이 |를 사용해서 여러 예외를 한 번에 잡을 수 있다.

    try {
        client.connect();
        client.send(data);
    } catch (ConnectExceptionV3 | SendExceptionV3 e) {
        System.out.println("[연결 또는 전송 오류] 주소: , 메시지: " + e.getMessage());
    } finally {
        client.disconnect();
    }

// try-with-resources
    // 애플리케이션에서 외부 자원을 사용하는 경우 반드시 외부 자원을 해제해야 한다.
    // 따라서 finally 구문을 반드시 사용해야 한다.
// try에서 외부 자원을 사용하고, try가 끝나면 외부 자원을 반납해야 하는 패턴이 반복되면서
// 자바에서는 Try with resources라는 편의 기능을 자바 7에서 도입했다.
// 이름 그대로 try 에서 자원을 함께 사용한다는 뜻이고 여기서 자원은 try가 끝나면 반드시 종료해서 반납해야 하는 외부 자원을 뜻한다.
// 이 기능을 사용하려면 먼저 AutoCloseable 인터페이스를 구현해야 한다.

    package java.lang;

    public interface AutoCloseable {
        void close() throws Exception;
    }
// 이 인터페이스를 구현하면 Try with resources를 사용할 때 try가 끝나는 시점에 close()가 자동으로 호출된다.
// 다음과 같이 Try with resources 구문을 사용하면 된다.

    try(Resource resource = new Resource()) {
        // 리소스를 사용하는 코드
    }

// Try with resources 장점
// 리소스 누수 방지
    // 모든 리소스가 제대로 닫히도록 보장한다. 실수로 finally 블록을 적지 않거나,
    // finally 블록 안에서 자원 해제 코드를 누락하는 문제들을 예방할 수 있다.
// 코드 간결성 및 가독성 향상
    // 명시적인 close() 호출이 필요 없어 코드가 더 간결하고 읽기 쉬워진다.
// 스코프 범위 한정
    // 예를 들어 리소스로 사용되는 client 변수의 스코프가 try 블럭 안으로 한정된다. 따라서 코드 유지보수가 더 쉬워진다.
// 조금 더 빠른 자원 해제
    // 기존에는 try -> catch -> finally로 catch 이후에 자원을 반납했다.
    // Try with resources 구분은 try 블럭이 끝나면 즉시 close()를 호출한다.