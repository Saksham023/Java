package Lec50;

public class MergeTwoSortedLists {
	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}

		class Solution {
			public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
				ListNode temp = new ListNode(-1);
				ListNode prev = temp;
				while (l1 != null && l2 != null) {
					if (l1.val <= l2.val) {
						temp.next = l1;
						l1 = l1.next;
					} else {
						temp.next = l2;
						l2 = l2.next;
					}
					temp = temp.next;
				}
				if (l1 == null) {
					temp.next = l2;
				}
				if (l2 == null) {
					temp.next = l1;
				}
				
				return  prev.next;

			}
		}



		//MY solution
		class SolutionMy {
			public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
				ListNode ans = new ListNode(0);
				func(list1, list2, ans);
				return ans.next;
			}

			public void func(ListNode l1, ListNode l2, ListNode ans){
				if(l1==null && l2==null){
					return;
				}
				if(l1==null && l2!=null){
					ans.next = new ListNode(l2.val);
					l2 = l2.next;
				}
				else if(l1!=null && l2==null){
					ans.next = new ListNode(l1.val);
					l1 = l1.next;
				}
				else{
					if(l1.val <= l2.val){
						ans.next = new ListNode(l1.val);
						l1 = l1.next;
					}
					else{
						ans.next = new ListNode(l2.val);
						l2 = l2.next;
					}
				}
				func(l1,l2,ans.next);
			}
		}
	}
}
