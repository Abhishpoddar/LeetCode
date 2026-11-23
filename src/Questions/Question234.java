package Questions;

class LinkedList{
	
	private class Node{
		
		Object data;
		Node next;
		
		Node(Object data){
			this.data=data;
			this.next=null;
		}
	}
	
	Node head;
	
	
	public boolean add(Object data) {
		Node current = new Node(data);
		
		Node temp=head;
		
		if(temp==null) {
			head=current;
		}
		else if(temp.next==null) {
			temp.next=current;
		}
		else {
			
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=current;
		}
	return true;	
	}
	
	
	public void print() {
		
		Node temp=head;
		
		if(temp==null) {
			System.out.println("List is empty !!");
		}
		else {
			while(temp!=null) {
				System.out.println(temp.data);
				temp=temp.next;
			}
		}
	}
	
	public Node reverse(Node head) {
		this.head=head;
		if(head==null || head.next==null) {
			return head==null ? null : head;
		}
		
		Node prev=null;
		Node current=head;
		Node next=null;
		
		while(current!=null) {
			
			next=current.next;
			current.next=prev;
			
			prev=current;
			current=next;
		}
	return prev;	
	}
	
	public boolean isPallindrome() {
		
		if(head==null || head.next==null) {
			return true;
		}
		
		Node slow=head;
		Node fast=head;
		
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
		}
		
		if(fast!=null) {//for even length
			slow=slow.next;
		}
		
		Node first=head;
		Node second=reverse(slow);
		
		while(first!=null && second!=null) {
			if(first.data!=second.data) {
				return false;
			}
			
			first=first.next;
			second=second.next;
		}
	return true;	
	}
	
	
}


public class Question234 {
	
	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(2);
		list.add(1);
		
		list.print();
		
		System.out.println(list.isPallindrome());
		
		
		
	}

}
