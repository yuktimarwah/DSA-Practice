class Solution {
    
    public ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {

            ListNode agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }

        return prev;
    }
    public boolean isPalindrome(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {

            slow = slow.next;
            fast = fast.next.next;

        }

        ListNode rev = reverse(slow.next);
        slow.next = rev;

        ListNode t1 = head;
        ListNode t2 = slow.next;

        while (t2 != null) {

            if (t1.val != t2.val) {
                return false;
            }

            t1 = t1.next;
            t2 = t2.next;

        }

        return true;
    }
}
