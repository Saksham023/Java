package Lec58;

import java.util.ArrayList;

public class Magic_Number {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 10000000;
		ArrayList<Integer> list = new ArrayList<>();
		func(n, list);
		System.out.println(list.get(n-1));
		System.out.println(nthnuber(n));
	}

	public static int nthnuber(int n) {
		int mul = 5;
		int ans = 0;
		while (n > 0) {
			if ((n & 1) != 0) {
				ans = ans + mul;
//				System.out.println(n +"  "+ans);
			}
			n >>= 1;// n=n>>1
			mul *= 5;
		}
		return ans;
	}


	// without bit-masking
	public static void func(int n, ArrayList<Integer> list){
		list.add(5);

		int curr = 5;
		while (list.size() < n){
			curr *= 5;
			list.add(curr);
			int size = list.size();
			for(int i=0; i<(size-1); i++){
				list.add(list.get(i)+curr);
			}
		}
	}
}