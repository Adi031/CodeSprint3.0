package Day1;

import java.util.Scanner;
/* Problem Statement
After the final exams were over, Ritrisha received her marks for all subjects. While checking the report card,
she became curious to know something interesting. She wondered: “Did I score the same marks in any two subjects?”
Your task is to help Ritrisha determine whether there are any duplicate marks in her report card.*/

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        System.out.print("Marks = ");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }
        boolean [] duplicate = new boolean[101];
        for (int i = 0; i < n; i++) {
            if(duplicate[marks[i]]){
                System.out.println("YES");
                return;
            }
            duplicate[marks[i]] = true;
        }
        System.out.println("NO");

    }
}
