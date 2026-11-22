package Questions;

public class Question876 {

	public static ListNode middleNode(ListNode head) {
		
		if(head==null || head.next==null) {
			return head==null ? null : head;
		}
		
		ListNode slow = head;
		ListNode fast=head;
		
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
		}
	return slow;
	}

	public static void main(String[] args) {

		ListNode first = new ListNode(1);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(3);

		first.next = second;
		second.next = third;

		ListNode head = first;
		
		ListNode middle=middleNode(head);
		
		System.out.println(middle.val);
	}

}
