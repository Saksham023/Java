package Lec31;

public class Tilling_Problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(TillingProblem(7));
	}

	public static int TillingProblem(int n) {// 1*4
		if(n<2) {
			return 1;
		}
		
		int h = TillingProblem(n-2);
		int v = TillingProblem(n-1);
		return h+v;
	}
}