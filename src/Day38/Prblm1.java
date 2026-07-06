package Day38;

/*Problem Statement
While exploring an abandoned research facility, Dwiti discovers a mysterious keypad used to unlock a secret vault. Each digit on the keypad is mapped to a set of letters, just like a traditional mobile phone keypad.
The vault can only be opened by trying every possible letter combination that can be formed from the given sequence of digits.
Help Dwiti generate all possible letter combinations corresponding to the given digit string.
Input Format
The first line contains a string D, representing the sequence of digits.
The digits are between 2 and 9.
Output Format
Print all possible letter combinations that can be formed from the given digit string.
Print the combinations in any order.
Example
Input
23
Output
ad ae af bd be bf cd ce cf
Explanation:
The digit 2 maps to {a, b, c} and the digit 3 maps to {d, e, f}.
Combining one letter from each digit produces:
ad
ae
af
bd
be
bf
cd
ce
cf
Hence, these are all the possible combinations.
Constraints
1 ≤ |D| ≤ 4
D[i] ∈ {'2', '3', '4', '5', '6', '7', '8', '9'}*/

import java.util.*;
public class Prblm1 {
    static String[] map = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };
    static List<String> result = new ArrayList<>();

    static void backtrack(String digits, int index, StringBuilder current){
        if(index == digits.length()){
            result.add(current.toString());
            return;
        }

        String letters = map[digits.charAt(index) - '0'];

        for(char ch : letters.toCharArray()){
            current.append(ch);
            backtrack(digits, index+1, current);
            current.deleteCharAt(current.length() - 1);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String digits = sc.next();
        backtrack(digits,0,new StringBuilder());

        System.out.println(String.join(" ",result));
    }
}
