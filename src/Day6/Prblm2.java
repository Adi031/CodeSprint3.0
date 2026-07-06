package Day6;
import java.util.Scanner;

/*Problem Statement
Prateek discovered an ancient energy grid hidden beneath the CodeSprint 3.0 arena.
The grid contains magical power values arranged in a square matrix.
According to the ancient rule:
The grid is considered stable only if the sum of both diagonals is equal.
Prateek wants to check whether the energy grid is stable or not.
Help him determine the result.

Input Format :
The first line contains an integer N — the size of the square grid.
The next N lines contain N integers each representing the grid values.
Output Format :
Print "YES" if the sum of both diagonals is equal.
Otherwise, print "NO".

    Example -
    Input -
    N = 3
    1 2 3
    4 5 6
    7 8 1
    Output -
    NO
Explanation
Main diagonal sum = 1 + 5 + 1 = 7
Secondary diagonal sum = 3 + 5 + 7 = 15

Constraints
1≤N≤50
−10^3≤arr[i][j]≤10^3*/
public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int diag1 = 0;
        int diag2 = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                if (i == j) {
                    diag1 += val;
                }
                if (i + j == n - 1) {
                    diag2 += val;
                }
            }
        }
        if (diag1 == diag2) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
