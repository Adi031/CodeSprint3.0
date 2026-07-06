package Day12;

/*Problem Statement
Hritika was working in her college science lab on a special temperature balancing machine.
The machine recorded both:
negative temperatures
positive temperatures
To stabilize the system, Hritika needed to find:
Two temperature values whose sum is closest to zero.
Help Hritika identify the required pair.

Input Format :
The first line contains an integer N — size of the array.
The second line contains N space-separated integers.
Output Format :
Print the pair whose sum is closest to zero.

Example
Input
N = 6
-8, -4, -1, 2, 10, 6
Output
-1 2
Explanation
Possible sum:
-1 + 2 = 1
The closest sum to zero is: 1
So one valid pair is: -1 2
Constraints
2≤N≤100
−10^5≤arr[i]≤10^5*/

import java.util.Arrays;
import java.util.Scanner;

public class Prblm1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] temperature = new int[n];
            for (int i = 0; i < n; i++) {
                temperature[i] = sc.nextInt();
            }
            Arrays.sort(temperature);
            int i = 0;
            int j = n - 1;
            int[] res = {temperature[i], temperature[j]};
            int sum = Math.abs(temperature[i] + temperature[j]);
            while (i < j) {
                int newSum = temperature[i] + temperature[j];
                if (Math.abs(newSum - 0) < sum) {
                    sum = Math.abs(newSum);
                    res[0] = temperature[i];
                    res[1] = temperature[j];
                }
                if (newSum < 0) {
                    i++;
                } else {
                    j--;
                }
            }
            System.out.println(res[0] + " " + res[1]);
        }
}
