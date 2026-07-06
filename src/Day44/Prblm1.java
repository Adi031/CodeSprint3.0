package Day44;

/*Problem Statement
A craft shop owner Tushar has several ribbon pieces.
Each ribbon has a starting color and an ending color.
Two ribbons can be joined if the ending color of one ribbon matches the starting color of the next ribbon.
Your task is to help Tushar determine whether all ribbon pieces can be joined into one continuous ribbon, using every ribbon exactly once.
The ribbon may start and end with different colors.
Input Format
The first line contains an integer P, representing the number of ribbon pieces.
Each of the next P lines contains two space-separated strings:
StartColor EndColor
     where:
StartColor is the starting color of the ribbon.
EndColor is the ending color of the ribbon.
Output Format
Print ASSEMBLY POSSIBLE if all ribbon pieces can be arranged into one continuous ribbon using each ribbon exactly once. Otherwise, print ASSEMBLY IMPOSSIBLE
Example
Input
P = 7
Ribbon Pieces:
Red → Blue
Blue → Green
Green → Yellow
Yellow → Orange
Orange → Purple
Purple → White
White → Black
Output
ASSEMBLY POSSIBLE
Explanation:
One possible arrangement of the ribbon pieces is: Red → Blue → Green → Yellow → Orange → Purple → White → Black
Each ribbon's ending color matches the starting color of the next ribbon, allowing them to be joined seamlessly.
Every ribbon piece is used exactly once, and no ribbon is left unused or repeated. Therefore, it is possible to assemble all the ribbon pieces into one continuous ribbon.
Hence, the correct output is: ASSEMBLY POSSIBLE
Constraints
1 ≤ P ≤ 2 × 10^5
1 ≤ Length of each color name ≤ 20
Color names contain only English alphabets. optimal java sol simple not complicated*/

import java.util.*;
public class Prblm1 {
    static Map<String, String> parent = new HashMap<>();

    static String find(String x){
        if(!parent.get(x).equals(x))
            parent.put(x, find(parent.get(x)));
        return parent.get(x);
    }

    static void union(String a, String b){
        String pa = find(a);
        String pb = find(b);
        if(!pa.equals(pb))
            parent.put(pa, pb);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();

        Map<String, Integer> in = new HashMap<>();
        Map<String, Integer> out = new HashMap<>();
        Set<String> nodes = new HashSet<>();

        for(int i=0; i<p; i++){
            String u = sc.next();
            String v = sc.next();

            nodes.add(u);
            nodes.add(v);

            parent.putIfAbsent(u,u);
            parent.putIfAbsent(v,v);

            union(u,v);
            out.put(u, out.getOrDefault(u,0)+1);
            in.put(v, in.getOrDefault(v,0)+1);
        }

        String root = null;
        for(String node: nodes){
            if(root == null)
                root = find(node);
            else if(!find(node).equals(root)){
                System.out.println("ASSEMBLY IMPOSSIBLE");
                return;
            }
        }

        int start = 0, end = 0;

        for(String node: nodes){
            int outDeg = out.getOrDefault(node,0);
            int inDeg = in.getOrDefault(node,0);

            if(outDeg - inDeg == 1)
                start++;
            else if(inDeg - outDeg == 1)
                end++;
            else if(inDeg != outDeg){
                System.out.println("ASSEMBLY IMPOSSIBLE");
                return;
            }
        }
        if((start == 1 && end == 1) || (start == 0 && end == 0))
            System.out.println("ASSEMBLY POSSIBLE");
        else{
            System.out.println("ASSEMBLY IMPOSSIBLE");
        }
    }
}
