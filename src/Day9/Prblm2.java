package Day9;

/*Problem Statement
Sagnik recently joined a streaming platform as a junior recommendation engineer.
His task is to improve the platform’s suggestion system by grouping users who watch similar types of shows.
To do this, the system looks at the starting letters of all the series names watched by a user.If several series names begin with the same sequence of characters, that sequence helps the platform identify similar interests.
Your job is to help Sagnik find the Longest Common Prefix among all the given series names.
Input Format :
First line contains integer N
Next N lines contain series names
Output Format :
Print the longest common prefix.

Example
Input
N = 3
moneyheistseason1
moneyheistseason2
moneyheistdocumentary
Output
moneyheist
Explanation:
1. All three strings start with "moneyheist".
2. Characters stop matching after "moneyheist", so it becomes the longest common prefix.
Constraints
1 ≤ N ≤ 10^4*/

import java.util.Scanner;

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String prefix = sc.nextLine();
        for(int i=1; i<n; i++){
            String str = sc.nextLine();
            while(!str.startsWith(prefix)){
                prefix = prefix.substring(0,prefix.length()-1);
                if(prefix.isEmpty()){
                    break;
                }
            }
        }
        System.out.println(prefix);
    }
}
