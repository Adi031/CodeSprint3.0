package Day38;

/*Problem Statement
Mehak works at a massive logistics warehouse. A batch of heavy machinery just arrived, each labeled with a unique serial number. Due to a shipping error, the items were unloaded in a completely random order. Mehak needs to organize them into sequential batches. To plan her warehouse space, she needs to know the length of the longest consecutive sequence of serial numbers present in the shipment. Help Mehak find this length. The algorithm must run in strictly O(N) time.
Input Format
The first line contains an integer N, representing the number of machinery items.
The second line contains N space-separated integers representing the unsorted serial numbers.
Output Format
Print a single integer representing the length of the longest consecutive elements sequence.
Example
Input
6
100 4 200 1 3 2
Output
4
Explanation:
1. The sorted version of the array would be [1, 2, 3, 4, 100, 200].
2. The longest consecutive sequence of serial numbers is [1, 2, 3, 4].
3. Therefore, its length is 4. Hence, the answer is: 4
Constraints
0 ≤ N ≤ 10^5
-10^9 ≤ serial_numbers[i] ≤ 10^9*/

import java.util.*;
public class Prblm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            set.add(sc.nextInt());
        }

        int longest = 0;
        for(int num: set){
            if(!set.contains(num-1)){
                int currentNum = num;
                int length = 1;

                while(set.contains(currentNum +1)){
                    currentNum++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        System.out.println(longest);
    }
}
