package Day12;

/*Problem Statement
A biotechnologist Shreyansh is working in a company named GenomeShield.It is researching dangerous virus mutations using long DNA sequences.
Shreyansh observed that certain highly stable virus structures form perfectly symmetrical genetic patterns.
These patterns read exactly the same from left to right and right to left.
To speed up medical research, he needs software that can quickly identify the largest symmetrical DNA segment inside a given sequence.
Since the DNA strings can be extremely large, the algorithm must work efficiently even for sequences containing millions of characters.
Your task is to help Shreyansh and the research team find the longest palindromic substring in the DNA sequence.
Input Format :
A single string S representing the DNA sequence.
Output Format :
Print the longest symmetrical DNA segment.
If multiple longest substrings exist, print any one of them.
Example
Input
S = aacxyzyxdef
Output
xyzyx
Explanation
In the sample:
"xyzyx" reads the same from both directions.
No longer palindromic substring exists.
Constraints
1 ≤ length of S ≤ 10^4
The string S contains only lowercase English letters ('a'–'z')*/

import java.util.Scanner;

public class Prblm2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String dna = sc.next();
        if(dna.length()==0){
            System.out.println("");
            return;
        }
        int start = 0;
        int end = 0;

        for(int i=0; i<dna.length(); i++){
            int len1 = expand(dna,i,i);
            int len2 = expand(dna,i,i+1);

            int len = Math.max(len1,len2);
            if(len > end-start+1){
                start = i - (len-1)/2;
                end = i+ len/2;
            }
        }

        System.out.println(dna.substring(start,end+1));
    }

    public static int expand(String str, int left, int right){
        while(left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)){
            left--;
            right++;
        }
        return right - left - 1;
    }
}