package Day24;

/*Problem Statement
Rahil is designing a treasure hunt game where a sequence of clues is connected one after another, forming a singly linked list. According to the game's rules, the middle clue reveals the location of the hidden treasure chest.
Since the trail can contain thousands of clues, Rahil wants to identify the middle clue efficiently without first counting every clue.
Help Rahil determine the value of the middle node in the linked list.
If the linked list contains two middle nodes (i.e., the number of nodes is even), return the second middle node.
Input Format
The first line contains an integer N, representing the number of nodes in the linked list.
The second line contains N space-separated integers representing the values stored in the nodes.
Output Format
Print a single integer.
The integer should represent the value of the middle node in the linked list.
If there are two middle nodes, print the value of the second middle node.
Example
Input
6
1 2 3 4 5 6
Output
4
Explanation:
The linked list is:
1 → 2 → 3 → 4 → 5 → 6
Since the list contains 6 nodes, there are two middle nodes: 3 and 4. According to the problem statement, the second middle node should be returned.
Hence, the answer is: 4
Constraints
1 ≤ N ≤ 10⁵
-10⁹ ≤ Node Value ≤ 10⁹*/

import java.util.Scanner;
class ListNode{
    int value;
    ListNode next;
    ListNode(int value){
        this.value = value;
    }
}
public class Prblm2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode curr = null;
        ListNode head = null;
        for(int i=0; i<n; i++){
            ListNode node = new ListNode(sc.nextInt());
            if(head == null){
                head = node;
                curr = node;
            }
            else{
                curr.next = node;
                curr = node;
            }
        }
        int middle = findMiddle(head);
        System.out.println(middle);
    }

    static int findMiddle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        int count = 0;
        while(fast!= null && fast.next!= null){
            fast = fast.next.next;
            slow = slow.next;
            count++;
        }
        return slow.value;
    }
}