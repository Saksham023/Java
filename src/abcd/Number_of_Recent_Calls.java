package abcd;

import java.util.LinkedList;

public class Number_of_Recent_Calls {
    public static void main(String[] args) {

    }

    class RecentCounter {

        LinkedList<Integer> q;

        public RecentCounter() {
            q = new LinkedList<>();
        }

        public int ping(int t) {
            q.add(t);
            while (!q.isEmpty()  && q.peek() < (t-3000)){
                q.remove();
            }
            return q.size();
        }
    }
}
