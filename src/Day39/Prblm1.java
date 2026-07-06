package Day39;

/*Problem Statement
Aarohi has been invited to solve the Royal Chessboard Challenge. The king presents her with an N × N chessboard and asks her to place N queens on it.
However, there is one rule: no two queens can attack each other. In chess, a queen can attack another queen if they are in the same row, same column, or same diagonal.
Help Aarohi find all possible valid arrangements of the queens on the chessboard.
Input Format
The first line contains a single integer N, representing the size of the chessboard.
Output Format
Print all possible valid arrangements of the N queens.
Represent each arrangement as N strings, where:
'Q' denotes a queen.
'.' denotes an empty cell.
If no valid arrangement exists, print -1.
Example
Input
4
Output
.Q..
...Q
Q...
..Q.
..Q.
Q...
...Q
.Q..
Explanation
For a 4 × 4 chessboard, there are exactly two valid ways to place 4 queens such that no two queens share the same row, column, or diagonal.
One arrangement is:
.Q..
...Q
Q...
..Q.
The other arrangement is:
..Q.
Q...
...Q
.Q..
Hence, these are the valid solutions.
Constraints
1 ≤ N ≤ 9*/

import java.util.*;

public class Prblm1 {
    static int n;
    static char[][] board;
    static boolean[] col;
    static boolean[] diag1;
    static boolean[] diag2;
    static boolean found = false;

    static void solve(int row){
        if(row == n){
            found = true;
            for(int i=0; i<n; i++){
                System.out.println(new String(board[i]));
            }
            System.out.println();
            return;
        }
        for(int c=0; c<n; c++){
            int d1 = row-c+n-1;
            int d2 = row+c;

            if(!col[c] && !diag1[d1] && !diag2[d2]){
                board[row][c] = 'Q';
                col[c] = diag1[d1] = diag2[d2] = true;
                solve(row+1);
                board[row][c]= '.';
                col[c] = diag1[d1] = diag2[d2] = false;
            }
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        board = new char[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(board[i],'.');
        }

        col = new boolean[n];
        diag1 = new boolean[2*n-1];
        diag2 = new boolean[2*n-1];

        solve(0);
        if(!found){
            System.out.println(-1);
        }
    }
}
