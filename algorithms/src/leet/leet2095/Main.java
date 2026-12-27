package leet.leet2095;

import java.util.ArrayList;

public class Main {
    /**
     * Definition for singly-linked list.
     */
    static public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /*
    * @param ListNodeにしたい値の配列
    * @return 生成したListNode連鎖の最初
     */
    private ListNode makeNode(int[] args) {
        ListNode last = new ListNode(args[args.length-1]);
        for(int i = args.length-2; i >= 0; i--) {
            last = new ListNode(args[i], last);
        }
        return last; // head
    }

    /*
    * ListNodeのvalを順を追って確認
    * @param ListNode連鎖の最初
     */
    private void showNodes(ListNode head) {
        StringBuilder sb = new StringBuilder();
        while(head != null) {
            sb.append(head.val + " ");
            head = head.next;
        }
        sb.setLength(sb.length()-1);
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.showNodes(
            m.deleteMiddle(
                m.makeNode(
                    new int[] {1,3,4,7,1,2,6}
                )
            )
        ); // {1,3,4,1,2,6}
        m.showNodes(
            m.deleteMiddle(
                m.makeNode(
                    new int[] {1,2,3,4}
                )
            )
        ); // {1,2,4}
        m.showNodes(
                m.deleteMiddle(
                    m.makeNode(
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
