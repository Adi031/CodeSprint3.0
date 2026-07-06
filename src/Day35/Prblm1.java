package Day35;

/*Problem Statement
Subhajeet's college is distributing scholarships based on student performance.
However, the dean has introduced a special eligibility rule:
A student qualifies for a scholarship only if the sum of all scores strictly smaller than their score is at least K.
Help Subhajeet determine how many students qualify for the scholarship.
Input Format
First line contains two integers N and K
Second line contains N space-separated integers representing student scores
Output Format
Print a single integer representing the number of students who qualify for the scholarship.
Example
Input
5 60
10 20 30 40 50
Output
2
Explanation:
1. After sorting the scores: 10 20 30 40 50
2. For score 40, the sum of all smaller scores is: 10 + 20 + 30 = 60
3. For score 50, the sum of all smaller scores is: 10 + 20 + 30 + 40 = 100
4. Both satisfy the condition: Sum of smaller scores ≥ 60
5. Therefore, the number of eligible students is: 2
Constraints
1 ≤ N ≤ 10^5
0 ≤ Score[i] ≤ 10^9
0 ≤ K ≤ 10^15*/

import java.util.*;

public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        long k = sc.nextLong();

        long[] scores = new long[n];
        for(int i=0; i<n; i++){
            scores[i] = sc.nextLong();
        }

        Arrays.sort(scores);
        long prefixSum = 0;
        long eligibleCount = 0;

        int i=0 ;
        while(i<n){
            int j = i;

            while(j<n && scores[j] == scores[i]) {
                j++;
            }

            int frequency = j-i;

            if(prefixSum >= k){
                eligibleCount += frequency;
            }

            prefixSum += scores[i] * frequency;

            i = j;
        }
        System.out.println(eligibleCount);
    }
}

