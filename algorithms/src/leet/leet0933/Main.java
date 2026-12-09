package leet.leet0933;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        RecentCounter rc = new RecentCounter();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
// ・QueueはFIFOだから、要らなくなった古いものから出せる
// 　入れられる度にQueueのFOが古いかをみて、取り出す
// ・最悪全部古くて取り出すかもしれないね
class RecentCounter {
    private final Queue<Integer> q = new ArrayDeque<>();

    public RecentCounter() {
    }

    public int ping(int t) {
        q.add(t);
        while(q.peek() != null){
            if(q.peek() < t - 3000) q.remove();
            else break;
        }
        return q.size();
    }
}
