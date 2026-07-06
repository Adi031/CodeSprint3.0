package Day45;

/*Problem Statement
After successfully completing 44 days of CodeSprint 3.0, Shiva was invited to test an experimental teleportation device during the grand finale.
Things didn't quite go as planned.
Instead of reaching the demo arena, the portal transported him to an alien research colony, where he met an alien engineer named Zorg. The colony consists of N research stations connected by one-way wormholes, each requiring a certain amount of energy to travel.
Before Zorg can send everyone back to Earth, he receives several travel requests and needs to know the minimum energy required to travel between different pairs of stations.
Help Shiva answer all the travel requests.
If no path exists between two stations, print -1.
Input Format
The first line contains two integers N and M.
N — Number of research stations.
M — Number of one-way wormholes.
The next M lines each contain three integers u, v, w.
u and v represent a wormhole from station u to station v.
w is the energy required to travel through that wormhole.
The next line contains an integer Q — the number of travel queries.
The following Q lines each contain two integers a and b, representing a query asking for the minimum energy required to travel from station a to station b.
Research stations are numbered from 1 to N.
Output Format
For each query, print the minimum energy required to travel from station a to station b.
If no path exists, print -1.
Example
Input
4 5
1 2 4
1 3 10
2 3 2
3 4 3
4 2 1
3
1 4
4 3
3 1
Output
9
3
-1
Explanation:
The shortest path from station 1 to station 4 is: 1 → 2 → 3 → 4, with a total energy cost of 9.
The shortest path from station 4 to station 3 is: 4 → 2 → 3, with a total energy cost of 3.
There is no path from station 3 to station 1, so the answer is -1.
Constraints
1 ≤ N ≤ 200
0 ≤ M ≤ N²
1 ≤ Q ≤ 10⁵
1 ≤ w ≤ 10⁶
If multiple wormholes connect the same pair of stations, consider the one that results in the minimum travel cost.*/

import java.util.*;
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        long INF = (long) 1e18;
        long[][] dist = new long[n+1][n+1];

        for(int i=1; i<=n; i++){
            Arrays.fill(dist[i] , INF);
            dist[i][i] = 0;
        }

        for(int i=0; i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            long w = sc.nextLong();
            dist[u][v] = Math.min(dist[u][v],w);
        }

        for(int k=1; k<=n; k++){
            for(int i=1; i<=n; i++){
                if(dist[i][k] == INF) continue;
                for(int j=1; j<=n; j++){
                    if(dist[k][j] == INF) continue;
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        int q = sc.nextInt();
        while(q-- >0){
            int a = sc.nextInt();
            int b = sc.nextInt();

            if(dist[a][b] == INF)
                System.out.println(-1);
            else
                System.out.println(dist[a][b]);
        }
    }
}
