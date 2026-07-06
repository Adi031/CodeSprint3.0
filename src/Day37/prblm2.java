package Day37;

/*Problem Statement
Vikram manages a chain of retail stores and is analyzing daily profit and loss statements. The daily revenue changes are recorded as an array of integers, where positive numbers are profits and negative numbers are losses. Vikram’s investors want to know how many times the business achieved exactly a specific target net revenue, K, over a continuous sequence of days. Help Vikram find the total number of continuous subarrays whose sum exactly equals K. You must solve this in O(N) time complexity.
Input Format
The first line contains two space-separated integers, N (the total number of days) and K (the target net revenue).
The second line contains N space-separated integers representing the daily revenue array.
Output Format:
Print a single integer representing the total number of continuous segments (subarrays) that sum to exactly K.
Example
Input
5 3
1 -1 5 -2 3
Output
3
Explanation:
The target revenue is 3. There are exactly 3 continuous segments in the array that sum to 3:
1. [1, -1, 5, -2] (1 - 1 + 5 - 2 = 3)
2. [5, -2] (5 - 2 = 3)
3. [3] (3 = 3) Hence, the answer is: 3
Constraints
(1 ≤ N ≤ 10^5)
(-1000 ≤ array[i] ≤ 1000)
(-10^7 ≤ K ≤ 10^7)*/

import java.util.*;

public class prblm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        HashMap<Long, Integer> map = new HashMap<>();

        long prefixSum = 0;
        long count = 0;
        map.put(0L,1);
        for(int i=0; i<n; i++){
            prefixSum += sc.nextInt();
            count += map.getOrDefault(prefixSum-k, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum,0)+1);
        }
        System.out.print(count);
    }
}
