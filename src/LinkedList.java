public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node (int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // add first in the linkedList
    public void addfirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    // add last in linkedlist
    public void addlast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    // print the linkedlist
    public void print(){
        if(head==null){
            System.out.println("linkedlist is empty ");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    // add middle in the linkedlist
    public void addmiddle(int index,int data){
        if(index==0){
            addfirst(data);
            return;
        }
        Node newNode=new Node(data);
        Node temp=head;
        int i=0;
        while(i < index-1 && temp.next != null){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;

        if(newNode.next==null){
            tail=newNode;
        }
        size++;
    }
    // remove first node
    public int removeFirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        int val=head.data;
        if(size==1){
            head=tail=null;
            size=0;
            return val;
        }
        head=head.next;
        size--;
        return val;
    }

    // search in linkedlist by iteration
    public int search(int key){
        Node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

    // searching using recursion
    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
        int i=helper(head.next,key);
        if(i==-1){
            return -1;
        }
        return i+1;
    }
    public int recursive(int key){
        return helper(head,key);
    }

    public void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
//   public void deleteNode(int n){
//        int size=0;
//        Node temp=head;
//        while(temp!=null){
//             temp=temp.next;
//             size++;
//        }
//        if(n==size){
//            head=head.next;
//        }
//        int i=1;
//        int itofind=size-n;
//
//   }


    //cycle detection in linkedlist;
    public static boolean cycle(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        head=new Node(1);
        head.next=new Node(2);
        head.next.next=new Node(3);
        head.next.next.next=head;
        System.out.println(cycle());
    }
}
