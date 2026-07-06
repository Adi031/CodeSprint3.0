package Day11;

/*Problem Statement
Namita is managing the leaderboard for her college coding contest, where participants are ranked based on their scores.
Each participant has:
a name
a score
The leaderboard must be sorted in increasing order of scores.
However, there is one important rule:
If two participants have the same score, their original relative order in the input must remain unchanged.
To maintain fairness, Namita uses a sorting method that repeatedly compares adjacent participants and swaps them only when the left participant has a higher score.
Help Namita generate the final stable leaderboard.
Input Format :
The first line contains an integer N — the number of participants.
The next N lines each contain: a string Name and an integer Score
Output Format :
Print the reordered leaderboard in increasing order of scores.
Each line should contain: Name Score
    Example
    Input
    5
    Aman 50
    Riya 30
    Kabir 50
    Neha 20
    Aryan 30
    Output
    Neha 20
    Riya 30
    Aryan 30
    Aman 50
    Kabir 50
Explanation:
1. The leaderboard is sorted in increasing order of scores.
2. Riya 30 stays before Aryan 30 because equal scores are not swapped.
3. Aman 50 also remains before Kabir 50 for the same reason.
4. Swapping happens only when: leftScore > rightScore, making the sorting stable.
Constraints
1 ≤ N ≤ 100
0 ≤ Score ≤ 10^6
1 ≤ length of Name ≤ 50
Names contain only uppercase and lowercase English letters without spaces*/
import java.util.Scanner;

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String [] names = new String[n];
        int [] scores = new int[n];
        for(int i=0; i<n; i++){
            names[i] = sc.next();
            scores[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            boolean swapped = false;
            for(int j=1; j<n-i; j++){
                if(scores[j]<scores[j-1]){
                    int tempScore = scores[j];
                    scores[j] = scores[j-1];
                    scores[j-1] = tempScore;
                    String tempName = names[j];
                    names[j] = names[j-1];
                    names[j-1] = tempName;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
        for(int i=0; i<n; i++){
            System.out.println(names[i] + " " + scores[i]);
        }
    }
}
