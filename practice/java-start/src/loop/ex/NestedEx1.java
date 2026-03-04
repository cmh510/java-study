package loop.ex;

public class NestedEx1 {

    static void main() {
        for (int i = 1; i < 10; i++)
            for (int j = 1; j < 10; j++)
                System.out.println(i + " * " + j + " = " + i * j);
    }
}
