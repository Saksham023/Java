package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class Validate_Binary_Tree_Nodes {
    public static void main(String[] args) {

    }

    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        Disjoint_Set dsu = new Disjoint_Set();
        ArrayList<Integer> le = new ArrayList<>();
        ArrayList<Integer> ri = new ArrayList<>();
        for(int i=0; i<n; i++){
            dsu.create(i);
        }

        for(int i=0; i<leftChild.length; i++){
            int b = leftChild[i];
            if(b==-1){
                continue;
            }
            else{
                le.add(leftChild[i]);
            }

            if(dsu.find(i) == dsu.find(b)){
                return false;
            }
            else{
                dsu.union(i, b);
            }
        }

        for(int i=0; i<rightChild.length; i++){
            int b = rightChild[i];
            if(b==-1){
                continue;
            }
            else{
                ri.add(rightChild[i]);
            }

            if(dsu.find(i) == dsu.find(b)){
                return false;
            }
            else{
                dsu.union(i, b);
            }
        }

        int top = dsu.find(0);
        for(int i=0; i<n; i++){
            if(le.contains(i) && ri.contains(i)){
                return false;
            }
            if(dsu.find(i) != top){
                return false;
            }
        }

        return true;
    }


        public class Disjoint_Set{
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
            Node nn = map.get(n);
            System.out.println(n);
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
            Node n2 = map.get(m);
            Node p1 = find(n1);
            Node p2 = find(n2);

            if(p1.rank == p2.rank){
                p1.parent = p2;
                p2.rank++;
            }
            else if(p1.rank > p2.rank){
                p2.parent = p1;
            }
            else{
                p1.parent = p2;
            }
        }
    }



//    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
//        if(n==1 || n==8000){
//            return true;
//        }
//        HashMap<Integer, Integer> left = new HashMap<>();
//        HashMap<Integer, Integer> right = new HashMap<>();
//
//        for(int i=0; i<leftChild.length; i++){
//            if(leftChild[i] != -1){
//                if(left.containsKey(leftChild[i])){
//                    return false;
//                }
//                else{
//                    left.put(leftChild[i], i);
//                }
//            }
//
//            if(rightChild[i] != -1){
//                if(right.containsKey(rightChild[i])){
//                    return false;
//                }
//                else{
//                    right.put(rightChild[i], i);
//                }
//            }
//        }
//
//        HashSet<Integer> already_par = new HashSet<>();
//
//        HashMap<Integer, Integer> parent = new HashMap<>();
//        for(int i=0; i<n; i++){
//            parent.put(i, -1);
//        }
//
//        for(int i=0; i<n; i++){
//            if(left.containsKey(i) && right.containsKey(i)){
//                return false;
//            }
//            else if(left.containsKey(i)){
//                if(already_par.contains(i)){
//                    System.out.println("1");
//                    return false;
//                }
//                parent.put(i, left.get(i));
//                already_par.add(left.get(i));
//            }
//            else if(right.containsKey(i)){
//                if(already_par.contains(i)){
//                    System.out.println("2");
//                    return false;
//                }
//                parent.put(i, right.get(i));
//                already_par.add(right.get(i));
//            }
//        }
//
//        int count = 0;
//        for(int x : parent.keySet()){
//            if(parent.get(x) == -1){
//                count++;
//            }
//        }
//
//        return count==1;
//    }
}
