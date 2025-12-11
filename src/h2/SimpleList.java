package h2;

public class SimpleList {
	
	public Node head;
	
	public SimpleList() {
		
		head = new Node(Integer.MIN_VALUE);
	}
	
	public Node getFirst() {
		
		if(head.next == null) {
			return null;
		}
		
		return head.next;
		
	}
	
	public Node getLast() {
		
		if(head.next == null) {
			return null;
		}
		
		Node actual = head.next;
		
		while(actual.next != null) {
			actual = actual.next;
		}
		return actual;
	}
	
	public void append(int newValue) {
		
		Node newNode = new Node(newValue);
		
		if(head.next == null) {
		head.next = newNode;
		return;
		
	}
		
		Node actual = head.next;
		while(actual.next != null) {
		actual = actual.next;
	}
		actual.next = newNode;
	}
	
	public Node findFirst(int value) {
		
		Node actual = head.next;
		
		while(actual != null) {
			if(actual.value == value) {
				return actual;
			}
			actual = actual.next;
		}
			return null;
			
		}
	
	public boolean insertAfter(int preValue, int newValue) {
		
		Node preNode = findFirst(preValue);
		
		if(preNode == null) {
			return false;
		}
		
		Node newNode = new Node(newValue);
		
		newNode.next = preNode.next;
		preNode.next = newNode;
		
		return true;
		
	}
	
	public boolean delete(int value) {
		
		Node previous = head;
		Node actual = head.next;
		
		while(actual != null) {
			
			if(actual.value == value) {
				previous.next = actual.next;
				
				return true;
				
			}
			
			previous = actual;
			actual = actual.next;
	
		}
		
			return false;
			
	}
	}
	

