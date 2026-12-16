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
  boolean is_palindrome(){
    Node left=head;
    Node right=tail;
    while(left!=null && right!=null && left!=right && left.prev!=right){
      if(left.data!=right.data){
        return false;
      }
      left=left.next;
      right=right.prev;
    }
    return true;
  }
}
public class main{
  public static void main(String args[]){
    Doublylist list=new Doublylist();
    list.insert_node(1);
    list.insert_node(2);
    list.insert_node(2);
    list.insert_node(1);
    list.print_dll();
    System.out.println(list.is_palindrome());
    
    
  }
}
