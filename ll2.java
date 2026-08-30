/* 1. class Node
 2. public class ll{
        2.1 main func
        2.2 func2(array -> ll)
        2.3 print the ll
 */

import javax.swing.*;

class Node2{
    int data;
    Node next;

    Node2(int data1){
        this.data=data1;
        this.next=null;
    }
}

public class ll2 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5,6,7,8,9};
        Node head = ll2(arr);
        int k=6;
        /*printll(head);*/
        /*System.out.print(lengthofll(head));*/
        /*head =deletell(head);head =deletell1(head);*/
/*
        head=deletell2(head,k);
*/

        printll(head);
    }

    //  array to linked list
    public static Node ll2(int[] arr) {
        if (arr.length == 0) {
            return null;
        }
        Node head = new Node(arr[0]);
        Node current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new Node(arr[i]);
            current = current.next;
        }
        return head;
    }

    // print linked list
    public static void printll(Node head) {
        Node head1 = head;
        while (head1 != null) {
            System.out.print(head1.data + " ");
            head1 = head1.next;
        }
        System.out.println();
    }

        public static int lengthofll(Node head){
            int count = 0;
            Node temp = head;
            while (temp != null) {
                temp = temp.next;
                count++;
            }
            return count;
        }

    /*public static Node deletell(Node head) {
            if (head==null){
                return null;
            }
            head =head.next;
            return head;
    }
    public static Node deletell1(Node head){
        if(head==null|| head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return  head;
    }*/
    public static Node deletell2(Node head,int el){
        if(head==null){
            return null;
        }
        if(head.data==el){
            return head.next;
        }
        Node temp=head;

        while (temp!=null&&temp.next.data!=el){
            temp =temp.next;
        }

        if(temp.next==null){
            return head;
        }
            temp.next=temp.next.next;
        return head;
    }


    }


