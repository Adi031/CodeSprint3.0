package Day10;

import java.util.Arrays;
import java.util.Scanner;

/*Problem Statement
While exploring an ancient temple, Poulam discovered a mysterious treasure chest protected by a magical number lock.
The lock opens only when:
Three numbers from the given list add up exactly to the target value K.
If such a triplet exists, the treasure chest unlocks successfully.
Help Poulam determine whether the treasure can be opened.
Input Format :
The first line contains an integer N — the number of values.
The second line contains N space-separated integers.
The third line contains an integer K — the target value.
Output Format :
Print "YES" if any triplet sum equals K.
Otherwise, print "NO".

Example
Input
N = 6
1 4 6 8 10 45
K = 22
Output
YES
Explanation:
1. The numbers 4, 8, and 10 form a triplet whose sum is 22.
2. Since a valid triplet exists, the treasure lock opens and hence the output is "YES".
Constraints
1 ≤ N ≤ 100
−10^4 ≤ arr[i] ≤ 10^4
−10^4 ≤ K ≤ 10^4*/
public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] nums = new int[n];
        for(int i=0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        Arrays.sort(nums);
        boolean found = false;
        for(int i=0; i<n-2; i++){
            int s = i+1;
            int e = n-1;
            while(s<e){
                int sum = nums[i] + nums[s] + nums[e];
                if(sum == k){
                    found = true;
                    break;
                }
                else if(sum < k){
                    s++;
                }
                else{
                    e--;
                }
            }
            if(found){
                break;
            }
        }
        if(found){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
