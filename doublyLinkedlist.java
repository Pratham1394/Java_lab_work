class Node{
  int data;
  Node next;
  Node prev;
  Node(int val){
    this.data=val;
  }
}
class DoublyList{
  Node head=null;
  Node tail=null;
  // print the Doubly LinkedList method
  void printDll(){
    if(head==null){
      System.out.println("List is empty");
      return;
    }
    Node temp=head;
    while(temp!=null){
      System.out.print(temp.data + " ");
      temp=temp.next;
    }
    System.out.println();
  }
  // push the nodes in the front of the Doubly LinkedList method
  void push_front(int val){
    Node newnode=new Node(val);
    if(head==null){
      head=tail=newnode;
    } else {
      newnode.next=head;
      head.prev=newnode;
      head=newnode;
    }
  }
   // push the nodes in the back of the Doubly LinkedList method
  void push_back(int val){
    Node newnode = new Node(val);
    if(head==null){
      head=tail=newnode;
    }
    newnode.prev=tail;
    tail.next=newnode;
    tail=newnode;

  }
}
public class Main{
  public static void main(String args[]){
    DoublyList list=new DoublyList();
    for(int i=1;i<6;i++){
      list.push_front(i);
      list.push_back(i);
    }
     list.printDll();
    
  }
}
