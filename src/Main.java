
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> todos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("==== ToDoメニュー ====");
            System.out.println("1: タスク追加");
            System.out.println("2: タスク一覧");
            System.out.println("3: タスク削除");
            System.out.println("4: 終了");
            System.out.print("番号を入力: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("追加するタスク: ");
                String task = scanner.nextLine();
                todos.add(task);
            }

            else if (choice == 2) {
                System.out.println("---- タスク一覧 ----");
                for (int i = 0; i < todos.size(); i++) {
                    System.out.println(i + ": " + todos.get(i));
                }
            }

            else if (choice == 3) {
                System.out.print("削除する番号: ");
                int index = scanner.nextInt();
                todos.remove(index);
            }

            else if (choice == 4) {
                System.out.println("終了します");
                break;
            }
        }
    }
}