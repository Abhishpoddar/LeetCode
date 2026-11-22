package Questions;
//142. Linked List Cycle II
public class Question142 {
	
	public static ListNode detectCycle(ListNode head) {
		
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
			return null;
		}
		
		slow = head;
		
		while(slow!=fast) {
			slow=slow.next;
			fast=fast.next;
		}
	return slow;	
	}
	
	public static void main(String[] args) {
		
		ListNode first = new ListNode(3);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(0);
		ListNode forth = new ListNode(4);

		first.next = second;
		second.next = third;
		third.next=forth;
		forth.next=second;

		ListNode head = first;
		
		ListNode starting =detectCycle(head);
		
		System.out.println(starting.val);
	}

}
