package Day43;

/*
Problem Statement
Vedabetta is analyzing currency exchange opportunities between countries.
There are N currencies and M exchange routes.
Each route: U V W means exchanging currency U to currency V changes your money by W units.
Positive values represent profit.
Negative values represent loss.
Vedabetta starts with currency: 1 and wants to determine the maximum profit that can be achieved when reaching currency: N
However, if there exists a cycle that can increase profit infinitely and that cycle can affect the path from currency 1 to currency N, print: INFINITE PROFIT instead.
Input Format
First line contains two integers N and M
Next M lines contain three integers: U V W representing a directed exchange route.
Output Format
If infinite profit is possible, print: INFINITE PROFIT
Otherwise print a single integer representing the maximum profit obtainable upon reaching currency N.
If currency N is unreachable, print: UNREACHABLE
Example
Input
4 5
1 2 5
2 3 4
3 2 1
3 4 7
1 4 2
Output
INFINITE PROFIT
Explanation:
1. The exchange routes form the following cycle: 2 → 3 → 2
2. Traversing this cycle increases the total profit by: 4 + 1 = 5 each time it is completed.
3. This profitable cycle is reachable from currency 1 and can also reach currency 4.
4. Therefore, Neha can traverse the cycle any number of times to increase the total profit before proceeding to the destination.
Since the maximum profit is unbounded, the correct output is: INFINITE PROFIT
Constraints
2 ≤ N ≤ 2500
1 ≤ M ≤ 5000
-10^9 ≤ W ≤ 10^9
1 ≤ U, V ≤ N*/

import java.util.*;
import java.io.*;

public class Prblm2 {
    static class Edge{
        int u, v;
        long w;
        Edge(int u, int v, long w){
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Edge[] edges = new Edge[m];
        ArrayList<Integer>[] rev = new ArrayList[n+1];
        for(int i=1; i<=n; i++) rev[i] = new ArrayList<>();

        for(int i=0; i<m; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            long w = Long.parseLong(st.nextToken());
            edges[i] = new Edge(u,v,w);
            rev[v].add(u);
        }

        boolean[] canReach = new boolean[n+1];
        Queue<Integer> q = new LinkedList<>();
        q.add(n);
        canReach[n] = true;

        while(!q.isEmpty()){
            int x = q.poll();
            for(int y: rev[x]){
                if(!canReach[y]){
                    canReach[y] = true;
                    q.add(y);
                }
            }
        }

        long NEG = Long.MIN_VALUE/4;
        long[] dist = new long[n+1];
        Arrays.fill(dist, NEG);
        dist[1] = 0;

        for(int i=1; i<=n-1; i++){
            for(Edge e: edges){
                if(dist[e.u] != NEG && dist[e.u] + e.w > dist[e.v]){
                    dist[e.v] = dist[e.u] +e.w;
                }
            }
        }

        for(Edge e: edges){
            if(dist[e.u] != NEG && dist[e.u]+e.w > dist[e.v] && canReach[e.v]){
                System.out.println("INFINITE PROFIT");
                return;
            }
        }
        if(dist[n] == NEG)
            System.out.println("UNREACHABLE");
        else
            System.out.println(dist[n]);
    }
}
