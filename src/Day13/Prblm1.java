package Day13;

/*Problem Statement
Apoorva receives an array that is already sorted except for a few misplaced elements.
She wants to choose a sorting algorithm that performs efficiently on such arrays.
Your task is to sort the array using the insertion process and determine how many shifts are performed during the sorting.
A shift occurs whenever an element moves one position to the right while inserting an element into its correct position.
Count every single-position right movement as one shift.
Input Format
First line contains integer N
Second line contains N integers
Output Format
Print the sorted array on the first line.
Print the total number of shifts performed on the second line.
Example
Input
6
1 2 4 5 3 6
Output
1 2 3 4 5 6
2
Explanation:
1. While inserting 3, the elements 5 and 4 shift one position to the right.
2. Hence, the total number of shifts performed is 2.
Constraints
1 ≤ N ≤ 100
0 ≤ arr[i] ≤ 10^9*/

import java.util.Scanner;
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=1; i<n; i++){
            nums[i] = sc.nextInt();
        }

        int count = 0;
        for(int i=0; i<n-1; i++){
            int  key = nums[i];
            int j = i-1;
            while(j >= 0 && nums[j] > key){
                nums[j+1] = nums[j];
                count++;
                j--;
            }
            nums[j+1] = key;
        }
        for(int num: nums){
            System.out.print(num+" ");
        }
        System.out.println();
        System.out.println(count);
    }
}
