//public class mergell {
//    /**
//     * Definition for singly-linked list.
//     * public class ListNode {
//     *     int val;
//     *     ListNode next;
//     *     ListNode() {}
//     *     ListNode(int val) { this.val = val; }
//     *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//     * }
//     */








//    class Solution {
//        public ListNode sortList(ListNode head) {
//            return mergesort(head);
//        }
//        public ListNode mergesort(ListNode head){
//            if(head==null || head.next==null){
//                return head;
//            }
//            ListNode prev=null;
//            ListNode slow=head;
//            ListNode fast=head;
//            while(fast!=null && fast.next!=null){
//                prev=slow;
//                slow=slow.next;
//                fast=fast.next.next;
//            }
//            prev.next=null;
//            ListNode head1=mergesort(head);
//            ListNode head2=mergesort(slow);
//            ListNode ans=merge(head1,head2);
//            return ans;
//        }
//        public ListNode merge(ListNode head11,ListNode head12){
//            ListNode dummy=new ListNode(-1);
//            ListNode temp=dummy;
//            while(head11!=null && head12!=null){
//                if(head11.val<=head12.val){
//                    temp.next=new ListNode(head11.val);
//                    head11=head11.next;
//                }
//                else{
//                    temp.next=new ListNode(head12.val);
//                    head12=head12.next;
//                }
//                temp=temp.next;
//            }
//            while(head11!=null){
//                temp.next=new ListNode(head11.val);
//                head11=head11.next;
//                temp=temp.next;
//            }
//            while(head12!=null){
//                temp.next=new ListNode(head12.val);
//                head12=head12.next;
//                temp=temp.next;
//            }
//            return dummy.next;
//        }
//    }
//}
