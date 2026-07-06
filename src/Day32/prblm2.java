package Day32;

/*Problem Statement
Ram manages the parcel pickup counter in the college mail room.
The digital display can keep track of only K active parcel tokens at a time.
To make the best use of the limited display, the system stores the tokens using a circular queue.
Help Ram process the parcel counter operations.
Operations
ENQUEUE X
 Add parcel token X to the queue.
DEQUEUE
 Serve the parcel token at the front of the queue.
FRONT
 Print the parcel token currently at the front.
Rules
If ENQUEUE is performed when the queue is full, print FULL.
If DEQUEUE is performed when the queue is empty, print EMPTY.
If FRONT is performed when the queue is empty, print -1.
Input Format
The first line contains two integers K and Q.
K represents the capacity of the circular queue.
Q represents the number of operations.
Each of the next Q lines contains one operation:
ENQUEUE X
DEQUEUE
FRONT
Output Format
For every FRONT operation, print the parcel token at the front of the queue.
If ENQUEUE is performed when the queue is full, print FULL.
If DEQUEUE is performed when the queue is empty, print EMPTY.
If FRONT is performed when the queue is empty, print -1.
Example
Input
3 7
ENQUEUE 10
ENQUEUE 20
ENQUEUE 30
FRONT
DEQUEUE
FRONT
DEQUEUE
Output
10
20
Explanation:
Initially, the queue is empty.
1. ENQUEUE 10
Queue: 10
2. ENQUEUE 20
Queue: 10 20
3. ENQUEUE 30
Queue: 10 20 30
4. FRONT
Output: 10
5. DEQUEUE
Queue: 20 30
6. FRONT
Output: 20
7. DEQUEUE
Queue: 30
Only the FRONT operations produce output in this example.
Constraints
1 ≤ K ≤ 10⁵
1 ≤ Q ≤ 10⁵
1 ≤ X ≤ 10⁹*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class prblm2 {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int k = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        long[] queue = new long[k];
        int front = 0, rear = 0, size = 0;
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<q; i++){
            String line = br.readLine();
            if(line == null) break;
            line = line.trim();
            if(line.isEmpty()) continue;
            if(line.startsWith("ENQUEUE")){
                long x = Long.parseLong(line.split("\\s+")[1]);
                if(size == k){
                    sb.append("FULL\n");
                }
                else{
                    queue[rear] = x;
                    rear = (rear+1)%k;
                    size++;
                }
            }
            else if(line.equals("DEQUEUE")){
                if(size == 0){
                    sb.append("EMPTY\n");
                }
                else{
                    front = (front+1)%k;
                    size--;
                }
            }
            else if(line.equals("FRONT")){
                if(size == 0){
                    sb.append("-1\n");
                }
                else{
                    sb.append(queue[front]).append('\n');
                }
            }
        }
        System.out.print(sb);
    }
}
