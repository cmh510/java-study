// String
// String 클래스를 통해 문자열을 생성하는 방법은 2가지가 있다.

    String str1 = "hello";
    String str2 = new String("hello");
// 문자열 리터럴 사용: "hello";
// 객체 생성: new String("hello");

// String은 참조형이기에 문자열에 대한 참조값이 변수에 들어가게 된다.
// String은 불변 객체이기에 값을 변경할 수 없다.
    // 불변값을 사용하는 이유: 사이드 이펙트 및 문자열 풀 등.
        // 문자열 리터럴("hello")은 보통 자열 풀(String Pool)에 저장되어 재사용된다.
        // 반면 new String("hello")는 별도의 객체를 생성한다.
    // String은 불변이므로 값을 변경하는 것처럼 보이는 메서드도 실제로는 새 String을 반환한다.
        // 새 변수에 반환 받아야 함.
// String을 비교할 때에는 항상 equals(), 동등성을 사용하는 것이 좋다.
    // ==는 참조값 비교(동일성), equals()는 문자열 내용 비교(동등성)

// StringBuilder - 가변String
// StringBuilder는 내부 값을 변경할 수 있는 가변 객체다.
// 단일 스레드 환경에서 문자열을 많이 변경할 때 주로 사용한다.

    public class StringBuilderMain1_1 {

        public static void main(String[] args) {
            StringBuilder sb = new StringBuilder();
            sb.append("A");
            sb.append("B");
            sb.append("C");
            sb.append("D");
            System.out.println("sb = " + sb);
    
            sb.insert(4, "Java");
            System.out.println("insert = " + sb);
    
            sb.delete(4, 8);
            System.out.println("delete = " + sb);
    
            sb.reverse();
            System.out.println("reverse = " + sb);
    
            // StringBuilder -> String
            String string = sb.toString();
            System.out.println("string = " + string);
        }
    }
// 값의 변경이 모두 끝난 후 마지막에 String으로 다시 변경하는 것이 좋다.
// String string = sb.toString();

// String 최적화
// 자바 컴파일러는 문자열 리터럴을 더하는 부분을 자동으로 합쳐줌.
    // before: String helloWorld = "Hello, " + "World!";
    // after: String helloWorld = "Hello, World!";
// String 변수 최적화
// 문자열 변수의 경우 그 안에 어떤 값이 들어있는지 컴파일 시점에는 알 수 없기 때문에 단순하게 합칠 수 없다.
// String result = str1 + str2;
// 이런 경우 예를 들면 다음과 같이 최적화를 수행.
// String result = new StringBuilder().append(str1).append(str2).toString();
// 이렇듯 자바가 최적화를 처리해주기 때문에 지금처럼 간단한 경우에는 StringBuilder를 사용하지 않아도 된다.

// String 최적화가 어려운 경우
// 루프 안에서 문자열을 더하는 경우에는 최적화가 이루어지지 않음.

    public class LoopStringMain {

        public static void main(String[] args) {
            long startTime = System.currentTimeMillis();
            String result = "";
            for (int i = 0; i < 100000; i++) {
                result += "Hello Java ";
            }
            long endTime = System.currentTimeMillis();
    
            System.out.println("result = " + result);
            System.out.println("time = " + (endTime - startTime) + "ms");
        }
    }
// 다음과 같이 최적화 되기 때문이다.
// String result = "";
// for (int i = 0; i < 100000; i++) {
    // result = new StringBuilder().append(result).append("Hello Java ").toString();
    // }
// 반복문의 루프 내부에서는 최적화가 되는 것처럼 보이지만, 반복 횟수만큼 객체를 생성해야 한다.

// StringBuilder를 직접 사용하는 것이 더 좋은 경우
// 반복문에서 반복해서 문자를 연결할 때
// 조건문을 통해 동적으로 문자열을 조합할 때
// 복잡한 문자열의 특정 부분을 변경해야 할 때
// 매우 긴 대용량 문자열을 다룰 때

// 메서드 체이닝 - Method Chaining

    public class MethodChainingMain1 {

        public static void main(String[] args) {
            ValueAdder adder = new ValueAdder();
            adder.add(1);
            adder.add(2);
            adder.add(3);
    
            int result = adder.getValue();
            System.out.println("result = " + result);
        }
    }
// 원래는 이런식으로 하나 하나 적어야하지만 메서드 체이닝은 자기 자신의 값을 반환하기 때문에 이런식으로 쭉 한 번에 쓸 수 있다.

    public class MethodChainingMain3 {

        public static void main(String[] args) {
            ValueAdder adder = new ValueAdder();
            int result = adder.add(1).add(2).add(3).getValue();
            System.out.println("result = " + result);
        }
    }
// StringBuilder에서 문자열을 변경하는 대부분의 메서드도 메서드 체이닝 기법을 제공하기 위해 자기 자신을 반환한다.
// 예) insert(), delete(), reverse()

    public class StringBuilderMain1_2 {

        public static void main(String[] args) {
            StringBuilder sb = new StringBuilder();
            String string = sb.append("A").append("B").append("C").append("D")
                    .insert(4, "Java")
                    .delete(4, 8)
                    .reverse()
                    .toString();
            System.out.println("string = " + string);
        }
    }
