package Day19;

/*Problem Statement
In the futuristic kingdom of Nexora, Zara discovered a magical memory chain storing encrypted data blocks. Each block is connected to both its next and previous blocks using a doubly linked structure.
During a system reboot, the chain must be rotated to the right by K positions.
A right rotation means:
The last node becomes the new head.
Remaining nodes shift one position ahead.
Both forward (next) and backward (prev) connections must be properly updated and maintained.
Help Zara restore the doubly linked memory chain after the rotation.
Input Format
The first line contains two integers N and K:
N → number of nodes in the doubly linked list
K → number of rotations
The second line contains N space-separated integers representing the doubly linked list.
Output Format
Print the doubly linked list after performing the rotation from head to tail.
Example
Input
N = 5, K = 2
List = 1 2 3 4 5
Output
4 5 1 2 3
Explanation:
Original List: NULL ← 1 ↔ 2 ↔ 3 ↔ 4 ↔ 5 → NULL
After 1st rotation: NULL ← 5 ↔ 1 ↔ 2 ↔ 3 ↔ 4 → NULL
After 2nd rotation: NULL ← 4 ↔ 5 ↔ 1 ↔ 2 ↔ 3 → NULL
Constraints
1 ≤ N ≤ 10^5
0 ≤ K ≤ 10^9
-10^9 ≤ Node values ≤ 10^9
*/

import java.util.Scanner;
class ListNode{
    int value;
    ListNode next;
    ListNode prev;
    ListNode(int value){
        this.value = value;
    }
}
public class Solution2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k =sc.nextInt();
        ListNode curr = null;
        ListNode head = null;
        for(int i=0; i<n; i++){
            int val = sc.nextInt();
            ListNode node = new ListNode(val);
            if(head == null){
                head = node;
                head.prev = null;
                curr = node;
            }
            else{
                curr.next = node;
                node.prev = curr;
                curr = node;
            }
        }
        head = rotateK(head,k);
        ListNode temp = head;
        while(temp!= null){
            System.out.print(temp.value+" ");
            temp = temp.next;
        }
    }

    static ListNode rotateK(ListNode head , int k){
        if(head == null){
            return head;
        }
        int size = 0;
        ListNode temp = head;
        while(temp!= null){
            temp = temp.next;
            size++;
        }
        k = k % size;
        if(k == 0){
            return head;
        }
        temp = head;
        ListNode temp2 = head;
        for(int i=0; i<k-1; i++){
            temp = temp.next;
        }
        while(temp.next != null){
            temp = temp.next;
            temp2 = temp2.next;
        }
        temp.next = head;
        head.prev = temp;
        temp2.prev.next = null;
        temp2.prev = null;
        head  = temp2;
        return head;
    }
}
