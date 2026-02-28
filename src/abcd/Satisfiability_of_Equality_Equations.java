package abcd;

import java.util.HashMap;
import java.util.HashSet;

public class Satisfiability_of_Equality_Equations {
    public static void main(String[] args) {

    }

    public boolean equationsPossible(String[] equations) {
        Dis_set dsu = new Dis_set();
        HashSet<Character> visited = new HashSet<>();
        for (String equation : equations) {
            char c1 = equation.charAt(0);
            char c2 = equation.charAt(3);

            if (!visited.contains(c1)) {
                visited.add(c1);
                dsu.create(c1 - 'a');
            }
            if (!visited.contains(c2)) {
                visited.add(c2);
                dsu.create(c2 - 'a');
            }
        }


        for (String equation : equations) {
            char ch = equation.charAt(1);
            char c1 = equation.charAt(0);
            char c2 = equation.charAt(3);
            int n1 = c1 - 'a';
            int n2 = c2 - 'a';
            if (ch == '=') {
                if (dsu.find(n1) != dsu.find(n2)) {
                    dsu.union(n1, n2);
                }
            }
        }

        for (String equation : equations) {
            char ch = equation.charAt(1);
            char c1 = equation.charAt(0);
            char c2 = equation.charAt(3);
            int n1 = c1 - 'a';
            int n2 = c2 - 'a';
            if (ch == '!') {
                if (dsu.find(n1) == dsu.find(n2)) {
                    return false;
                }
            }
        }

        return true;
    }

    public class Dis_set{
        public class Node{
            int val;
            Node parent;
            int rank;
        }

        HashMap<Integer, Node> map = new HashMap<>();

        public void create(int n){
            Node nn = new Node();
            nn.val = n;
            nn.parent = nn;
            nn.rank = 0;
            map.put(n, nn);
        }

        public int find(int n){
            Node nn= map.get(n);
            return find(nn).val;
        }

        private Node find(Node nn){
            if(nn == nn.parent){
                return nn;
            }
            return find(nn.parent);
        }

        public void union(int n, int m){
            Node n1 = map.get(n);
            Node m1 = map.get(m);

            Node p1 = find(n1);
            Node p2 = find(m1);

            if(p1.rank == p2.rank){
                p1.parent = p2;
                p2.rank++;
            }
            else if(p1.rank > p2.rank){
                p2.parent = p1;
            }
            else {
                p1.parent = p2;
            }
        }
    }
}
