package devrev;

import java.util.*;

public class file_name {
    public static void main(String[] args) {

    }

    public static List<String> func(List<String> list){
        List<String> ans = new ArrayList<>();

        for(String str : list){
            if(ans.contains(str)){
                int count = 1;
                while (true){
                    String check = str + '(' + count + ')';
                    if(ans.contains(check)){
                        count++;
                    }
                    else{
                        ans.add(check);
                        break;
                    }
                }
            }
            else{
                ans.add(str);
            }
        }

        return ans;
    }
}
