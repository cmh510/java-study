// 다형성
// 하나의 객체를 여러 타입(부모 타입들)으로 참조할 수 있는 성질

// 다형적 참조
// 부모 타입의 변수는 자신은 물론이고, 자식 타입까지 참조 가능
// 만약 손자가 있다면 손자, 그 하위 타입도 참조 가능.
    Parent poly1 = new Parent();
    Parent poly2 = new Child();
    Parent poly3 = new Grandson();

// 만약 poly.childMethod() 를 호출하면 참조변수의 타입을 기준으로 호출 가능한 메서드를 확인함.
// poly의 타입이 Parent면, 컴파일 시점에 Parent에 정의된 멤버만 호출 가능하다고 봄.
// 그래서 childMethod()가 Child에만 있으면 컴파일 오류가 남.
// Parent는 최상위 부모, 상속 관계는 부모로만 찾아서 올라갈 수 있음.

// 이럴 때 호출하는 타입을 자식인 Child 타입으로 변경하면 메서드 호출 가능.
// 한계: 부모 타입 변수는 자식 객체를 참조할 수 있지만, 자식 타입 변수는 부모 객체를 바로 참조할 수 없다.
    Parent parent = new Child(): // 부모는 자식을 담을 수 있음.
    Parent parent = child // Child child 변수: 부모는 자식을 담을 수 있음.
    Child child = (Child) poly;
//    Child child = poly  // Parent poly 변수: 자식은 부모를 담을 수 없음.

// 캐스팅의 종류
// 업캐스팅: 자식 타입을 부모 타입으로 바꾸는 것, 보통 자동변환됨(명시 안하는 걸 권장)
    Parent parent = new Child();
// 다운캐스팅: 부모 타입을 자식으로 바꾸는 것, 명시적 캐스팅이 필요하고, 잘못하면 런타임 오류 발생
    Child child = (Child) parent;

// instanceof: 참조변수가 특정 타입의 인스턴스인지 확인하는 연산자.
    // 다운캐스팅 전에 안전성 확인용으로 자주 사용
    if (parent instanceof Child) {
        Child child = (Child) parent;
    }

// 메서드 오버라이딩
// 오버라이딩 된 메서드는 항상 우선권을 가짐.
// 만약 자식에서도 오버라이딩 하고 손자에서도 같은 메서드를 오버라이딩을 하면,
// 손자의 오버라이딩 메서드가 우선권을 가짐. 더 하위 자식의 오버라이딩 메서드가 우선권을 가짐.