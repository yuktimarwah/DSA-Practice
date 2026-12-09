public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode tempA = headA;
        ListNode tempB = headB;

        int lenA = 0;
        int lenB = 0;

        while (tempA != null) {
            
            lenA++;
            tempA = tempA.next;

        }

        while (tempB != null) {
            
            lenB++;
            tempB = tempB.next;

        }

        tempA = headA;
        tempB = headB;

        if ( lenA < lenB) {

            int diff = lenB - lenA;

            for (int i = 0; i < diff; i++) {

                tempB = tempB.next;

            }
        }

        else {

            int diff = lenA - lenB;

            for (int i = 0; i < diff; i++) {

                tempA = tempA.next;

            }
        }

        while (tempA != null) {

            if (tempA == tempB) {

                return tempA;

            }

            tempA = tempA.next;
            tempB = tempB.next;

        }

        return null;

    }
}
