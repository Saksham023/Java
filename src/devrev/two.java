package devrev;

import java.util.*;

public class two {
    public static void main(String[] args) {
        String str = "abc def ghi";
        String [] arr = spl(str);
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
    }

    public static String [] spl(String str){
        String [] arr = new String[3];
        int si = 0;
        int idx = 0;

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i) == ' '){
                arr[idx] = str.substring(si, i);
                si = i+1;
                idx++;
            }
        }
        arr[2] = str.substring(si);
        return arr;
    }

    public static List<String> func(List<String> logs){
        int si = logs.size();
        HashMap<String, String> reg = new HashMap<>();
        HashMap<String, String> login = new HashMap<>();

        List<String> list = new ArrayList<>();

        for (String temp : logs) {
            String[] arr = temp.split("\\s+");
            if (arr[0].equals("register")) {
                if (reg.containsKey(arr[1])) {
                    list.add("Username already exists");
                } else {
                    list.add("Registered Successfully");
                    reg.put(arr[1], arr[2]);
                }
            } else if (arr[0].equals("login")) {
                if (reg.containsKey(arr[1])) {
                    if (login.containsKey(arr[1])) {
                        list.add("Login Unsuccessful");
                    } else {
                        if (reg.get(arr[1]).equals(arr[2])) {
                            list.add("Logged In Successfully");
                            login.put(arr[1], arr[2]);
                        } else {
                            list.add("Login Unsuccessful");
                        }
                    }
                } else {
                    list.add("Login Unsuccessful");
                }
            } else {
                if (reg.containsKey(arr[1])) {
                    if (login.containsKey(arr[1])) {
                        list.add("Logged Out Successfully");
                        login.remove(arr[1]);
                    } else {
                        list.add("Logout Unsuccessful");
                    }
                } else {
                    list.add("Logout Unsuccessful");
                }
            }
        }
        return list;
    }

}
