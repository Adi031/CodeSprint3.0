package Day39;

/*Problem Statement
While exploring an ancient temple, Tamanna discovers a mysterious stone tablet engraved with a grid of letters. According to an old legend, a secret message is hidden inside the grid.
The message can be formed by starting from any cell and moving to adjacent cells (up, down, left, or right). However, the same cell cannot be used more than once while forming the message.
Help Tamanna determine whether the given word exists in the grid.
Input Format
The first line contains two integers N and M, representing the number of rows and columns in the grid.
The next N lines each contain M characters representing the grid.
The last line contains a string W, representing the word to be searched.
Output Format
Print YES if the word exists in the grid.
Otherwise, print NO.
Example
Input
3 4
A B C E
S F C S
A D E E
ABCCED
Output
YES
Explanation
The word ABCCED can be formed by moving through adjacent cells:
A → B → C → C → E → D
Each cell is used only once, so the word exists in the grid.
Hence, the answer is: YES
Constraints
1 ≤ N, M ≤ 6
1 ≤ |W| ≤ 15
The grid contains only uppercase English letters.*/

import java.util.*;
public class Prblm2 {
    static int n, m;
    static char[][] grid;
    static String word;

    static boolean dfs(int r, int c, int idx){
        if(idx == word.length())
            return true;

        if(r<0 || c<0 || r>=n || c>=m)
            return false;

        if(grid[r][c] != word.charAt(idx))
            return false;

        char temp = grid[r][c];
        grid[r][c] = '#';

        boolean found = dfs(r+1, c, idx+1)||
                dfs(r-1, c, idx+1)||
                dfs(r, c+1, idx+1)||
                dfs(r, c-1, idx+1);
        grid[r][c] = temp;
        return found;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        grid = new char[n][m];

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                grid[i][j] = sc.next().charAt(0);
            }
        }

        word = sc.next();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(dfs(i,j,0)){
                    System.out.println("YES");
                    return;
                }
            }
        }

        System.out.println("NO");
    }
}
