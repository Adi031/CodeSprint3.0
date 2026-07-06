package Day13;

/*Problem Statement
Mounit's company, ChatClean, is a popular messaging platform that processes millions of user messages every day.
Many users accidentally type extra spaces at the beginning, end, or between words. Before displaying messages in a clean format, ChatClean applies the following rules:
Reverse the order of the words.
Remove unnecessary spaces.
Keep exactly one space between consecutive words.
Remove leading and trailing spaces.
Given a string S, help Mounit format the message correctly.
Input Format
A single line containing the string S.
Output Format
Print the formatted string after reversing the order of the words.
Example
Input
the sky is blue
Output
blue is sky the
Explanation:
1. The words in the message are: "the", "sky", "is", "blue".
2. Reversing their order gives: "blue is sky the".
3. Any extra spaces are removed, and only a single space is kept between words.
Constraints
1 ≤ |S| ≤ 10^5
S consists only of uppercase letters, lowercase letters, digits, and spaces.
A word is defined as a maximal sequence of non-space characters.
S contains at least one word.*/

import java.util.Scanner;

public class Prblm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String mssg = sc.nextLine();

        StringBuilder res = new StringBuilder();
        int i = mssg.length()-1;
        while(i>=0){
            while(i>=0 && mssg.charAt(i) == ' '){
                i--;
            }
            if(i<0){
                break;
            }
            int end = i;
            while(i>=0 && mssg.charAt(i)!= ' '){
                i--;
            }
            int start = i+1;
            if(res.length() > 0){
                res.append(" ");
            }

            for(int j=start; j<=end; j++){
                res.append(mssg.charAt(j));
            }
        }
        System.out.println(res.toString());
    }
}
