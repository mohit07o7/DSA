
  class Node{
    int data;
    Node next;
    Node(int data1){
        this.data=data1;
        this.next=null;
    }
}
public class llinsertion {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5,6,7,8,9};
        Node head=arraytoll(arr);
         head=insertll3(head,2342430,2);
        printlist(head);
    }
    public static Node arraytoll(int arr[]) {
       if (arr.length==0){
           return null;
       }
       Node head = new Node(arr[0]);
       Node current=head;
        for (int i = 1; i < arr.length ; i++) {
            current.next = new Node(arr[i]);
            current=current.next;
        }
        return  head;

    }
    public static void printlist(Node head){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.data+ " ");
            temp=temp.next;
        }
        System.out.println();
    }
    // insert at the start
    public static Node insertll(Node head,int val){
        Node newnode= new Node(val);
        newnode.next=head;
        return newnode;
    }
    //insert at the end
    public static Node insertll1(Node head,int val){
    Node temp=head;
    if(head==null){
        return null;
    }
    while(temp.next!=null){
     temp=temp.next;
    }
    Node dummy =new Node(val);
    temp.next=dummy;

    return head;
    }
    //insert at the Kth position
    public static Node insertll3(Node head,int val,int k){
        if(head==null){
            if(k==1){
                return  new Node(val);
            }
            else {
                return head;
            }
        }
        if(k==1){
            Node temp=new Node(val);
            temp.next=head;
            return  temp;
        }
       Node temp=head;
        int count=0;
        while(temp!=null){
            if(count==(k-1)){
                Node x= new Node(val);
                x.next=temp.next;
                temp.next=x;
                break;
            }
            temp=temp.next;
            count++;
            //other than k

        }
            return head;
    }
    //insert at the kth element
    public static Node insertll4(Node head,int val,int k){
        if(head==null){
           return null;
        }
        if(head.data==val){
            Node temp=new Node(val);
            temp.next=head;
            return  temp;
        }
       Node temp=head;
        while(temp.next!=null){
            if(temp.next.data==val){
                Node x= new Node(val);
                x.next=temp.next;
                temp.next=x;
                break;
            }
            temp=temp.next;
            //other than k

        }
            return head;
    }

}