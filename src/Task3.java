import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> shelf = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int op = sc.nextInt();

            if (op == 1) {
                int disk = sc.nextInt();
                shelf.add(0, disk); // сол жақтан қою
            } else if (op == 2) {
                int disk = sc.nextInt();
                shelf.add(disk); // оң жақтан қою (соңына)
            } else if (op == 3) {
                System.out.println(shelf.get(0)); // сол жақтан алу
                shelf.remove(0);
            } else if (op == 4) {
                System.out.println(shelf.get(shelf.size() - 1)); // оң жақтан алу
                shelf.remove(shelf.size() - 1);
            }
        }
    }
}