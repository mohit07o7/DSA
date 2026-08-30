class mynnode{
    int data;
    mynnode next;
    mynnode back;

    
    mynnode(int data1){
        this.data=data1;
        this.next=null;
        this.back=null;
    }
}
public class Dll {
public static void printlist(mynnode head) {
    mynnode temp = head;
    while (temp != null) {
        System.out.print(temp.data + "<->");
        temp = temp.next;
    }
    System.out.println("null");
}

    public static mynnode arraytodll(int [] arr) {
//GIVE the edge case
        if (arr.length == 0) {
            return null;
        }
        //create the first myNode
       mynnode head=new mynnode(arr[0]);
        //keeps tracking the last visited myNode
        mynnode curr=head;
        for (int i = 1; i < arr.length ; i++) {
            //create a new myNode
            mynnode newmyNode=new mynnode(arr[i]);
            //link to the next myNode
            curr.next=newmyNode;
            newmyNode.back=curr;
            curr=newmyNode;
        }
        return head;
    }

    public static void main (String[]args){
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        mynnode head = arraytodll(arr);
        printlist(head);
    }
}