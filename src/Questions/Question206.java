package Questions;
//206. Reverse Linked List
public class Question206 {
	
	 public static ListNode reverseList(ListNode head) {
		 
		 if(head==null || head.next==null) {
			 return head==null ? null : head;
		 }
		 
		 ListNode prev=null;
		 ListNode current = head;
		 ListNode next= null;
		 
		 while(current !=null) {
			 
			 next=current.next;
			 current.next=prev;
			 
			 prev=current;
			 current=next;
		 }
	return prev;
	 }
	
	public static void main(String[] args) {
		
		ListNode first = new ListNode(1);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(3);
		
		first.next=second;
		second.next=third;
		
		ListNode head=first;
		
		ListNode temp= reverseList(head);
		
		while(temp!=null) {
			System.out.println(temp.val);
			temp=temp.next;	
		}
	}

}
