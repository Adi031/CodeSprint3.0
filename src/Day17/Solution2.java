package Day17;

/*Problem Statement
Kohinoor is managing the queue for the hostel's famous midnight Maggi counter.
The queue is stored as a linked list, where each node represents a student's token number.
Just before ordering, one student checks their account balance, realizes they have only ₹12 left, and quietly disappears from the line.
The student happens to be the Kth person from the end of the queue.
Help Kohinoor update the linked list by removing that student and print the updated queue.
Input Format
The first line contains an integer N — the number of students in the queue.
The second line contains N space-separated integers representing the linked list.
The third line contains an integer K — the position of the student from the end.
Output Format
Print the updated linked list after removing the Kth node from the end.
Example
Input
5
101 102 103 104 105
2
Output
101 102 103 105
Explanation
Current Queue: 101 → 102 → 103 → 104 → 105
The 2nd student from the end has token: 104
After removing that student, the queue becomes: 101 → 102 → 103 → 105
Therefore, the output is: 101 102 103 105
Constraints
1 ≤ N ≤ 10⁵
1 ≤ K ≤ N
-10⁹ ≤ Node Value ≤ 10⁹*/

import java.util.Scanner;

class  ListNode{
    int value;
    ListNode next;
    ListNode(int value){
        this.value = value;
    }
}

public class Solution2{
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
        int k = sc.nextInt();
        head = removeKthEnd(head,k);
        ListNode temp = head;
        while(temp!=null){
            System.out.print(temp.value);
            if(temp.next!=null){
                System.out.print(" ");
            }
            temp = temp.next;
        }

    }
    static ListNode removeKthEnd(ListNode head, int k){
        ListNode fast = head;
        ListNode slow = head;
        for(int i=0; i<k; i++){
            fast = fast.next;
        }
        if(fast == null){
            return head.next;
        }
        while(fast.next!= null){
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
