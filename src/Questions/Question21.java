package Questions;
//21. Merge Two Sorted Lists

class ListNode {
	
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
	}
}

public class Question21 {
	
	public static ListNode mergeTwoLists(ListNode head1, ListNode head2) {
		
		if(head1==null || head2==null) {
			return head1==null ? head2 : head1;
		}
		
		if(head1.val<=head2.val) {
			head1.next=mergeTwoLists(head1.next, head2);
			return head1;
		}else {
			head2.next=mergeTwoLists(head1, head2.next);
			return head2;
		}	
	}

	public static void main(String[] args) {
		
		ListNode first1 = new ListNode(1);
		ListNode second1 = new ListNode(2);
		ListNode third1 = new ListNode(3);
		
		ListNode head1=first1;
		
		first1.next=second1;
		second1.next=third1;
		third1.next=null;
		
		
		ListNode first2 = new ListNode(1);
		ListNode second2 = new ListNode(3);
		ListNode third2 = new ListNode(4);
		
		ListNode head2=first2;
		
		first2.next=second2;
		second2.next=third2;
		third2.next=null;
		
		ListNode temp = mergeTwoLists(head1, head2);
		
		while(temp!=null) {
			System.out.println(temp.val);
			temp=temp.next;
		}
	}
}
