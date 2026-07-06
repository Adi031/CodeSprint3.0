package Day22;

/*Problem Statement
Deep beneath the KIIT campus lies a mysterious underground maze filled with hidden passages and dead ends.
While exploring the maze, Adyashree discovered that only a few routes lead to the treasure room. Every open path can branch into multiple directions, making it difficult to determine all possible ways to reach the destination.
Help Adyashree find all valid paths from the entrance to the treasure room using recursion and backtracking.
The maze is represented as a binary matrix where:
1 represents an open path.
0 represents a blocked path.
Adyashree starts at position (0, 0) and must reach the treasure room at (N - 1, N - 1).
A cell can be visited at most once in a single path.
Input Format
The first line contains an integer N — the size of the maze.
The next N lines contain N space-separated integers representing the maze.
Output Format
Print all valid paths from the start to the destination.
Use the following characters to represent movements:
D → Down
L → Left
R → Right
U → Up
Print each valid path on a new line.
If no path exists, print -1.
Example
Input
N = 4
1 0 0 0
1 1 0 1
1 1 0 0
0 1 1 1
Output
DDRDRR
DRDDRR
Explanation:
Starting from (0, 0), there are two distinct routes that reach the destination (3, 3) without passing through blocked cells.
These paths are represented by the movement sequences:
DDRDRR
DRDDRR
Constraints
1 ≤ N ≤ 8
*/

import java.util.Scanner;
public class Prblm2{
    static boolean found = false;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] maze = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                maze[i][j] = sc.nextInt();
            }
        }
        printAllPaths("",0,0,maze);
        if(!found){
            System.out.println(-1);
        }

    }

    static void printAllPaths(String p, int r, int c, int[][] maze){
        if(maze[r][c] == 0){
            return;
        }
        if(r == maze.length-1 && c == maze[0].length-1){
            found = true;
            System.out.println(p);
            return;
        }
        maze[r][c] = 0;
        if(r < maze.length -1 ){
            printAllPaths(p+"D",r+1,c,maze);
        }
        if(c > 0){
            printAllPaths(p+"L",r,c-1,maze);
        }
        if(c < maze[0].length-1){
            printAllPaths(p+"R",r,c+1,maze);
        }
        if(r > 0){
            printAllPaths(p+"U",r-1,c,maze);
        }

        maze[r][c] = 1;
    }
}
