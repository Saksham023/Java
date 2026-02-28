package Lec25;

public class Coin_Toss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 3;
		cointoss(n, "");
		System.out.println("abcd");
//		no_2_consec_head(n, "");

	}

	public static void no_2_consec_head(int n, String ans){
		if(n==0){
			System.out.println(ans);
			return;
		}
		if(ans.length() == 0 || ans.charAt(ans.length()-1) == 'T'){
//			System.out.println(ans);
//			System.out.println("***");
			no_2_consec_head(n-1, ans+"H");
		}
		no_2_consec_head(n-1, ans+"T");
	}

	public static void cointoss(int n, String ans) {
		if (n == 0) {
			System.out.println(ans);
			return;
		}

		// head
		cointoss(n - 1, ans + "H");
		// tail
		cointoss(n - 1, ans + "T");

	}

}
