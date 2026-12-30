package leet.leet0206;

import leet.common.ListNode;
import leet.common.ListNodeUtils;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        ListNodeUtils.showNodes(
                m.reverseListRecursively(
                    ListNodeUtils.makeNode(new int[]{1, 2, 3, 4, 5})
                )
        );
        ListNodeUtils.showNodes(
                m.reverseListRecursively(
                        ListNodeUtils.makeNode(new int[]{1, 2})
                )
        );
        ListNodeUtils.showNodes(
                m.reverseListRecursively(
                        ListNodeUtils.makeNode(new int[]{1})
                )
        );
    }

    // time complexity: O(n), space complexity: O(n)
    public ListNode reverseListRecursively(ListNode head) {
        if(head == null || head.next == null) return head;
        return reverse(null, head);
    }

    public ListNode reverse(ListNode prev, ListNode head) {
        ListNode next = head.next;
        head.next = prev;
        prev = head;
        head = next;

        if(head == null) return prev;
        else return reverse(prev, next);
    }

    // ループのメモ
    // - 次のループに持ち越したいこと
    // - 今回のループですべきこと
    // - 次のループに委ねたいこと
    // - 終了の条件

    // time complexity: O(n), space complexity: O(1)
    public ListNode reverseListIteratively2(ListNode head) {
        if(head == null || head.next == null) return head;

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            // memorize
            ListNode next = curr.next;
            // work
            curr.next = prev;
            // set
            prev = curr;
            curr = next;
        }
        return prev;
    }

    // time complexity: O(2n-1) == O(n), space complexity: O(n)
    public ListNode reverseListIteratively(ListNode head) {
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
