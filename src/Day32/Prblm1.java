package Day32;

/*Problem Statement
Hundreds of students are registering for CodeSprint 3.0.
Each student receives a registration token in the order they arrive.
Due to a temporary software limitation, the registration system can use only stacks to manage the waiting line.
Help Rohit process the registration requests.
Operations
REGISTER X
 Add registration token X.
NEXT
 Process the next registration token.
If no registration is pending when NEXT is called, print -1.
Input Format
The first line contains an integer Q, the number of operations.
Each of the next Q lines contains one operation:
REGISTER X
NEXT
Output Format
For every NEXT operation, print the registration token being processed.
If no registration is pending, print -1.
Example
Input
6
REGISTER 101
REGISTER 205
NEXT
REGISTER 309
NEXT
NEXT
Output
101
205
309
Explanation:
Initially, the registration queue is empty.
1. REGISTER 101
Queue: 101
2. REGISTER 205
Queue: 101 205
3. NEXT
Processes token 101
Queue: 205
4. REGISTER 309
Queue: 205 309
5. NEXT
Processes token 205
Queue: 309
6. NEXT
Processes token 309
Queue becomes empty
Constraints
1 ≤ Q ≤ 10⁵
1 ≤ X ≤ 10⁹*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class Prblm1 {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine().trim());
        Stack<Long> inStack = new Stack<>();
        Stack<Long> outStack = new Stack<>();

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<q; i++){
            String line = br.readLine().trim();
            if(line.startsWith("REGISTER")){
                String[] parts = line.split("\\s+");
                long x = Long.parseLong(parts[1]);
                inStack.push(x);
            }
            else{
                if(outStack.isEmpty()){
                    while(!inStack.isEmpty()){
                        outStack.push(inStack.pop());
                    }
                }
                if(outStack.isEmpty()){
                    sb.append("-1\n");
                }
                else{
                    sb.append(outStack.pop()).append("\n");
                }
            }
        }
        System.out.print(sb.toString());
    }

}
