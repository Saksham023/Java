package abcd;

import java.util.HashMap;
import java.util.List;

public class Employee_Importance {
    public static void main(String[] args) {

    }

    class Employee {
        public int id;
        public int importance;
        public List<Integer> subordinates;
    };

    HashMap<Integer, Employee> map;
    public int getImportance(List<Employee> employees, int id) {
        map = new HashMap<>();
        for(Employee e : employees){
            map.put(e.id, e);
        }
        return func(id);
    }

    public int func(int id){
        Employee curr = map.get(id);
        int ans = curr.importance;

        for(int child : curr.subordinates){
            ans += func(child);
        }

        return ans;
    }

    // Without Hashmap
//    public int getImportance(List<Employee> employees, int id) {
//        Employee curr = getemp(employees, id);
//        int temp = 0;
//        for(int child : curr.subordinates){
//            temp += getImportance(employees, child);
//        }
//        return curr.importance+temp;
//    }
//
//    public Employee getemp(List<Employee> list, int id){
//        for(Employee temp : list){
//            if(temp.id == id){
//                return temp;
//            }
//        }
//        return null;
//    }
}
