package _apnaClg;

import java.util.*;

public class Clone_Graph {
    public static void main(String[] args) {

    }

    class Node {
        public int val;
        public List<Node> neighbors;
        public Node() {
            val = 0;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<Node>();
        }
        public Node(int _val, ArrayList<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }


//    class Solution {
//        public Node cloneGraph(Node node) {
//            if(node==null){return null;};
//            Node ans = new Node(node.val);
//            Node [] visited = new Node[101];
//            func(ans, node , visited);
//            return ans;
//        }
//
//        public void func(Node ans, Node node, Node [] visited){
//            visited[ans.val] = ans;
//
//            for(Node nbrs : node.neighbors){
//                if(visited[nbrs.val]==null){
//                    Node nn = new Node(nbrs.val);
//                    func(nn, nbrs, visited);
//                    ans.neighbors.add(nn);
//                }
//                else{
//                    ans.neighbors.add(visited[nbrs.val]);
//                }
//            }
//        }
//    }











    class Solution {
        public Node cloneGraph(Node node) {
            if(node==null){
                return null;
            }
            Node ans= new Node(1);

            HashMap<Integer, Node> map = new HashMap<>();
            map.put(1, ans);
            HashSet<Integer> visited = new HashSet<>();
            LinkedList<Node> q= new LinkedList<>();

            q.add(node);

            while (!q.isEmpty()){
                Node rem = q.remove();

                if(visited.contains(rem.val)){
                    continue;
                }

                visited.add(rem.val);

                Node nn = map.get(rem.val);

                for(Node nbrs : rem.neighbors){
                    if(map.containsKey(nbrs.val)){
                        nn.neighbors.add(map.get(nbrs.val));
                    }
                    else{
                        Node n = new Node(nbrs.val);
                        map.put(nbrs.val, n);
                        nn.neighbors.add(n);
                    }
                    if(!visited.contains(nbrs.val)){
                        q.add(nbrs);
                    }
                }
            }

            return map.get(1);
        }
    }
}
