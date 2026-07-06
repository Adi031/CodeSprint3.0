package Day7;

/*Problem Statement
Marutwan was working on a secret communication system for CodeSprint 3.0.
During transmission, some signals were repeated continuously because of a network glitch.
As a result, the received message contained many consecutive repeating characters.
To make the message shorter and easier to process, Marutwan decided to compress the signal using this rule:
Replace consecutive repeating characters with: character + count
Help Marutwan generate the compressed signal.
Input Format :
A single string S containing lowercase English letters.
Output Format :
Print the compressed string.

    Example
    Input -
    aaabbcccc
    Output -
    a3b2c4
Explanation:
1. a appears 3 times consecutively → a3
2. b appears 2 times consecutively → b2
3. c appears 4 times consecutively → c4
So the compressed string becomes: a3b2c4

Constraints
1 ≤ ∣S∣ ≤ 10^5 */

import java.util.Scanner;

public class Prblm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String signal = sc.next();
        char prev = signal.charAt(0);
        int count = 1;
        StringBuilder ans = new StringBuilder();
        for(int i=1; i<signal.length(); i++){
            char curr = signal.charAt(i);
            if(prev == curr){
                count++;
            }
            else{
                ans.append(prev).append(count);
                count = 1;
                prev = curr;
            }
        }
        ans.append(prev).append(count);
        System.out.println(ans);
    }
}
