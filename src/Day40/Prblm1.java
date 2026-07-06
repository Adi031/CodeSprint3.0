package Day40;

/*Problem Statement
While exploring the ruins of an ancient kingdom, Dipanshu discovered a magical treasure tree consisting of N nodes. Each node contains a certain number of gold coins.
The tree is rooted at node 1.
According to the kingdom's ancient rule, Dipanshu is allowed to collect treasure only from nodes located at even levels of the tree.
The levels are defined as follows:
Node 1 (the root) is at level 0.
The children of a node at level L are at level L + 1.
Your task is to determine the total amount of treasure Dipanshu can collect.
Input Format
The first line contains a single integer N — the number of nodes.
The second line contains N space-separated integers, where the i-th integer denotes the treasure present at node i.
The next N − 1 lines each contain two integers u and v, indicating an undirected edge between nodes u and v.
Output Format
Print a single integer — the total treasure collected from all nodes at even levels.
Example
Input
7
5 3 8 2 4 6 1
1 2
1 3
2 4
2 5
3 6
3 7
Output
18
Explanation:
The rooted tree is:
1(5)
/ \
2(3) 3(8)
/ \ / \
4(2) 5(4) 6(6) 7(1)
The node levels are:
Level 0: 1
Level 1: 2 3
Level 2: 4 5 6 7
Only nodes at even levels contribute to the answer.
Total treasure collected: 5 + 2 + 4 + 6 + 1 = 18
Constraints
1≤N≤2×10^5
1≤Treasure[i]≤10^9
1≤u,v≤N*/

import java.util.*;
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] treasure = new long[n+1];
        for(int i=1; i<=n; i++){
            treasure[i] = sc.nextLong();
        }

        ArrayList<Integer>[] graph = new ArrayList[n+1];
        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<n-1; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n+1];
        Queue<Integer> queue = new LinkedList<>();
        Queue<Integer> levelQueue = new LinkedList<>();

        queue.offer(1);
        levelQueue.offer(0);
        visited[1] = true;
        long ans = 0;

        while(!queue.isEmpty()){
            int node = queue.poll();
            int level = levelQueue.poll();

            if(level%2 == 0){
                ans += treasure[node];
            }
            for(int next: graph[node]){
                if(!visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                    levelQueue.offer(level+1);
                }
            }
        }
        System.out.println(ans);
    }
}
