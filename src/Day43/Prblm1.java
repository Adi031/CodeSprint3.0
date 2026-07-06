package Day43;

/*Problem Statement
Anurag is managing a transportation network between cities.
The network consists of N cities numbered from 1 to N and M directed roads.
Each road has:
a travel time
an expiry time
A road can only be used if Anurag reaches its starting city strictly before the road expires.
If he arrives at or after the expiry time, that road becomes unavailable.
Anurag starts from city 1 at time 0 and wants to reach every other city as quickly as possible.
Help Anurag determine the earliest possible arrival time for every city.
If a city cannot be reached, print: -1 for that city.
Input Format
First line contains two integers N and M
Next M lines contain four integers: U V T E where:
U → starting city
V → destination city
T → travel time
E → expiry time
Output Format
Print N space-separated integers.
The ith integer represents the earliest arrival time at city i.
Print: -1 for unreachable cities.
Example
Input
4 5
1 2 2 5
1 3 4 10
2 3 1 4
2 4 7 20
3 4 2 10
Output
0 2 3 5
Explanation:
Start from: 1 at time: 0
Path: 1 → 2 takes 2 units of time.
Arrival: 2
Path : 2 → 3 expires at: 4
Since Arjun reaches city 2 at time: 2 he can still use the road.
Arrival at city 3: 3
Path : 3 → 4 reaches city 4 at time: 5 which is the earliest possible arrival.
Constraints
1 ≤ N ≤ 10^5
1 ≤ M ≤ 2 × 10^5
1 ≤ T ≤ 10^6
1 ≤ E ≤ 10^9
1 ≤ U, V ≤ N*/


import java.io.*;
import java.util.*;
public class Prblm1 {
    static class Edge{
        int v, t, e;
        Edge(int v, int t, int e){
            this.v = v;
            this.t = t;
            this.e = e;
        }
    }

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<Edge>[] g = new ArrayList[n+1];
        for(int i=1; i<=n; i++) g[i] = new ArrayList<>();

        for(int i=0; i<m; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int t = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());

            g[u].add(new Edge(v,t,e));
        }

        long[] dist = new long[n+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[1] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a-> a[1]));
        pq.add(new long[]{1,0});

        while(!pq.isEmpty()){
            long[] curr = pq.poll();
            int u = (int) curr[0];
            long d = curr[1];

            if(d!= dist[u]) continue;

            for(Edge ed: g[u]){
                if(d>=ed.e) continue;
                long nd = d+ed.t;
                if(nd < dist[ed.v]){
                    dist[ed.v] = nd;
                    pq.add(new long[] {ed.v, nd});
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i=1; i<=n; i++){
            sb.append(dist[i] == Long.MAX_VALUE ? -1: dist[i]).append(" ");
        }
        System.out.print(sb);
    }
}
