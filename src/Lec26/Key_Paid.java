package Lec26;

import java.util.ArrayList;
import java.util.List;

public class Key_Paid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		keypiad("12", "");

	}

	static String[] key = { "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };


	class Solution {
		static String[] key = { "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
		public List<String> letterCombinations(String digits) {
			List<String> list = new ArrayList<>();
			if(digits.length()==0){
				return list;
			}
			func(digits, "", list);
			return list;
		}

		public void func(String ques, String ans, List<String> list){
			if(ques.length()==0){
				list.add(ans);
			}

			char ch = ques.charAt(0);
			String str = key[ch-'1'];

			for(int i=0; i<str.length(); i++){
				func(ques.substring(1), ans+str.charAt(i), list);
			}
		}
	}

	public static void keypiad(String ques, String ans) {// 123,""
		
		if(ques.length()==0) {
			System.out.println(ans);
			return;
		}

		char ch = ques.charAt(0);// 1
		String keyString = key[ch - 48];// 49-48

		for (int i = 0; i < keyString.length(); i++) {
			keypiad(ques.substring(1), ans + keyString.charAt(i));//23,a

		}

	}

}
