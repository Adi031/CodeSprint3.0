package Day21;

/*Problem Statement
Dwipayan stored his semester notes in a unique multi-level linked structure.
Some notes contained another complete sorted sub-list of related notes attached downward. While this organization helped keep topics grouped together, it made revision difficult before exams.
To make studying easier, help Dwipayan flatten the entire notes structure into a single sorted linked list.
Input Format
The first line contains an integer N — the number of top-level notes.
The next N lines contain sorted linked sublists.
Each line represents one sorted sublist, and elements within a sublist are separated by spaces.
Output Format
Print the flattened sorted linked list.
Elements should be separated by a single space.
Example
Input
3
1 4 7
2 5 8
3 6 9
Output
1 2 3 4 5 6 7 8 9
Explanation:
1. The three sorted sublists are:
1 → 4 → 7
2 → 5 → 8
3 → 6 → 9
2. Flattening the structure means merging all sorted sublists while maintaining sorted order, resulting in: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9
3. Hence, the output is: 1 2 3 4 5 6 7 8 9
Constraints
1 ≤ N ≤ 10⁵
Each sublist is sorted in non-decreasing order.
Total nodes ≤ 10⁵*/

import java.util.*;
import java.io.*;
public class Prblm1 {
    static class Node{
        long value;
        int listIndex;
        int position;

        Node(long value, int listIndex, int position){
            this.value = value;
            this.listIndex = listIndex;
            this.position = position;
        }
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        List<List<Long>> lists = new ArrayList<>();

        for(int i=0; i<n; i++){
            String line = br.readLine();
            while(line != null && line.trim().isEmpty()){
                line = br.readLine();
            }

            List<Long> current = new ArrayList<>();
            if(line != null){
                String[] parts = line.trim().split("\\s+");
                for(String p : parts){
                    current.add(Long.parseLong(p));
                }
            }
            lists.add(current);
        }
        PriorityQueue<Node> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(a.value, b.value));

        for(int i=0; i<n; i++){
            if(!lists.get(i).isEmpty()) {
                pq.offer(new Node(lists.get(i).get(0),i,0));
            }
        }
        StringBuilder result = new StringBuilder();

        while(!pq.isEmpty()){
            Node curr = pq.poll();
            if(result.length()>0){
                result.append(" ");
            }
            result.append(curr.value);

            int nextPos = curr.position+1;
            if(nextPos < lists.get(curr.listIndex).size()){
                pq.offer(new Node(
                        lists.get(curr.listIndex).get(nextPos),
                        curr.listIndex,
                        nextPos
                ));
            }
        }
        System.out.print(result.toString());
    }
}
