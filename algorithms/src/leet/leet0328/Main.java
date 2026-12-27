package leet.leet0328;

import leet.common.ListNodeUtils;
import leet.common.ListNode;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        ListNodeUtils.showNodes(
            m.oddEvenList(
                ListNodeUtils.makeNode(
                    new int[] {1,2,3,4,5}
                )
            )
        ); // {1,3,5,2,4}
        ListNodeUtils.showNodes(
            m.oddEvenList(
                ListNodeUtils.makeNode(
                        new int[] {2,1,3,5,6,4,7}
                )
            )
        ); // {2,3,6,7,1,5,4}
        ListNodeUtils.showNodes(
            m.oddEvenList(
                    ListNodeUtils.makeNode(
                        new int[] {1,1}
                    )
            )
        );
    }

    public ListNode oddEvenList(ListNode head) {
        // check
        if(head == null) return null;

        // find last element
        ListNode last = head;
        int count = 1;
        while(null != last && last.next != null) {
            last = last.next;
            count++;
        }
        if (count <= 2) return head; // no need to re-arrange

        // re-arrange elements
        ListNode pointer = head;
        int reCount = 1;
        while(reCount <= count / 2) {
            boolean hasNext = null != pointer.next;
            ListNode moving;
            ListNode toBeNext;

            if(hasNext) {
                moving = pointer.next;
                toBeNext = pointer.next.next;

                pointer.next = toBeNext;
                pointer = toBeNext;

                last.next = moving;
                last = moving;
            }
            reCount++;
        }
        last.next = null;
        return head;
    }
}
