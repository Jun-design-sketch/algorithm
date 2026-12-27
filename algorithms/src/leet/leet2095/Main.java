package leet.leet2095;

import java.util.ArrayList;
import leet.common.*;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        ListNodeUtils.showNodes(
            m.deleteMiddle(
                ListNodeUtils.makeNode(
                    new int[] {1,3,4,7,1,2,6}
                )
            )
        ); // {1,3,4,1,2,6}
        ListNodeUtils.showNodes(
            m.deleteMiddle(
                ListNodeUtils.makeNode(
                    new int[] {1,2,3,4}
                )
            )
        ); // {1,2,4}
        ListNodeUtils.showNodes(
                m.deleteMiddle(
                    ListNodeUtils.makeNode(
                        new int[] {2,1}
                    )
                )
        ); // {2}
    }

    public ListNode deleteMiddle1(ListNode head) {
        ArrayList<ListNode> l = new ArrayList<>();
        int index = 0;
        while(null != head) {
            l.add(head);
            index++;
            head = head.next;
        }
        if(index == 1) return null;

        int removeIndex = index / 2;
        l.get(removeIndex-1).next = l.size() - 1 >= removeIndex + 1 ? l.get(removeIndex+1) : null;
        return l.get(0);
    }

    public ListNode deleteMiddle(ListNode head) {
        // count
        int count = 0;
        ListNode countHead = head;
        while(null != countHead) {
            count++;
            countHead = countHead.next;
        }
        if(count == 1) return null;

        // move, set
        int removeIndex = count / 2;
        int curr = 0;
        ListNode currNode = head;
        while(curr < removeIndex - 1) {
            currNode = currNode.next;
            curr++;
        }
        currNode.next = currNode.next.next;

        return head;
    }
}
