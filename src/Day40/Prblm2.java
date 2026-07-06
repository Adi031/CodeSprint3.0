package Day40;

/*Problem Statement
The Coding Club at Avirup's university maintains the rankings of all participants in a Binary Search Tree (BST) based on their performance scores.
Every participant has a unique score, and the scores are inserted into the BST in the given order.
Before announcing the winners, the organizers ask Avirup to determine the K-th highest score among all participants.
Help Avirup find the required score efficiently using the properties of a Binary Search Tree.
Input Format
The first line contains an integer N — the number of participants.
The second line contains N distinct integers representing the order in which the scores are inserted into the BST.
The third line contains an integer K.
Output Format
Print a single integer — the K-th largest score in the BST.
Example
Input
7
50 30 70 20 40 60 80
3
Output
60
Explanation:
The BST formed is:
50
/ \
30 70
/ \ / \
20 40 60 80
The scores in descending order are: 80 70 60 50 40 30 20
The 3rd highest score is 60.
Constraints
1≤N≤10^5
1≤K≤N
−10^9≤scorei≤10^9
All scores are distinct.*/

import java.util.*;
public class Prblm2 {
    static class Node{
        int data;
        Node left, right;

        Node(int data){
            this.data = data;
        }
    }

    static Node insert(Node root, int val){
        if(root == null){
            return new Node(val);
        }

        if(val < root.data){
            root.left = insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;
    }

    static int count = 0;
    static int answer= 0;

    static void reverseInorder(Node root, int k){
        if(root == null || count >= k){
            return;
        }
        reverseInorder(root.right, k);

        count++;
        if(count == k){
            answer = root.data;
            return;
        }

        reverseInorder(root.left, k);
    }

    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        for(int i=0; i<n; i++){
            root = insert(root, sc.nextInt());
        }

        int k = sc.nextInt();
        reverseInorder(root,k);
        System.out.println(answer);
    }
}
