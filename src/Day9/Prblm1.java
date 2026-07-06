package Day9;

/*Problem Statement
Abhishek was practicing coding problems for CodeSprint 3.0 when he discovered a strange number sequence.
The sequence was already sorted in increasing order, but it contained both:
negative numbers
positive numbers
Abhishek’s challenge was simple:
Square every number and print the resulting array in sorted order.
Help Abhishek complete the challenge.
Input Format :
The first line contains an integer N — the size of the array.
The second line contains N sorted integers.
Output Format :
Print the squared values in sorted order.

Example
Input
N = 5
-7 -3 2 3 11
Output
4 9 9 49 121
Explanation:
1. After squaring the numbers: 49 9 4 9 121
2. Sorting them gives: 4 9 9 49 121
Constraints
1≤N≤10^5
−10^4≤arr[i]≤10^4*/

import java.util.Scanner;

public class Prblm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] nums =  new int[n];
        for(int i=0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        int i= 0;
        int j= n-1;
        int k = n-1;
        int[] res = new int[n];
        while(i<=j){
            if(nums[i] <0){
                int first = nums[i]*nums[i];
                int second = nums[j]*nums[j];
                if(first>second){
                    res[k] = first;
                    i++;
                }
                else{
                    res[k] = second;
                    j--;
                }
                k--;
            }
            else{
                res[k] = nums[j]*nums[j];
                k--;
                j--;
            }
        }
        for(int x: res){
            System.out.print(x+" ");
        }
    }
}
