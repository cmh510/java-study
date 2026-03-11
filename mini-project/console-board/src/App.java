import java.util.Scanner;

public class App {

    private final Scanner sc = new Scanner(System.in);
    private final PostRepository postRepo = new PostRepository();

    public static void main(String[] args) {
        new App().run();
    }

    private void run() {
        while (true) {
            printMenu();
            int choice = readMenu();

            if (choice == 0) {
                System.out.println("종료합니다.");
                break;
            }

            handleMenu(choice);
        }
    }

    private void printMenu() {
        System.out.println("\n=== 콘솔 게시판 ===");
        System.out.println("1) 글쓰기");
        System.out.println("2) 글목록");
        System.out.println("0) 종료");
        System.out.print("선택: ");
    }

    private int readMenu() {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("숫자를 입력하세요: ");
        }
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    private void handleMenu(int choice) {
        switch (choice) {
            case 1 -> createPost();
            case 2 -> listPosts();
            default -> System.out.println("잘못된 메뉴입니다.");
        }
    }

    private void createPost() {
        System.out.print("제목: ");
        String title = sc.nextLine();
        System.out.print("내용: ");
        String content = sc.nextLine();

        Post saved = postRepo.save(title, content);
        System.out.println("저장 완료! (id=" + saved.id + ")");
    }

    private void listPosts() {
        System.out.println("\n--- 글목록 ---");
        Post[] posts = postRepo.findAll();
        int count = postRepo.getCount();

        if (count == 0) {
            System.out.println("(글이 없습니다)");
            return;
        }

        for (int i = 0; i < count; i++) {
            Post p = posts[i];
            System.out.println(p.id + ") " + p.title);
        }
    }
}
