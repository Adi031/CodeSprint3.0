package Day42;

/*
Problem Statement
The university campus is organized as a network of N departments connected in the form of a tree rooted at department 1.
Each department initially has a certain number of available computing resources. To efficiently manage the network, Vivek needs to process two types of operations:
Update: The resources of a department change.
Query: Find the total resources available in a department and all of its sub-departments.
Since there are many operations, answering each query by traversing the tree would be too slow. Help Vivek process all the operations efficiently.
Input Format
The first line contains two integers N and Q — the number of departments and the number of operations.
The second line contains N integers, where the i-th integer represents the initial resources of department i.
The next N − 1 lines each contain two integers u and v, representing an undirected edge between departments.
Each of the next Q lines contains one of the following operations:
1 X V — Update the resources of department X to V.
2 X — Print the total resources in the subtree rooted at department X.
Output Format
For every query of type 2, print a single integer representing the sum of resources in the subtree rooted at X.
Example
Input
5 4
10 5 8 3 6
1 2
1 3
2 4
2 5
2 2
1 4 12
2 2
2 1
Output
14
23
41
Explanation
The tree formed is:
1
/ \
2 3
/ \
4 5
Query 2 2 asks for the sum of the subtree rooted at 2.
The subtree contains nodes {2, 4, 5}, so the sum is 5 + 3 + 6 = 14.
Update 1 4 12 changes the value of node 4 from 3 to 12.
The subtree sum of node 2 becomes 5 + 12 + 6 = 23.
Query 2 1 asks for the sum of the entire tree, which is 10 + 5 + 8 + 12 + 6 = 41.
Constraints
1 ≤ N, Q ≤ 2 × 10⁵
1 ≤ X ≤ N
1 ≤ Initial Resource, V ≤ 10⁹
The given graph forms a tree.*/

import java.util.*;
public class Prblm2 {
    static int n,q;
    static List<Integer>[] tree;
    static int[] in, out;
    static int timer = 0;
    static long[] value;
    static long[] bit;

    static void dfs(int node, int parent){
        in[node] = ++timer;

        for(int next: tree[node]){
            if(next != parent)
                dfs(next, node);
        }
        out[node] = timer;
    }

    static void updateBIT(int idx, long delta){
        while(idx <= n){
            bit[idx] += delta;
            idx += idx & -idx;
        }
    }

    static long queryBIT(int idx){
        long sum = 0;
        while(idx>0){
            sum += bit[idx];
            idx -= idx & -idx;
        }
        return sum;
    }

    static long rangeQuery(int l, int r){
        return queryBIT(r) - queryBIT(l-1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        q = sc.nextInt();

        value = new long[n+1];
        tree = new ArrayList[n+1];
        in = new int[n+1];
        out = new int[n+1];
        bit = new long[n+1];

        for(int i=1; i<=n; i++){
            tree[i] = new ArrayList<>();
        }

        for(int i=1; i<=n; i++){
            value[i] = sc.nextLong();
        }

        for(int i=0; i<n-1; i++){
            int u = sc.nextInt();
            int v =sc.nextInt();

            tree[u].add(v);
            tree[v].add(u);
        }

        dfs(1,0);

        for(int i=1; i<=n; i++)
            updateBIT(in[i], value[i]);

        StringBuilder ans = new StringBuilder();

        while(q-- >0){
            int type = sc.nextInt();

            if(type == 1){
                int x = sc.nextInt();
                long v = sc.nextLong();

                long diff = v-value[x];
                value[x] = v;
                updateBIT(in[x] , diff);
            }
            else{
                int x = sc.nextInt();
                ans.append(rangeQuery(in[x] , out[x])).append("\n");
            }
        }
        System.out.print(ans);
    }
}
