package Day45;

/*
Problem Statement
After 45 incredible days, thousands of submissions, countless late nights, and an amazing journey of learning, CodeSprint 3.0 has finally reached its finale.
While Avinash and the USC KIIT core team are busy preparing certificates, verifying submissions, and publishing the final leaderboard, they decide to automate the verification process using two UiPath automation pipelines.
However, some verification tasks share common reviewers, resources, or dependencies and cannot be assigned to the same automation pipeline.
Your task is to help Avinash determine whether all verification tasks can be assigned to the two pipelines without any conflicts.
If a valid assignment exists, print the pipeline assigned to every task.
Otherwise, print NO.
Input Format
The first line contains two integers N and M.
N — Number of verification tasks.
Verification tasks are numbered from 1 to N.
M — Number of conflicts.
The next M lines each contain two integers u and v.
Tasks u and v cannot be assigned to the same automation pipeline.
Output Format
If a valid assignment is not possible, print NO.
Otherwise:
Print YES on the first line.
On the second line, print N space-separated integers, where the i-th integer represents the automation pipeline assigned to task i.
1 represents Automation Pipeline A.
2 represents Automation Pipeline B.
If multiple valid assignments exist, print any one of them.
Example
Input
5 4
1 2
2 3
3 4
4 5
Output
YES
1 2 1 2 1
Explanation:
One valid assignment is:
Pipeline A: Tasks 1, 3, 5
Pipeline B: Tasks 2, 4
This corresponds to the output: 1 2 1 2 1
where the i-th integer denotes the pipeline assigned to task i. Since every conflicting pair belongs to different pipelines, the assignment is valid.
Constraints
1 ≤ N ≤ 10⁵
0 ≤ M ≤ 2 × 10⁵*/

import java.util.*;
public class Prblm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<Integer>[] graph = new ArrayList[n+1];
        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0;i<m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].add(v);
            graph[v].add(u);
        }

        int [] colour = new int[n+1];
        Queue<Integer> q = new LinkedList<>();

        for(int i=1; i<=n; i++){
            if(colour[i] != 0) continue;
            colour[i] = 1;
            q.offer(i);

            while(!q.isEmpty()){
                int u = q.poll();

                for(int v: graph[u]){
                    if(colour[v] == 0){
                        colour[v] = (colour[u] == 1)? 2:1;
                        q.offer(v);
                    }
                    else if(colour[v] == colour[u]){
                        System.out.println("NO");
                        return;
                    }
                }
            }
        }

        System.out.println("YES");
        for(int i=1; i<=n; i++){
            System.out.print(colour[i]+" ");
        }
    }
}
