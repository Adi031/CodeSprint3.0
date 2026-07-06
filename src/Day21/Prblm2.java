package Day21;

import java.util.Scanner;

/*Problem Statement
Aryan was preparing for a coding competition and came across an ancient mathematical formula known as the Fibonacci Sequence.
Curious about how recursion works, he decided to write a recursive function to calculate Fibonacci numbers. However, he got confused while defining the recursive relationship and asked for your help.
Help Aryan find the N-th Fibonacci number using recursion.
The Fibonacci sequence is defined as:
F(0) = 0
F(1) = 1
F(N) = F(N - 1) + F(N - 2) for N ≥ 2
Input Format
The first line contains a single integer N.
Output Format
Print the N-th Fibonacci number.
Example
Input
7
Output
13
Explanation:
1. The Fibonacci sequence begins as: 0, 1, 1, 2, 3, 5, 8, 13, ...
2. The 7-th Fibonacci number is 13.
Constraints
0 ≤ N ≤ 40*/

public class Prblm2 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int ans = fib(n);
            System.out.println(ans);
        }
        static int fib(int n) {
            if (n == 0 || n == 1) {
                return n;
            }
            return fib(n - 1) + fib(n - 2);
        }
}
