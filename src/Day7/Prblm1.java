package Day7;

import java.util.Scanner;

/*Problem Statement
Soumyadip discovered an ancient magical portal hidden inside a forgotten temple.
The portal activates only when two secret words are perfectly balanced.
According to the ancient rule:
Two strings are considered compatible if they are anagrams of each other.
Two strings are called anagrams if:
they contain the same characters
and each character appears the same number of times
Help Soumyadip determine whether the magical portal will activate.
Input Format -
The first line contains a string S1
The second line contains a string S2
Output Format -
Print "YES" if the strings are anagrams.
Otherwise, print "NO".
    Example
    Input :
    listen
    silent
    Output :
    YES
Explanation: Both strings contain the same characters with the same frequency (l, i, s, t, e, n), so the portal activates successfully.
Constraints
1 ≤ ∣S1∣,∣S2∣ ≤ 10^5
*/
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String word1 = sc.next();
        String word2 = sc.next();
        if(word1.length() != word2.length()){
            System.out.println("NO");
            return;
        }
        int[] count = new int[26];
        for (int i = 0; i < word1.length(); i++) {
             count[word1.charAt(i) -'a']++;
             count[word2.charAt(i) -'a']--;
        }
        for(int num: count){
            if (num!= 0){
                System.out.println("NO");
                return ;
            }
        }
        System.out.println("YES");
    }
}
