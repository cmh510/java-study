// 패키지
// 패키지를 사용하는 경우 항상 코드 첫줄에 package pack과 같이 패키지 이름을 적어주어야 함.
// 참고) package ...;는 소스 파일의 첫 비주석 줄에 와야 함.
// 뜻: 파일 맨 위에 주석은 와도 됨.

    package pack;
    
    public class PackageMain1 {
    
        public static void main(String[] args) {
            Data data = new Data();
            pack.a.User user = new pack.a.User();
        }
    }

// 사용자와 같은 위치: PackageMain1과 Data는 같은 pack이라는 패키지에 소속되어 있음.
// 이렇게 같은 패키지에 있는 경우에는 패키지 경로를 생략해도 됨.

// 사용자와 다른 위치: packageMain1과 User는 서로 다른 패키지임.
// 이렇게 패키지가 다르면 pack.a.User와 같이 패키지 전체 경로를 포함해서 클래스를 적어주어야 함.

// 패키지 - import
// 코드에서 첫줄에는 package를 사용하고, 다음 줄에는 import를 사용할 수 있음.
// import를 사용하면 다른 패키지에 있는 클래스를 가져와서 사용할 수 있음.
// 참고로 특정 패키지에 포함된 모든 클래스를 포함해서 사용하고 싶으면 import 시점에 *을 사용하면 됨.
// import pack.a.*; 는 pack.a 바로 아래 클래스만 가져옴.
// 예) pack.a.sub.User 같은 하위 패키지까지는 안 가져옴.

    package pack;
    
    // import pack.a.User;
    import pack.a.*;
    
    public class PackageMain2 {
        public static void main(String[] args) {
            Data data = new Data();
            User user = new User();
        }
    }

// 클래스 이름 중복
// 클래스 이름이 같아도 패키지 이름으로 구분해서 같은 이름의 클래스를 사용 가능.

    package pack;
    
    import pack.a.User;
    
    public class PackageMain3 {
    
        public static void main(String[] args) {
            User userA = new User();
            pack.b.User userB = new pack.b.User();
        }
    }

// 같은 이름의 클래스가 있다면, import는 둘 중 하나만 선택할 수 있음.
// 이때는 자주 사용하는 클래스를 import하고 나머지를 패키지를 포함한 전체 경로를 적어주면 됨.
// import를 사용하지 않고 둘 다 전체 경로를 적어주는 것도 가능.

// 패키지 규칙
// 패키지의 이름과 위치는 폴더(디렉토리) 위치와 같아야 함. (필수)
// 패키지 이름은 모두 소문자를 사용함. (관례)
// 패키지 이름의 앞 부분에는 회사의 도메인 이름을 거꾸로 사용함. (관례)
// - 예를 들어, com.company.myapp과 같이 사용함.
    // 이 부분은 필수 아님. 하지만 많은 외부 라이브러리가 함께 사용되면 같은 패키지 안에 같은 클래스 이름이 존재할 수 있음.
    // 도메인은 전 세계적으로 유일한 이름이라 충돌 방지.
    // 내가 만든 애플리케이션을 다른 곳에 공유하지 않고, 직접 배포(사용)한다면 보통 문제가 되지 않음.
    // 내가 오픈소스나 라이브러리를 만들어서 외부에 제공한다면 꼭 지키는 것이 좋음.

