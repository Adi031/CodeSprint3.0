package Day18;

/*Problem Statement
Inside the college library, bookshelves were connected through hidden smart paths. Some shelves also had shortcut portals connecting to distant shelves.
A student named Devansh discovered that two different library maps actually merged into the same final pathway.
Each library map is represented as a linked list, and both lists may intersect at a common shelf.
Your task is to find the first shelf where both paths intersect.
Note: If the two paths do not intersect, print -1.
Input Format
The first line contains an integer N — the number of shelves in the first path.
The second line contains N integers representing the nodes of the first linked path.
The third line contains an integer M — the number of shelves in the second path.
The fourth line contains M integers representing the nodes of the second linked path.
The fifth line contains an integer X — the value of the node where the intersection begins.
If no intersection exists, X = -1.
Output Format
Print a single integer — the value of the first common shelf where the two paths intersect.
If no intersection exists, print -1.
Example
Input
N = 5
Path1 = 1 2 3 8 10
M = 4
Path2 = 5 6 8 10
X = 8
Output
8
Explanation:
The two linked paths merge at shelf 8.
After that point, both paths share the same sequence of shelves: 8 → 10
Therefore, the first common shelf where both maps intersect is 8.
Constraints
1 ≤ N, M ≤ 10⁵
1 ≤ Node Value ≤ 10⁹*/

import java.util.Scanner;
class ListNode{
    int value;
    ListNode next;
    ListNode(int value){
        this.value = value;
    }
}

public class Solution2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        ListNode head1 = null;
        ListNode curr1 = null;
        for(int i=0; i<a; i++){
            int val = sc.nextInt();
            ListNode node = new ListNode(val);
            if(head1 == null){
                head1 = node;
                curr1 = node;
            }
            else{
                curr1.next = node;
                curr1 = node;
            }
        }
        int b = sc.nextInt();
        int[] list2 = new int[b];
        for(int i=0; i<b; i++){
            list2[i] = sc.nextInt();
        }
        int intersection = sc.nextInt();
        ListNode curr2 = null;
        ListNode head2 = null;
        if(intersection == -1){
            for(int i=0; i<b; i++){
                ListNode node  = new ListNode(list2[i]);
                if(head2 == null){
                    head2 = node;
                    curr2 = node;
                }
                else{
                    curr2.next = node;
                    curr2 = node;
                }
            }
        }
        else{
            ListNode temp = head1;
            while(temp.value!= intersection){
                temp = temp.next;
            }
            int i=0;
            while(list2[i]!= intersection){
                ListNode node = new ListNode(list2[i]);
                if(head2 == null){
                    head2 = node;
                    curr2 = node;
                }
                else{
                    curr2.next = node;
                    curr2 = node;
                }
                i++;
            }
            if(curr2 == null){
                head2 = temp;
            }
            else{
                curr2.next = temp;
            }
        }

        int shelf = findIntersection(head1, head2);
        System.out.println(shelf);
    }

    static int findIntersection(ListNode head1, ListNode head2){
        ListNode p1 = head1;
        ListNode p2 = head2;
        while(p1 != p2){
            if(p1 == null){
                p1 = head2;
            }
            else{
                p1 = p1.next;
            }
            if(p2 == null){
                p2 = head1;
            }
            else{
                p2 = p2.next;
            }
        }
        if(p1!=null){
            return p1.value;
        }
        else{
            return -1;
        }
    }
}
