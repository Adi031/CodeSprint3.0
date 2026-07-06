package Day8;

/*Problem Statement
Rahul’s professor has a very strange attendance rule during coding lectures. Every student’s roll number is checked in binary form before class begins.
The professor says:
If the binary representation of a roll number contains an odd number of ON bits (1s), the student must answer questions in class today
Otherwise, the student is considered safe.
Rahul has been asked to quickly identify which students are:
ANSWER
or SAFE
Help him automate the process before the professor starts calling names.

Input Format :
First line contains an integer N
Second line contains N space-separated integers representing roll numbers
Output Format :
For every roll number, print:
ANSWER
or SAFE
on a new line.
    Example
    Input -
    4
    3 5 8 7
    Output -
    SAFE
    SAFE
    ANSWER
    ANSWER
Explanation:
1. 3 → 11 → 2 ON bits → SAFE
2. 5 → 101 → 2 ON bits → SAFE
3. 8 → 1000 → 1 ON bit → ANSWER
4. 7 → 111 → 3 ON bits → ANSWER
Constraints
1 ≤ N ≤ 10^5
0 ≤ arr[i] ≤ 10^9*/

import java.util.Scanner;

public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int rno = sc.nextInt();
            int count = 0;
            while(rno > 0){
                rno = rno & (rno-1);
                count++;
            }
            if(count %2 == 0){
                System.out.println("SAFE");
            }
            else{
                System.out.println("ANSWER");
            }
        }
    }
}
