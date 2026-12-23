/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode s = head;
        ListNode f = head;
       
        while(f!=null&&f.next!=null){
            s=s.next;
            f =f.next.next;
            if(s==f){
                 if(s==f){
                ListNode temp = head;

                while(temp!=s){
                    temp = temp.next;
                    s = s.next;
                }
                return temp;
            }
            }
        }
        return null;
    }
}