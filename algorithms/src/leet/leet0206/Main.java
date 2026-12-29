package leet.leet0206;

import leet.common.ListNode;
import leet.common.ListNodeUtils;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        ListNodeUtils.showNodes(
                m.reverseList(
                    ListNodeUtils.makeNode(new int[]{1, 2, 3, 4, 5})
                )
        );
        ListNodeUtils.showNodes(
                m.reverseList(
                        ListNodeUtils.makeNode(new int[]{1, 2})
                )
        );
        ListNodeUtils.showNodes(
                m.reverseList(
                        ListNodeUtils.makeNode(new int[]{1})
                )
        );
    }

    // time complexity: O(2n-1) == O(n), space complexity: O(n)
    public ListNode reverseList(ListNode head) {
        List<ListNode> l = new ArrayList<>();
        if(head == null || head.next == null) return head;

        while(null != head) {
            l.add(head);
            head = head.next;
        }
        for(int i = l.size()-1; i >= 1; i--) {
            l.get(i).next = l.get(i-1);
        }
        l.get(0).next = null;
        return l.get(l.size()-1);
    }
}
