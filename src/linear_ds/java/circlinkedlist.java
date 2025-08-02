package linear_ds.java;

class cnode{
	int data;
	cnode next;
	public cnode(int data) {
	this.data=data;
	next=null;
	}
}
class cMethod{
	static cnode head,tail;
	public static void intertatbag(int data) {
		cnode node=new cnode(data);
		if(head==null) {
			head=node;
			tail=node;
		    node.next=head;		    
		}
		else {
			node.next=head;
			head=node;
			tail.next=head;
			
	}
}
	public static void deleteAtbeg() {
		cnode temp=head;
		if(head==null && tail==null) {
			System.out.println("list is empty");
		}
		else { 
			tail.next=head.next;
			head=head.next;
			temp.next=null;
		}
	}
	public static void display() {
		cnode temp=head;
		do {
			System.out.print(temp.data+" ");
			temp=temp.next;
			
		}while(temp!=head);
		
	}
}
public class circlinkedlist extends cMethod{
	public static void main (String[]args) {
     intertatbag(3);
     intertatbag(2);
     intertatbag(1);
     intertatbag(0);
     display();
}
}