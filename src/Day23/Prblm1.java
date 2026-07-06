package Day23;

/*
Problem Statement
Anish is working on a weather monitoring system for his college research project.
Every day, temperature readings are recorded and stored in an array. To analyze weather fluctuations, Anish frequently receives queries asking for a specific range of days.
For each query [L, R], he wants to find:
Highest Temperature − Lowest Temperature
within that range.
Since the number of queries can be very large, your solution should answer each query efficiently.
Help Anish process all the queries.
Input Format
The first line contains an integer N — the number of temperature readings.
The second line contains N space-separated integers representing the temperatures.
The third line contains an integer Q — the number of queries.
The next Q lines each contain two integers L and R, representing a query range (0-indexed).
Output Format
For each query, print: maximum temperature in the range - minimum temperature in the range on a new line.
Example
Input
8
15 20 10 25 18 30 12 22
3
1 4
2 6
0 7
Output
15
20
20
Explanation:
Query 1: [1, 4]
Elements: 20 10 25 18
Maximum = 25
Minimum = 10
Answer: 25 - 10 = 15
Query 2: [2, 6]
Elements: 10 25 18 30 12
Maximum = 30
Minimum = 10
Answer: 30 - 10 = 20
Query 3: [0, 7]
Elements: 15 20 10 25 18 30 12 22
Maximum = 30
Minimum = 10
Answer: 30 - 10 = 20
Constraints
1≤N≤100
−10^9≤temperature[i]≤10^9
1≤Q≤10^5
0≤L≤R<
*/

import java.util.*;
public class Prblm1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int maxLog = (int)(Math.log(n)/Math.log(2))+1;

        int[][] stMin = new int[n][maxLog];
        int[][] stMax = new int[n][maxLog];

        for(int i=0; i<n; i++){
            stMin[i][0] = arr[i];
            stMax[i][0] = arr[i];
        }

        for(int j=1; j<maxLog; j++){
            for(int i=0; i+(1<<j)<=n; i++){
                stMin[i][j] = Math.min(stMin[i][j-1],stMin[i+(1<<(j-1))][j-1]);
                stMax[i][j] = Math.max(stMax[i][j-1],stMax[i+(1<<(j-1))][j-1]);
            }
        }

        int[] log = new int[n+1];
        for(int i=2; i<=n; i++){
            log[i] = log[i/2] +1;
        }
        int q = sc.nextInt();
        while(q-- > 0){
            int L = sc.nextInt();
            int R = sc.nextInt();

            int len = R-L+1;
            int k = log[len];
            int minVal = Math.min(stMin[L][k],stMin[R-(1<<k)+1][k]);

            int maxVal = Math.max(stMax[L][k],stMax[R-(1<<k)+1][k]);

            System.out.println(maxVal - minVal);
        }
    }
}
