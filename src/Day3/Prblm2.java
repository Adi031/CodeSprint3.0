package Day3;
import java.util.Scanner;

/*Problem Statement
Kavya wanted to decorate her hostel room wall with a creative alphabet design for the college fest.
This time, she decided to create a beautiful alphabet pattern using only uppercase English letters and stars (*).
The pattern rules are:
Print alphabets (A, B, C...) on both diagonals.
The alphabet printed depends on the row number.
Print * in all remaining positions.
Help Kavya print this stylish alphabet cross pattern.

Input Format
A single integer N — size of the pattern.

Output Format
Print the required alphabet pattern.*/

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//
        for(int i=0; i<n; i++){
            for (int j = 0; j < n; j++) {
                if(i==j || i+j == (n-1)){
                    System.out.print((char)(65+i)+" ");
                }
                else{
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
