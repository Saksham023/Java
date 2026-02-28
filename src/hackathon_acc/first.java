package hackathon_acc;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;


public class first {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine().trim());
        String[] command = new String[N];
        for(int i_command = 0; i_command < N; i_command++)
        {
            command[i_command] = br.readLine();
        }

        int[] out_ = solve(N, command);
        System.out.print(out_[0]);
        for(int i_out_ = 1; i_out_ < out_.length; i_out_++)
        {
            if(out_[i_out_] == -1){
                System.out.print("\n" + "undefined");
            }
            else{
                System.out.print("\n" + out_[i_out_]);
            }
        }

        wr.close();
        br.close();
    }

    static ArrayList<Integer> list;

    static int[] solve(int N, String[] command){
        // Your code goes here
        list=new ArrayList<>();
        HashMap<Character, Integer> map = new HashMap<>();
        func(command, map, 0);
        int[] result = new int[list.size()+1];
        for(int i=0; i<list.size(); i++){
            result [i+1] = list.get(i);
        }
        return result;
    }

    public static int func(String [] arr, HashMap<Character, Integer> map_temp, int idx){
        HashMap<Character, Integer> map = (HashMap<Character, Integer>) map_temp.clone();
        while(idx<arr.length && !arr[idx].equals("}")){
            if(arr[idx].charAt(0) == 'a'){
                char ch = arr[idx].charAt(7);
                int val = Integer.parseInt(arr[idx].substring(9, arr[idx].length()));
//                System.out.println(arr[idx]);
//                System.out.println(val);
                map.put(ch, val);
                idx++;
            }

            else if(arr[idx].charAt(0) == 'p'){
                char ch = arr[idx].charAt(6);
                list.add(map.getOrDefault(ch, -1));
                idx++;
            }

            else if(arr[idx].charAt(0) == '{'){
                idx = func(arr, map, idx+1);
            }
        }
        return idx+1;
    }
}