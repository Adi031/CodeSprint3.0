package Day41;

/*Problem Statement
Avilipsa is a botanist protecting a rare, magical orchard that grows in the exact structure of a binary tree. To install a protective energy barrier, she must place warding stones exclusively on the perimeter of the tree in an anti-clockwise direction. The boundary is strictly defined as: the root node, the left boundary (excluding leaf nodes), all the leaf nodes (from left to right), and finally the right boundary (excluding leaf nodes, in reverse order). Help Avilipsa determine the exact sequence of nodes to place her warding stones.
Input Format
The first line contains an integer N, representing the total number of elements in the level-order traversal array of the tree.
The second line contains N space-separated integers representing the tree in level-order. A value of -1 denotes a null (missing) node.
Output Format
Print a single line of space-separated integers representing the anti-clockwise boundary traversal of the tree.
Example
Input
7
1 2 3 4 5 -1 -1
Output
1 2 4 5 3
Explanation:
The tree is structured as follows:
1
/ \
2 3
/ \
4 5
Root: 1
Left Boundary: 2 (excluding leaves 4 and 5)
Leaves (left to right): 4, 5, 3
Right Boundary: Empty (node 3 is already included as a leaf) Combining them anti-clockwise yields: 1 2 4 5 3. Hence, the answer is: 1 2 4 5 3
Constraints
1 ≤ N ≤ 10^4
1 ≤ node value ≤ 10^5
The value -1 represents a null (missing) node.
The given level-order array always represents a valid binary tree.*/

import java.util.*;
public class Prblm2 {
    static class Node{
        int data;
        Node left, right;

        Node(int data){
            this.data = data;
        }
    }
    static boolean isLeaf(Node node){
        return node != null && node.left == null && node.right == null;
    }
    static void addLeftBoundary(Node root, List<Integer> ans){
        Node curr = root.left;
        while(curr != null){
            if(!isLeaf(curr))
                ans.add(curr.data);
            if(curr.left != null)
                curr = curr.left;
            else
                curr = curr.right;
        }
    }

    static void addLeaves(Node root, List<Integer> ans){
        if(root == null)
            return;
        if(isLeaf(root)){
            ans.add(root.data);
            return;
        }
        addLeaves(root.left, ans);
        addLeaves(root.right, ans);
    }

    static void addRightBoundary(Node root, List<Integer> ans){
        Node curr = root.right;
        Stack<Integer> st = new Stack<>();

        while(curr != null){
            if(!isLeaf(curr))
                st.push(curr.data);

            if(curr.right != null)
                curr = curr.right;

            else
                curr = curr.left;
        }
        while(!st.isEmpty())
            ans.add(st.pop());
    }

    static List<Integer> boundaryTraversal(Node root){
        List<Integer> ans = new ArrayList<>();

        if(root == null)
            return ans;

        if(!isLeaf(root))
            ans.add(root.data);

        else{
            ans.add(root.data);
            return ans;
        }

        addLeftBoundary(root, ans);
        addLeaves(root, ans);
        addRightBoundary(root, ans);

        return ans;
    }

    static Node buildTree(int[] arr){
        if(arr.length ==0 || arr[0] == -1)
            return null;

        Node root = new Node(arr[0]);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        int i=1;

        while(!q.isEmpty() && i<arr.length){
            Node curr  = q.poll();

            if(i<arr.length && arr[i] != -1){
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

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++)
            arr[i] = sc.nextInt();

        Node root = buildTree(arr);

        List<Integer> ans = boundaryTraversal(root);
        for(int x: ans)
            System.out.print(x+" ");

    }
}
