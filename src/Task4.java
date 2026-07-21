import java.util.*;

public class Task4 {

    static void insertAtBottom(ArrayList<Integer> stack, int item) {
        if (stack.isEmpty()) {
            stack.add(item);
            return;
        }
        int top = stack.remove(stack.size() - 1);
        insertAtBottom(stack, item);
        stack.add(top);
    }

    static void reverse(ArrayList<Integer> stack) {
        if (stack.isEmpty()) return;
        int top = stack.remove(stack.size() - 1);
        reverse(stack);
        insertAtBottom(stack, top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> stack = new ArrayList<>();

        while (sc.hasNextInt()) {
            stack.add(sc.nextInt());
        }

        reverse(stack);

        for (int i = 0; i < stack.size(); i++) {
            System.out.print(stack.get(i) + " ");
        }
    }
}