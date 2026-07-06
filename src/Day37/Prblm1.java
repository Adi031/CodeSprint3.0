package Day37;

/*Problem Statement
Tanmay manages a cloud server that processes millions of incoming requests every day.
Each request is assigned a priority value, where a higher value indicates a more important request.
Due to limited processing capacity, the server can handle only the K highest-priority requests at a time.
Help Tanmay identify these requests and print their priority values in increasing order.
Input Format
First line contains two integers N and K
Second line contains N space-separated integers representing the priority values of the requests
Output Format
Print the K highest priority values in increasing order.
Example
Input
8 3
12 5 78 100 34 90 11 67
Output
78 90 100
Explanation:
1. The priority values are: 12 5 78 100 34 90 11 67
2. The three highest priorities are: 100 90 78
3. Printing them in increasing order gives: 78 90 100
4. Therefore, the answer is: 78 90 100
Constraints
1 ≤ K ≤ N ≤ 10^5
1 ≤ Priority[i] ≤ 10^9*/

import java.util.*;
public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int i=0; i<n; i++){
            int x = sc.nextInt();

            if(minHeap.size()<k){
                minHeap.offer(x);
            }
            else if(x > minHeap.peek()){
                minHeap.poll();
                minHeap.offer(x);
            }
        }

        List<Integer> result = new ArrayList<>();
        while(!minHeap.isEmpty()){
            result.add(minHeap.poll());
        }

        Collections.sort(result);

        for(int i=0; i<result.size(); i++){
            if(i>0) System.out.print(" ");
            System.out.print(result.get(i));
        }
    }
}
