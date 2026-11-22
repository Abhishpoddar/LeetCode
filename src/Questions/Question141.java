package Questions;
//141. Linked List Cycle
public class Question141 {
	
	public static boolean hasCycle(ListNode head) {
		
		if(head==null || head.next==null) {
			return false;
		}
		
		ListNode slow = head;
		ListNode fast = head;
		
		boolean isCycle=false;
		
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
			
			if(slow==fast) {
				isCycle=true;
				break;
			}
		}
		
		if(!isCycle) {
			return false;
		}
		
		slow = head;
		
		while(slow!=fast) {
			slow=slow.next;
			fast=fast.next;
		}
	return true;	
	}
	
	public static void main(String[] args) {
		
		ListNode first = new ListNode(3);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(0);
		ListNode forth = new ListNode(0);

		first.next = second;
		second.next = third;
		third.next=forth;
		forth.next=second;

		ListNode head = first;
		
		System.out.println(hasCycle(head));
	}

}
