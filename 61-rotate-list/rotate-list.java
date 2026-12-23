class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        ListNode s =head;
        int n=1;
        while(s.next!=null){
            s=s.next;
            n++;
        }
        s.next=head;
        k=k%n;
        int count =n-k;
        while(count>0){
            s=s.next;
            count--;
        }

        head= s.next;
        s.next =null;
        return head;
    }
}