package Day26;

/*Problem Statement
A social networking company manager Riju wants to create a backup copy of its user recommendation system.
Each user is represented as a node in a linked list.
Every node contains:
User ID (data)
Next user (next)
Recommended friend (random)
Riju wants to create a deep copy of the entire user network.
A deep copy means:
New nodes must be created.
The copied nodes must preserve both next and random connections.
No node in the cloned list should point to any node in the original list.
You are given the linked list and the index of each node's random connection.
Return the cloned list in the same format.
Input Format
The first line contains an integer N, the number of users (nodes).
The second line contains N space-separated integers representing the user IDs.
The third line contains N space-separated integers representing the random friend connections.
random[i] = j means the random pointer of the i-th node points to the j-th node.
-1 indicates that the random pointer is NULL.
Output Format
Print N lines representing the cloned linked list.
For each cloned node, print:
UserID RandomIndex
where:
UserID is the data stored in the cloned node.
RandomIndex is the index of the node pointed to by its random pointer.
Print -1 if the random pointer is NULL.
Example
Input
5
101 205 309 412 550
2 4 -1 0 1
Output
101 2
205 4
309 -1
412 0
550 1
Explanation:
The original social network is:
User Random Friend
101 309
205 550
309 NULL
412 101
550 205
After cloning:
Five completely new nodes are created.
The next chain remains identical.
The random relationships are preserved.
No cloned node points to any node in the original list.
Thus the cloned list produces the same data and random mapping.
Constraints
1 ≤ N ≤ 10^5
1 ≤ UserID ≤ 10^9
-1 ≤ RandomIndex < N*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class ListNode{
    int ID ;
    ListNode next, random;
    ListNode(int ID){
        this.ID = ID;
        this.next = null;
        this.random = null;
    }
}
public class Prblm2 {
    static ListNode cloneList(ListNode head){
        if(head == null)
            return null;
        HashMap<ListNode, ListNode> map = new HashMap<>();
        ListNode curr = head;
        while(curr != null){
            map.put(curr, new ListNode(curr.ID));
            curr = curr.next;
        }

        curr = head;
        while(curr!=null){
            ListNode clone = map.get(curr);
            clone.next = map.get(curr.next);
            clone.random = map.get(curr.random);
            curr = curr.next;
        }
        return map.get(head);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] values = new int[N];
        for (int i = 0; i < N; i++) {
            values[i] = sc.nextInt();
        }
        int[] randomIndex = new int[N];
        for (int i = 0; i < N; i++) {
            randomIndex[i] = sc.nextInt();
        }
        ListNode[] nodes = new ListNode[N];
        for (int i = 0; i < N; i++) {
            nodes[i] = new ListNode(values[i]);
        }
        for (int i = 0; i < N - 1; i++) {
            nodes[i].next = nodes[i + 1];
        }
        for (int i = 0; i < N; i++) {

            if (randomIndex[i] != -1) {
                nodes[i].random = nodes[randomIndex[i]];
            } else {
                nodes[i].random = null;
            }
        }
        ListNode clonedHead = cloneList(nodes[0]);

        ArrayList<ListNode> cloneNodes = new ArrayList<>();
        ListNode temp = clonedHead;
        while (temp != null) {
            cloneNodes.add(temp);
            temp = temp.next;
        }
        HashMap<ListNode, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < cloneNodes.size(); i++) {
            indexMap.put(cloneNodes.get(i), i);
        }

        for (ListNode node : cloneNodes) {
            int idx = (node.random == null) ? -1 : indexMap.get(node.random);
            System.out.println(node.ID + " " + idx);
        }
    }
}
