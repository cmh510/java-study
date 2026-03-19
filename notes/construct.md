// 생성자 - 특징
// 1) 생성자는 메서드와 비슷하지만 다음과 같은 차이가 있다.
// 2) 생성자의 이름은 클래스 이름과 같아야 함. 따라서 첫 글자도 대문자로 시작함.
// 3) 생성자는 반환 타입이 없다. 비워두어야 함.
// 이외에는 메서드와 같음.

// 생성자 - 호출
// new 생성자이름(생성자에 맞는 인수 목록)
// new 생성자이름(생성자에 맞는 인수 목록)

// 기본 생성자
// 1) 매개변수가 없는 생성자를 기본 생성자라 함.
// 2) 클래스에 생성자가 하나도 없으면 자바 컴파일러는 매개변수가 없고, 작동하는 코드가 없는 기본 생성자를 자동으로 만들어줌.
// 3) 생성자가 하나라도 있으면 자바는 기본 생성자를 만들지 않음.

// this
// 멤버 변수와 메서드의 매개변수의 이름이 같다면?
// 멤버 변수 보다 매개변수가 코드 블럭의 더 안쪽에 있기 때문에 매개변수가 우선순위를 가짐.
// initMember(String name) 메서드 안에서 name이라고 적으면 매개변수에 접근하게 됨.
// 멤버 변수에 접근하려면 앞에 this.를 붙인다. this는 인스턴스 자신의 참조값을 가리킴.

// this()
// 생성자 안에서 중복되는 부분을 this()라는 기능을 사용하여
// 생성자 내부에서 자신의 생성자를 호출할 수 있다.

// this() 규칙
// - this()는 생성자에서만 사용 가능.
// - this()는 생성자 코드의 첫줄에만 사용 가능.

    public MemberConstruct(String name, int age) {
        this.name = name;
        this.age = age;
        this.grade = 50;
    }

    public MemberConstruct(String name, int age, int grade) {
        System.out.println("생성자 호출 name = " + name + ", age = " + age + ", grade = " + grade);
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

// --------------------------------------------------------

    public MemberConstruct(String name, int age) {
        this(name, age, 50);
    }
    
    public MemberConstruct(String name, int age, int grade) {
        System.out.println("생성자 호출 name = " + name + ", age = " + age + ", grade = " + grade);
        this.name = name;
        this.age = age;
        this.grade = grade;
    }