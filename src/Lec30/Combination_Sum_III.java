package Lec30;
import java.util.*;
public class Combination_Sum_III {

	public List<List<Integer>> combinationSum3(int k, int n) {
	    
	       List<List<Integer>> ans = new ArrayList<>();
			List<Integer> list = new ArrayList<>();
			boolean [] board = new boolean [9]; 
//	        combination(board, k, 0,list,ans, 0,0,n);
			prac(n, k, 0, list, ans, 1, 0);
	        return ans;
	}


	public static void func(int sum, int left, int start, List<Integer> list, List<List<Integer>> ans){
		if(sum==0 && left==0){
			ans.add(new ArrayList<>(list));
			return;
		}

		for(int i=start; i<=9; i++){
			if(sum>=i){
				list.add(i);
				func(sum-i, left-1, i+1, list, ans);
				list.remove(list.size()-1);
			}
		}
	}











	public static void prac(int n, int tq, int qpsf, List<Integer> list ,List<List<Integer>> ans, int start, int curr_sum){
		if(tq == qpsf){
			if(curr_sum==n){
				ans.add(new ArrayList<>(list));
			}
			return;
		}
		for(int i=start; i<=9; i++){
			if(curr_sum+i <= n){
				list.add(i);
				prac(n, tq, qpsf+1, list, ans, i+1, curr_sum+i);
				list.remove(list.size()-1);
			}
		}
	}

		public static void func(int n, int tq, int qpsf, List<Integer> list ,List<List<Integer>> ans, int start, int curr_sum){
			if(tq == qpsf){
				if(curr_sum == n){
					ans.add(new ArrayList<>(list));
				}
				return;
			}
			for(int i=start; i<=9; i++){
				if(curr_sum+i <= n){
					list.add(i);
					func(n, tq, qpsf+1, list, ans, i+1, curr_sum+i);
					list.remove(list.size()-1);
				}
			}
		}

	    public static void combination(boolean[] board, int tq, int qpsf,List<Integer> list ,List<List<Integer>> ans ,int last_idx,int sum,int n) {
			if(tq==qpsf) {
				//System.out.println(ans);
	            if(sum==n)
				ans.add(new ArrayList<Integer>(list));
				return;
			}
			
			for (int i = last_idx; i < board.length; i++) {
				if(!board[i]) {
					board[i]=true;//do
					list.add(i+1);
					combination(board, tq, qpsf+1,list,ans ,i+1,sum+(i+1),n);//work
					board[i]=false;//undo
					list.remove(list.size()-1);
				}
			}
		}
	}