package abcd;

import java.util.HashMap;

public class Implement_Trie_Prefix_Tree {
    public static void main(String[] args) {

    }

    class Trie {

        public class Node{
            char data;
            boolean terminal;
            HashMap<Character, Node> children = new HashMap<>();

            public Node(char ch){
                this.data = ch;
                this.terminal = false;
            }
        }

        private Node root;

        public Trie() {
            root = new Node('*');
        }

        public void insert(String word) {
            Node curr = this.root;
            for(int i=0; i<word.length(); i++){
                char ch = word.charAt(i);
                if(curr.children.containsKey(ch)){
                    curr = curr.children.get(ch);
                }
                else{
                    Node nn = new Node(ch);
                    curr.children.put(ch, nn);
                    curr= nn;
                }
            }
            curr.terminal = true;
        }

        public boolean search(String word) {
            Node curr = this.root;
            for(int i=0; i<word.length(); i++){
                char ch = word.charAt(i);
                if(curr.children.containsKey(ch)){
                    curr = curr.children.get(ch);
                }
                else{
                    return false;
                }
            }

            return curr.terminal;
        }

        public boolean startsWith(String prefix) {
            Node curr = this.root;
            for(int i=0; i<prefix.length(); i++){
                char ch = prefix.charAt(i);
                if(curr.children.containsKey(ch)){
                    curr = curr.children.get(ch);
                }
                else{
                    return false;
                }
            }

            return true;
        }
    }
}
