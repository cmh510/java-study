package scanner.ex;

public class ChangeVarEx {

    static void main() {
        int a = 10;
        int b = 20;
        int temp;

        temp = a; // 10
        a = b;
        b = temp;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
