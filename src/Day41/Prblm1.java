package Day41;

/*Problem Statement
Chandan is exploring a ruined ziggurat and discovers a rectangular stone tablet covered in glowing runes. The tablet is represented as an M x N matrix of integers. To decode the hidden ancient message, Chandan must read the runes in a continuous zigzag diagonal pattern. He must start from the top-left corner, move up-and-right until hitting an edge, then move down-and-left until hitting an edge, alternating this pattern until he reaches the bottom-right corner. Help Chandan output the decoded sequence.
Input Format
The first line contains two space-separated integers, M (rows) and N (columns).
The next M lines each contain N space-separated integers representing the matrix of runes.
Output Format
Print a single line of space-separated integers representing the zigzag diagonal traversal.
Example
Input
3 3
1 2 3
4 5 6
7 8 9
Output
1 2 4 7 5 3 6 8 9
Explanation:
The matrix is read in diagonal stripes:
Diagonal 0 (up): 1
Diagonal 1 (down): 2, 4
Diagonal 2 (up): 7, 5, 3
Diagonal 3 (down): 6, 8
Diagonal 4 (up): 9
Hence, the answer is: 1 2 4 7 5 3 6 8 9
Constraints
1 ≤ M, N ≤ 10^3
1 ≤ M × N ≤ 10^6
1 ≤ matrix[i][j] ≤ 10^5
*/

import java.util.*;
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] mat = new int[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        StringBuilder ans = new StringBuilder();

        for(int d=0; d<m+n-1; d++){
            if(d%2 == 0){
                int row = Math.min(d,m-1);
                int col = d-row;

                while(row>=0 && col<n){
                    ans.append(mat[row][col]).append(" ");
                    row--;
                    col++;
                }
            }
            else{
                int col = Math.min(d,n-1);
                int row = d-col;
                while(col>=0 && row<m){
                    ans.append(mat[row][col]).append(" ");
                    row++;
                    col--;
                }
            }
        }
        System.out.print(ans.toString().trim());
    }
}
