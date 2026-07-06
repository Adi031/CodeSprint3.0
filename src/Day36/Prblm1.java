package Day36;

/*Problem Statement
Riya is preparing the merit list of a national scholarship exam.
The student marks arrive in random order. She first sorts all marks in descending order to create the rank list. After that, several students ask for their rank based on their score.
Help Riya find the rank of each queried score. If the score does not exist, print "No Rank".
Input Format
First line contains integer N.
Second line contains N student marks.
Third line contains integer Q.
Next Q lines contain a score to search.
Output Format
For every query print:
Rank R
or
No Rank
Example
Input
N=6
450 390 500 470 420 350
Q=3
470
350
480
Output
Rank 2
Rank 6
No Rank
Explanation:
After sorting in descending order:
500 470 450 420 390 350
470 → Rank 2
350 → Rank 6
480 not present
Constraints
1 ≤ N ≤ 100000
1 ≤ Q ≤ 100000
0 ≤ Marks ≤ 1000*/

import  java.util.*;

public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Integer[] marks = new Integer[n];

        for(int i=0; i<n; i++){
            marks[i] = sc.nextInt();
        }

        Arrays.sort(marks, Collections.reverseOrder());

        HashMap<Integer, Integer> rankMap = new HashMap<>();

        for(int i=0; i<n; i++){
            rankMap.put(marks[i], i+1);
        }

        int q = sc.nextInt();
        while(q-- >0){
            int score = sc.nextInt();
            if(rankMap.containsKey(score)){
                System.out.println("Rnak "+ rankMap.get(score));
            }
            else{
                System.out.println("No Rank");
            }
        }
    }
}
