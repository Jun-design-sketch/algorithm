package leet.common;

import leet.common.ListNode.*;

public class ListNodeUtils {
    /*
     * @param ListNodeにしたい値の配列
     * @return 生成したListNode連鎖の最初
     */
    public static ListNode makeNode(int[] args) {
        ListNode head = null;
        for(int i = args.length - 1; i >= 0; i--) {
            head = new ListNode(args[i], head);
        }
        return head;
    }

    /*
     * ListNodeのvalを順を追って確認
     * @param ListNode連鎖の最初
     */
    public static void showNodes(ListNode head) {
        StringBuilder sb = new StringBuilder();

        while (head != null) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(head.val);
            head = head.next;
        }

        System.out.println(sb);
    }
}
