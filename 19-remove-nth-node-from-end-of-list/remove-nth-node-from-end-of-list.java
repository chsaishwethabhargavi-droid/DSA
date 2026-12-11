/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp =head;
        int count=0;
        if(head.next==null){
            head=null;
            return head;
        }
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        n=count-n-1;
        temp=head;
        if(n==-1){
            return head.next;
        }
        while(n>0&&temp!=null){
            temp=temp.next;
            n--;
        }
        temp.next = temp.next.next;
        return head;
    }
}