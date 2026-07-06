package Day2;

import java.util.Scanner;

public class prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        System.out.print("Amounts = ");
        for(int i=0; i<n; i++){
            int num = sc.nextInt();
            if(largest < num){
                secondLargest = largest;
                largest = num;
            }
            else if(secondLargest < num && num != largest){
                secondLargest = num;
            }

        }
        System.out.println(secondLargest);
    }
}
