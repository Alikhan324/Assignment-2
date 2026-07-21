import java.util.*;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.nextLine();

        String[] studentsStr = sc.nextLine().trim().split(" ");
        String[] samsasStr = sc.nextLine().trim().split(" ");

        int[] students = new int[studentsStr.length];
        for (int i = 0; i < students.length; i++) {
            students[i] = Integer.parseInt(studentsStr[i]);
        }

        int[] samsas = new int[samsasStr.length];
        for (int i = 0; i < samsas.length; i++) {
            samsas[i] = Integer.parseInt(samsasStr[i]);
        }

        int countRound = 0;
        int countSquare = 0;
        for (int pref : students) {
            if (pref == 0) countRound++;
            else countSquare++;
        }

        int i = 0;
        while (i < samsas.length) {
            if (samsas[i] == 0 && countRound > 0) {
                countRound--;
                i++;
            } else if (samsas[i] == 1 && countSquare > 0) {
                countSquare--;
                i++;
            } else {
                break;
            }
        }

        System.out.println(countRound + countSquare);
    }
}