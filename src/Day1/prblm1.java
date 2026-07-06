package Day1;

import java.util.Scanner;

/*Problem Statement
During an adventure in an ancient kingdom, Jagrit discovered a magical pathway filled with glowing energy stones. Each stone had a number written on it.
However, some stones had lost their power and showed the number 0.
The kingdom’s wizard gave Jagrit a task:
“Move all the powerless stones (0s) to the end of the pathway while keeping the order of the active stones exactly the same.”
Help Jagrit rearrange the stones correctly.*/

public class prblm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int[] stones = new int[n];
        System.out.print("Elements = ");
        for (int i = 0; i < n; i++) {
            stones[i] = sc.nextInt();
        }
        int j = 0;
        for (int i = 0; i < n; i++) {
            if(stones[i]!=0){
                stones[j] = stones[i];
                j++;
            }
        }
        while(j<n){
            stones[j] = 0;
            j++;
        }
        for(int element: stones){
            System.out.print(element);
        }
    }
}
