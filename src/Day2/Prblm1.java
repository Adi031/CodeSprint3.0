package Day2;
import java.util.Scanner;

/*Problem Statement
Nitin is a huge cricket fan and never misses a match. During the IPL season, his professor assigns him n batting scores
from different matches. Nitin notices that some players scored more than the team's average. He wants to find exactly
how many players beat the team average so he can argue with his friends about who the real MVP is.
Your task is to help Nitin determine how many players scored strictly above the average of all n scores.

Input Format-
1. The first line contains an integer N — the number of players.
2. The second line contains N space-separated integers representing each player's score.

Output Format-
Print a single integer — the count of players who scored strictly above the average.*/

public class Prblm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        int sum = 0;
        System.out.print("Sores = ");
        for(int i=0; i<n; i++){
            scores[i] = sc.nextInt();
            sum += scores[i];
        }

        int avg = sum/n;
        int count = 0;
        for(int score: scores){
            if(score > avg){
                count++;
            }
        }System.out.println(count);
    }
}

