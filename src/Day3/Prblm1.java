package Day3;
import java.util.Scanner;

/*Problem Statement
Ansuman recently joined as a volunteer at his college tech fest.
At the main entrance, a digital security system checks a sequence of alarm codes before allowing entry.
The system follows one important rule:
No two consecutive alarm codes should be identical.
If the same code appears back-to-back, the system raises an alert.
Help Ansuman determine:
If no adjacent elements are the same → print "VALID"
Otherwise → print "INVALID" along with the first index where repetition occurs.

Input Format
The first line contains an integer N — the number of alarm codes.
The second line contains N space-separated integers representing the alarm codes.

Output Format
Print "VALID” if no two adjacent elements are equal.
Otherwise, print: "INVALID index"*/

public class Prblm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int prev = sc.nextInt();
        for (int i = 1; i < n; i++) {
            int curr = sc.nextInt();
            if (curr == prev) {
                System.out.println("INVALID " + i);
                return;
            }
            prev = curr;
        }
        System.out.println("VALID");
    }
}
