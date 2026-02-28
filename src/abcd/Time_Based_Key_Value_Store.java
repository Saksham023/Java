package abcd;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Time_Based_Key_Value_Store {
    public static void main(String[] args) {

    }

    class TimeMap {
        HashMap<String , LinkedHashMap<Integer, String>> map;
        public TimeMap() {
            map = new HashMap<>();
        }

        public void set(String key, String value, int timestamp) {
            if(map.containsKey(key)){
                LinkedHashMap<Integer, String> temp = map.get(key);
                temp.put(timestamp, value);
            }
            else{
                LinkedHashMap<Integer, String> temp = new LinkedHashMap<>();
                temp.put(timestamp, value);
                map.put(key, temp);
            }
        }

        public String get(String key, int timestamp) {
            if(map.containsKey(key)){
                LinkedHashMap<Integer, String> temp = map.get(key);
                if(temp.containsKey(timestamp)){
                    return temp.get(timestamp);
                }
                else{
                    int prev = 0;
                    for(int i=(timestamp-1); i>=1; i--){
                        if(temp.containsKey(i)){
                            return temp.get(i);
                        }
                    }
                    return "";
//                    for(int n : temp.keySet()){
//                        if(n > timestamp){
//                            break;
//                        }
//                        prev = n;
//                    }
//                    if(prev == 0){
//                        return "";
//                    }
//                    else{
//                        return temp.get(prev);
//                    }
                }
            }
            else{
                return "";
            }
        }
    }
}
