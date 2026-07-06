package Day42;

/*
Problem Statement
Lucky is studying the genealogy records of an ancient kingdom. The royal family lineage is stored as a Binary Search Tree (BST), where each node represents a unique royal ID.
During the digitization process, exactly two royal IDs were accidentally swapped, causing the BST property to be violated. To preserve the authenticity of the records, Lucky must restore the original BST.
However, the restoration system has extremely limited memory, so recursion and auxiliary stacks are not allowed.
Help Lucky identify the two misplaced IDs and restore the Binary Search Tree.
Input Format
The first line contains an integer N — the number of elements in the level-order representation of the tree.
The second line contains N space-separated integers representing the binary tree in level-order.
A value of -1 denotes a null (missing) node.
It is guaranteed that exactly two node values have been swapped.
Output Format
Print the level-order traversal of the corrected Binary Search Tree after restoring the swapped nodes.
Example
Input
7
3 1 4 -1 -1 2
Output
3 1 4 -1 -1 2
Explanation
The given tree is:
3
/ \
1 4
/
2
Suppose the input tree had nodes 2 and 3 swapped:
2
/ \
1 4
/
3
The inorder traversal becomes:
1 2 3 4, which violates the BST ordering due to the swapped nodes.
After identifying the misplaced nodes and swapping them back, the original BST is restored.
Hence, the correct level-order traversal is:
3 1 4 -1 -1 2
Constraints
2 ≤ N ≤ 10⁴
−10⁹ ≤ Node Value ≤ 10⁹
Node values are distinct (excluding -1).
The given tree can always be restored by swapping exactly two node values.*/

import  java.util.*;
public class Prblm1 {
    static class Node{
        int val;
        Node left, right;

        Node(int v){
            val = v;
        }
    }

    static Node buildTree(int[] arr){
        if(arr.length == 0|| arr[0] == -1) return null;

        Node root = new Node(arr[0]);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        int i=1;

        while(!q.isEmpty() && i<arr.length){
            Node curr = q.poll();

            if(i<arr.length && arr[i]!= -1){
                curr.left = new Node(arr[i]);
                q.offer(curr.left);
            }
            i++;
            if(i<arr.length && arr[i] != -1){
                curr.right = new Node(arr[i]);
                q.offer(curr.right);
            }
            i++;
        }
        return root;
    }

    static void recoverTree(Node root){
        Node first = null, second = null, prev = null;
        Node curr = root;

        while(curr!= null){
            if(curr.left == null){
                if(prev != null && prev.val > curr.val){
                    if(first == null) first = prev;
                    second = curr;
                }
                prev = curr;
                curr = curr.right;
            }
            else{
                Node pred = curr.left;
                while(pred.right != null && pred.right != curr)
                    pred = pred.right;

                if(pred.right == null){
                    pred.right = curr;
                    curr = curr.left;
                }
                else{
                    pred.right = null;
                    if(prev != null && prev.val > curr.val){
                        if(first == null) first = prev;
                        second = curr;
                    }
                    prev = curr;
                    curr = curr.right;
                }
            }
        }
        if(first !=null && second != null){
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }

    static void printLevelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        List<String> ans = new ArrayList<>();

        while(!q.isEmpty()){
            Node curr = q.poll();

            if(curr == null){
                ans.add("-1");
            }
            else{
                ans.add(String.valueOf(curr.val));
                q.offer(curr.left);
                q.offer(curr.right);
            }
        }
        int end = ans.size()-1;
        while(end >=0 && ans.get(end).equals("-1"))
            end--;

        for(int i=0; i<= end; i++){
            if(i>0)System.out.print(" ");
            System.out.print(ans.get(i));
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        Node root = buildTree(arr);
        recoverTree(root);
        printLevelOrder(root);
    }
}
