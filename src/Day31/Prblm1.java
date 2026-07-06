package Day31;

/*Problem Statement
Baibhavi is managing the lift system in her hostel. Throughout the day, students submit requests for different floors, and the lift must serve these requests in the exact order in which they were received.
To optimize the system, Baibhavi has decided to implement the request queue using only stacks.
The system supports the following operations:
ADD X → Add a new floor request X.
NEXT → Serve the oldest pending floor request.
If a NEXT operation is performed when there are no pending requests, print -1.
Help Baibhavi process all the operations correctly.
Input Format
The first line contains an integer Q, representing the number of operations.
The next Q lines each contain one operation:
ADD X
NEXT
Output Format
For every NEXT operation, print the floor being served.
If no pending request exists, print -1.
Example
Input
7
ADD 5
ADD 8
NEXT
ADD 3
ADD 10
NEXT
NEXT
Output
5
8
3
Explanation:
The lift follows the First-In-First-Out (FIFO) rule. Requests are added in the order 5, 8, 3, and 10. Therefore, the first three NEXT operations serve 5, 8, and 3 respectively.
Hence, the output is:
5
8
3
Constraints
1 ≤ Q ≤ 10⁵
0 ≤ Floor ≤ 10⁵*/

import java.util.*;

public class Prblm1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        sc.nextLine();
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<q; i++){
            String line = sc.nextLine().trim();
            if(line.startsWith("ADD")){
                String[] parts = line.split(" ");
                int x = Integer.parseInt(parts[1]);
                stack1.push(x);
            }
            else{
                if(stack2.isEmpty()){
                    while(!stack1.isEmpty()){
                        stack2.push(stack1.pop());
                    }
                }
                if(stack2.isEmpty()){
                    ans.append("-1\n");
                }
                else{
                    ans.append(stack2.pop()).append("\n");
                }
            }
        }
        System.out.println(ans.toString());
    }
}
