package Lec56;

import Lec53.Pre_InOrder_Tree;

import java.util.ArrayList;
import java.util.Arrays;

public class map_my<K, V> {

    public class Node{
        K key;
        V value;
        Node next;

        public Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    ArrayList<Node> bucket_array;
    int size = 0;

    public map_my(int size){
        bucket_array = new ArrayList<>();
        for(int i=0; i<size; i++){
            bucket_array.add(null);
        }
    }

    public map_my(){
        this(4);
    }


    public void put(K key, V value){
        int bn = hashfunction(key);
        Node temp = bucket_array.get(bn);

        while (temp!=null){
            if(temp.key.equals(key)){
                temp.value = value;
                return;
            }

            temp = temp.next;
        }

        Node nn = new Node(key, value);
        Node head = bucket_array.get(bn);
        nn.next = head;
        bucket_array.set(bn, nn);
        this.size++;

        double lf = (this.size/this.bucket_array.size());
        int thf = 2;
        if(lf > thf){
            rehashing();
        }
    }

    public V get(K key){
        int bn = hashfunction(key);
        Node temp = bucket_array.get(bn);

        while (temp!=null){
            if(temp.key.equals(key)){
                return temp.value;
            }
            temp= temp.next;
        }

        return null;
    }


    public boolean containsKey(K key){
        int bn = hashfunction(key);
        Node temp = bucket_array.get(bn);

        while (temp!=null){
            if(temp.key.equals(key)){
                return true;
            }
            temp= temp.next;
        }

        return false;
    }


    public V remove(K key){
        int bn = hashfunction(key);
        Node temp = bucket_array.get(bn);
        Node prev = null;

        while (temp!=null){
            if(temp.key.equals(key)){
                break;
            }

            prev = temp;
            temp = temp.next;
        }

        if(temp==null){
            return null;
        }
        if(prev==null){
            bucket_array.set(bn, temp.next);
        }
        else{
            prev.next = temp.next;
        }

        this.size--;
        return temp.value;
    }


    public int hashfunction(K key){
        int hc = key.hashCode();
        int idx = hc%bucket_array.size();

        if(idx < 0){
            idx += bucket_array.size();
        }

        return idx;
    }

    public void rehashing(){
        ArrayList<Node> oba = bucket_array;
        ArrayList<Node> nba = new ArrayList<>();

        for(int i=0; i<(oba.size()*2); i++){
            nba.add(null);
        }

        bucket_array = nba;
        size = 0;

        for(Node temp : oba){
            while (temp!=null){
                this.put(temp.key, temp.value);
                temp = temp.next;
            }
        }
    }
}
