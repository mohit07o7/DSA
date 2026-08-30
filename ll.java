public class ll{
    public static void main(String[] args){
        int[] arr={1,2,3,5};
        Node y= new Node(arr[3]);
        System.out.println(y.data);
    }
}
class Node1{
    int data;
    Node1 next;

    Node1(int data1,Node1 next1){
        this.data=data1;
        this.next=next1;
    }
    Node1(int data1){
        this.data=data1;
        this.next=null;
    }
}
