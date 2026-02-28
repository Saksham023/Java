package abcd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class Keys_and_Rooms {
    public static void main(String[] args) {

    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        HashSet<Integer> visited = new HashSet<>();
        LinkedList<Integer> q = new LinkedList<>();

        for(int i=0; i<rooms.get(0).size(); i++){
            q.add(rooms.get(0).get(i));
        }

        while (!q.isEmpty()){
            int temp = q.remove();

            if(visited.contains(temp)){
                continue;
            }

            visited.add(temp);

            for(int i=0; i<rooms.get(temp).size(); i++){
                if(!visited.contains(rooms.get(temp).get(i))){
                    q.add(rooms.get(temp).get(i));
                }
            }
        }

        for(int i=0; i<rooms.size(); i++){
            if(!visited.contains(i)){
                return false;
            }
        }

        return true;
    }
}
