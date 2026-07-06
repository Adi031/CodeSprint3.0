package Day17;

/*Problem Statement
Lovely is the coordinator of a college technical club and maintains the attendance record of members using a linked sequence, where each member's entry points to the next member.
For an upcoming club report, she wants to view the attendance records in reverse order.
Help Lovely reverse the linked list and print the resulting sequence.
Important Rule
You may only change the links between nodes.
You are not allowed to modify the values stored inside the nodes.
Input Format
The first line contains an integer N — the number of members in the attendance list.
The second line contains N space-separated integers representing the linked list.
Output Format
Print the elements of the reversed linked list.
Example
Input
5
10 20 30 40 50
Output
50 40 30 20 10
Explanation
Original Attendance List: 10 → 20 → 30 → 40 → 50
After reversing the links: 50 → 40 → 30 → 20 → 10
Therefore, the output is: 50 40 30 20 10
Constraints
1 ≤ N ≤ 10⁵
-10⁹ ≤ Node Value ≤ 10⁹*/

import java.util.Scanner;

//class ListNode{
//    int value;
//    ListNode next;
//    ListNode(int value){
//        this.value = value;
//    }
//}
public class Solution{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode curr = null;
        ListNode head = null;
        for(int i=0; i<n; i++){
            int val = sc.nextInt();
            ListNode node = new ListNode(val);
            if(head == null){
                head = node;
                curr = node;
            }
            else{
                curr.next = node;
                curr = node;
            }
        }
        head = reverse(head);
        ListNode temp = head;
        while(temp!=null){
            System.out.print(temp.value);
            if(temp.next!=null){
                System.out.print(" ");
            }
            temp = temp.next;
        }
    }

    static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!= null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
}