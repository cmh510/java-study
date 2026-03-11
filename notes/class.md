// class 안에 들어가는 변수: 필드 또는 멤버 변수
class Student {
    String name;    // 멤버 변수
    int age;        // 멤버 변수
    int grade;      // 멤버 변수
}
// 클래스는 관례상 대문자로 시작, 낙타 표기법 사용
// 예): Student, User, MemberService

// new Student()로 만들어진 실체를 객체(인스턴스)라고 함.
// student1은 객체 자체가 아니라, 객체를 가리키는 참조값(주소)을 가진 변수임.

// 객체 사용 : .(점, dot)으로 필드 접근/값 대입/조회
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        
        student1.name = "학생1";
        student1.age = 15;
        student1.grade = 90;

        System.out.println("이름:" + student1.name + " 나이:" + student1.age + " 성적:" + student1.grade);
    }
}

// Student[] students = new Student[2];
// 는 Student 객체 2개가 만들어지는 것이 아닌
// Student를 가리킬 참조칸 2개가 만들어지는 것.

// 변형문제: Student 출력 로직을 printInfo() 메서드로 이동
// 핵심: Main은 객체 생성/값 세팅만, 출력은 student.printInfo()로 호출
// 배운 점: 인스턴스 메서드는 객체.메서드() 형태로 호출
// 실수: public static void main(String[] args) 시그니처 필요