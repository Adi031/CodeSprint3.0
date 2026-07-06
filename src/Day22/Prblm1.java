package Day22;

/*Problem Statement
Ankita created a magical coding screen that had a unique way of solving problems. Whenever she clicked "Run", the screen automatically split a problem into two smaller versions of itself.
The process continued recursively until each part contained only a single element. The screen then combined these smaller parts step by step to produce the final solution.
Help Ankita sort the given numbers using the Divide & Conquer approach.
Input Format
The first line contains an integer N.
The second line contains N space-separated integers representing the array.
Output Format
Print the sorted array in ascending order.
Elements should be separated by a single space.
Example
Input
6
8 3 1 7 0 10
Output
0 1 3 7 8 10
Explanation:
The array is repeatedly divided into smaller subarrays until each subarray contains a single element.
These subarrays are then merged in sorted order to obtain the final sorted array:
0 1 3 7 8 10
Constraints
1 ≤ N ≤ 10⁵
-10⁹ ≤ Array[i] ≤ 10⁹*/

import java.util.Scanner;
public class Prblm1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0; i<n; i++){
            nums[i] = sc.nextInt();
        }
        mergeSort(nums,0,n);
        for(int i=0; i<n; i++){
            System.out.print(nums[i]+" ");
        }
    }

    static void mergeSort(int [] nums, int s, int e){
        if(e-s == 1){
            return;
        }
        int mid = (s+e)/2;
        mergeSort(nums, s, mid);
        mergeSort(nums, mid, e);
        merge(nums, s, mid, e);
    }

    static void merge(int [] nums,int s, int m, int e ){
        int i = s;
        int j = m;
        int k = 0;
        int[] merged = new int[e-s];
        while(i < m && j <e){
            if(nums[i]<=nums[j]){
                merged[k] = nums[i];
                i++;
            }
            else{
                merged[k] = nums[j];
                j++;
            }
            k++;
        }

        while(i<m){
            merged[k] = nums[i];
            i++;
            k++;
        }
        while(j<e){
            merged[k] = nums[j];
            j++;
            k++;
        }
        for(int r = 0; r < merged.length; r++){
            nums[s+r] = merged[r];
        }
    }
}
