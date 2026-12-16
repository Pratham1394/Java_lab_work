class Node{
  int data;
  Node next;
  Node prev;
  Node(int val){
    this.data=val;
  }
}
class Doublylist{
  Node head=null;
  Node tail=null;
  void print_dll(){
  if(head==null){
    System.out.println("List is empty");
    return;
  }
  Node temp=head;
  while(temp!=null){
    System.out.print(temp.data + " -> ");
    temp=temp.next;
  }
  System.out.println();
  }
  void insert_node(int val){
    Node newnode=new Node(val);
    if(head==null){
      head=tail=newnode;
      return;
    }
    else{
      newnode.next=head;
      head.prev=newnode;
      head=newnode;
    }
  }
  Node insertAfterK(Node head,int k){
    Node newnode= new Node(999);
    newnode.next=null; newnode.prev=null;
    if(k==0){
      newnode.next=head;head.prev=newnode;
      return newnode;
    }
    Node temp=head;int c=1;
    while(c++<k && temp!=null) temp=temp.next;
    Node nextNode=temp.next;
    newnode.next=nextNode;
    newnode.prev=temp;
    temp.next=newnode;
    if(nextNode!=null) nextNode.prev=newnode;
    return head;


  }
}
public class main{
  public static void main(String args[]){
    Doublylist list=new Doublylist();
    list.insert_node(1);
    list.insert_node(2);
    list.insert_node(3);
    list.insert_node(4);
    list.insert_node(5);
    list.head=list.insertAfterK(list.head, 2);
    
    list.print_dll();
  }
}
