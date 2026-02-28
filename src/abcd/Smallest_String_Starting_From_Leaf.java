package abcd;

import Lec41.S;

import java.util.ArrayList;

public class Smallest_String_Starting_From_Leaf {
    public static void main(String[] args) {

    }

    public class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;
       TreeNode() {}
       TreeNode(int val) { this.val = val; }
       TreeNode(int val, TreeNode left, TreeNode right) {
           this.val = val;
           this.left = left;
           this.right = right;
       }
    }


    class Solution {
        String ans = "~";
        public String smallestFromLeaf(TreeNode root) {
            func(root, new StringBuilder());
            return ans;
        }

        public void func(TreeNode root, StringBuilder str){
            if(root==null){
                return;
            }
            str.append((char)('a'+root.val));

            if(root.left==null && root.right==null){
                str.reverse();
                String s = str.toString();
                str.reverse();

                if(s.compareTo(ans) < 0){
                    ans = s;
                }
            }

            func(root.left, str);
            func(root.right, str);
            str.deleteCharAt(str.length()-1);
        }
    }














//    class Solution {
//        public String smallestFromLeaf(TreeNode root) {
//            ArrayList<String> list = func(root);
//            while (list.size() > 1){
//                String s1 = list.remove(0);
//                String s2 = list.remove(1);
//
//                String co = compFinal(s1, s2);
//
//                list.add(0, co);
//            }
//            return func(root).get(0);
//        }
//
//        public ArrayList<String> func(TreeNode root){
//            if(root==null){
//                ArrayList<String> list = new ArrayList<>();
//                list.add((char)('z'+1)+"");
//                return list;
//            }
//            if(root.right==null && root.left==null){
//                ArrayList<String> list = new ArrayList<>();
//                list.add((char)('a'+root.val)+"");
//                return list;
//            }
//
//            ArrayList<String> left = func(root.left);
//            ArrayList<String> right = func(root.right);
//
//            int num = root.val;
//            char ch = (char)('a'+num);
////            System.out.println(root.val + "  "+left+"  "+right);
//            ArrayList<String> min = new ArrayList<>();
//            for(int i=0; i<left.size(); i++){
//                for(int j=0; j<right.size(); j++){
//                    ArrayList<String> temp = comp(left.get(i), right.get(i));
//                    System.out.print(root.val+" ");
//                    System.out.print(temp);
//                    System.out.println();
//                    for(int x=0; x<temp.size(); x++){
//                        String abcd = temp.get(x)+ch;
//                        min.add(abcd);
//                    }
//                }
//            }
//            System.out.print(root.val+" ");
//            System.out.print(min);
//            System.out.println();
//
//            return min;
//        }
//
//        public ArrayList<String> comp(String s1, String s2){
//            ArrayList<String> list = new ArrayList<>();
//            int i =0, j=0;
//            if(s1.length()==0){
//                list.add(s2);
//                return list;
//            }
//            if(s2.length()==0){
//                list.add(s1);
//                return list;
//            }
//
//            while (i<s1.length() && j<s2.length()){
//                char ch1 = s1.charAt(i);
//                char ch2 = s2.charAt(j);
//
//                if(ch1 < ch2){
//                    list.add(s1);
//                    return list;
//                }
//                else if(ch2<ch1){
//                    list.add(s2);
//                    return list;
//                }
//
//                i++;
//                j++;
//            }
//
//            list.add(s1);
//            list.add(s2);
//
//            return list;
//        }
//
//        public String compFinal(String s1, String s2){
//            int i =0, j=0;
//
//            while (i<s1.length() && j<s2.length()){
//                char ch1 = s1.charAt(i);
//                char ch2 = s2.charAt(j);
//
//                if(ch1 < ch2){
//                    return s1;
//                }
//                else if(ch2<ch1){
//                    return s2;
//                }
//
//                i++;
//                j++;
//            }
//
//            if(i==s1.length()){
//                return s1;
//            }
//            if(j==s2.length()){
//                return s2;
//            }
//
//            return "";
//        }
//    }
}
