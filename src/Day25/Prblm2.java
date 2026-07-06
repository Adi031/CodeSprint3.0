package Day25;

/*Problem Statement
Shagun is coordinating a placement drive at her college. The attendance sheet is represented as a long string S, where each character denotes a student from a particular department.
To start the interview process, the company requires that a group contains all the departments listed in another string T. The order of the departments does not matter, but every distinct department in T must be present in the selected group.
Help Shagun find the smallest continuous segment of the attendance sheet that contains all the characters of T. If no such segment exists, print -1.
Input Format
The first line contains a string S, representing the attendance sheet.
The second line contains a string T, representing the required departments.
Output Format
Print the smallest continuous substring of S that contains all the characters of T.
If no such substring exists, print -1.
Example
Input
S = ADOBECODEBANC
T = ABC
Output
BANC
Explanation:
The company requires representatives from departments A, B, and C.
Among all possible continuous groups in the attendance sheet, "BANC" is the shortest segment that contains all the required departments.
Hence, the answer is:
BANC
Constraints
1 ≤ |S| ≤ 10⁵
1 ≤ |T| ≤ |S| ≤ 10⁵
Both strings consist of English letters (uppercase and lowercase)*/

import java.util.*;

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();

        if(s.length() < t.length()){
            System.out.println(-1);
            return;
        }
        Map<Character, Integer> need = new HashMap<>();
        for(char c: t.toCharArray()){
            need.put(c, need.getOrDefault(c,0)+1);
        }

        Map<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for(int right = 0; right<s.length(); right++){
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c,0)+1);
            if(need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()){
                formed++;
            }
            while(left<=right && formed == required){
                if(right-left+1 < minLen){
                    minLen = right-left+1;
                    start = left;
                }
                char ch = s.charAt(left);
                window.put(ch, window.get(ch) -1);

                if(need.containsKey(ch) && window.get(ch) < need.get(ch)){
                    formed --;
                }

                left++;
            }
        }

        if(minLen == Integer.MAX_VALUE){
            System.out.println(-1);
        }
        else{
            System.out.println(s.substring(start, start+minLen));
        }
    }
}
