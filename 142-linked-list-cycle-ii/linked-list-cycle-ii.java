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
        if(head==null) return null;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                ListNode entry=head;
                while(entry!=slow){
                    entry=entry.next;
                    slow=slow.next;
                }
                return entry;
            }
        }
        return null;
    }
    public void printResult(ListNode head){
        if(head==null){
            System.out.println("no cycle");
            return;
        }
        ListNode temp=head;
        ListNode node=detectCycle(head);
        int pos=0;
        while(temp!=node){
            
            pos++;
            temp=temp.next;
        }
        System.out.println("tail connects to node index "+pos);
    }
}