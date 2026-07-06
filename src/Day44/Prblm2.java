package Day44;

/*Problem Statement
A health department Manager Tulika is organizing an emergency vaccination campaign across N remote villages connected by two-way roads.
Due to limited refrigeration, the vaccine carrier can visit each village only once before the vaccines expire. The carrier may start from any village and end at any village, but every village must be visited exactly once.
Given the road network, determine whether such a vaccination route exists.
Input Format
The first line contains two integers N and M, where:
N is the number of villages.
M is the number of two-way roads.
The next M lines each contain two integers u and v, indicating a road connecting village u and village v.
Output Format
Print MISSION POSSIBLE if there exists a route that visits every village exactly once. Otherwise, print MISSION FAILED
Example
Input
N = 5
M = 6
Roads =
1 2
2 3
3 4
4 5
1 3
2 5
Output
MISSION POSSIBLE
Explanation:
The health worker can travel as follows: 1 → 2 → 3 → 4 → 5
Every village is visited exactly once.
Constraints
2 ≤ N ≤ 18
1 ≤ M ≤ N(N−1)/2
1 ≤ u, v ≤ N*/

import java.util.*;
public class Prblm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        boolean[][] graph = new boolean[n][n];

        for(int i=0; i<m; i++){
            int u = sc.nextInt()-1;
            int v = sc.nextInt()-1;
            graph[u][v] = true;
            graph[v][u] = true;
        }

        boolean[][] dp = new boolean[1<< n][n];

        for(int i=0; i<n; i++){
            dp[1<<i][i]= true;
        }

        for(int mask = 1; mask < (1<<n); mask++){
            for(int u = 0; u<n; u++){
                if(!dp[mask][u])
                    continue;

                for(int v=0; v<n; v++){
                    if((mask & (1<<v)) == 0 && graph[u][v]){
                        dp[mask|(1<<v)][v] = true;
                    }
                }
            }
        }

        int fullMask = (1<<n)-1;
        for(int i=0; i<n; i++){
            if(dp[fullMask][i]){
                System.out.println("MISSION POSSIBLE");
                return;
            }
        }

        System.out.println("MISSION FAILED");
    }
}
