package classStudent;

class Student {
    String name;
    int age;
    int grade;

    void printInfo() {
        System.out.println("이름:" + name + " 나이:" + age + " 성적" + grade);
    }
}
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "학생1";
        student1.age = 15;
        student1.grade = 90;

        student1.printInfo();
    }
}

