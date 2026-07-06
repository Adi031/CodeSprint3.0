package Day15;

/*Problem Statement
Shalini is developing a leaderboard system for CodeSprint 3.0.
The platform stores thousands of usernames submitted by participants.
To make the leaderboard more interesting, Shalini decides to rank usernames using a special set of rules:
Usernames with a higher number of vowels should appear first.
If two usernames have the same number of vowels, the shorter username should appear first.
If there is still a tie, the lexicographically smaller username should appear first.
Help Shalini sort the usernames according to these rules.
Input Format
The first line contains an integer N — the number of usernames.
The next N lines contain a username each.
Output Format
Print the usernames in the required sorted order, one username per line.
Example
Input
5
alex
asish
aaron
john
elena
Output
aaron
elena
alex
asish
john
Explanation:
1. aaron and elena each contain 3 vowels.
2. Since their lengths are equal, lexicographical order is used, so aaron comes before elena.
3. alex and asish each contain 2 vowels.
4. alex has a shorter length, so it appears before asish.
Constraints
1 ≤ N ≤ 100
1 ≤ length of username ≤ 100
*/


import java.util.Arrays;
import java.util.Scanner;

public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String [] names = new String[n];
        for(int i=0; i<n; i++){
            names[i] = sc.next();
        }
        Arrays.sort( names, (a , b)->{
            int vowelsA = countVowels(a);
            int vowelsB = countVowels(b);
            // if vowel count is more
            if(vowelsA != vowelsB){
                return vowelsB-vowelsA;
            }
            // if lenght is shorter
            if(a.length() != b.length()){
                return a.length() - b.length();
            }
            // lexicograpgical order
            return a.compareTo(b);
        });

        for(String name: names){
            System.out.println(name);
        }
    }
    static int countVowels(String name){
        int count = 0;
        for(int i=0; i<name.length(); i++){
            char ch = name.charAt(i);
            if(ch =='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count;
    }
}
