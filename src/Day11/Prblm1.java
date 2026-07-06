package Day11;

/*Problem Statement
During the annual fest at Sitanshu’s college, students from different clubs were gathering for the opening ceremony.
Each student belonged to one of these clubs:
0 → Music Club
1 → Dance Club
2 → Photography Club
Unfortunately, the students were standing in a random order.
The event coordinator asked Sitanshu to arrange the lineup properly so that:
all Music Club students stand first
followed by Dance Club students
and finally Photography Club students
Help Sitanshu sort the club lineup in linear time.
Input Format :
The first line contains an integer N — number of students.
The second line contains N space-separated integers containing only 0, 1, and 2.
Output Format :
Print the sorted array.
Example
Input
6
2 0 2 1 1 0
Output
0 0 1 1 2 2
Explanation:
After arranging the students:
1. all Music Club (0) students come first
2. followed by Dance Club (1) students
3. followed by Photography Club (2) students
So the final arrangement becomes: 0 0 1 1 2 2
Constraints
1≤N≤100
Array contains only 0, 1, and 2
*/

import java.util.Scanner;

public class Prblm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int low = 0;
        int high = n-1;
        int curr = 0;
        while(curr<=high){
            if(arr[curr] == 0){
                int temp = arr[curr];
                arr[curr] = arr[low];
                arr[low] = temp;
                low++;
                curr++;
            }
            else if(arr[curr] == 2){
                int temp = arr[curr];
                arr[curr] = arr[high];
                arr[high] = temp;
                high--;
            }
            else{
                curr++;
            }
        }
        for(int num: arr){
            System.out.print(num+" ");
        }
    }
}
