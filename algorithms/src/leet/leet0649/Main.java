package leet.leet0649;

import java.util.ArrayDeque;
import java.util.Queue;

// 文字自体ではなく、順番を資料構造に保存する
// グループ毎のQueueにすることで探索費用を抑えられる
// ループをindex増加で表す
public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(main.predictPartyVictory("RD")); // Radiant
        System.out.println(main.predictPartyVictory("RDD")); // Dire
    }

    public String predictPartyVictory(String senate) {
        Queue<Integer> r = new ArrayDeque<>();
        Queue<Integer> d = new ArrayDeque<>();

//        String[] sa = senate.split("");
        for (int i = 0; i < senate.length(); i++) {
//            if (sa[i].equals("R")) {
            if (senate.charAt(i) == 'R') {
                r.add(i);
            } else {
                d.add(i);
            }
        }

        while (!r.isEmpty() && !d.isEmpty()) {
            int rCurr = r.poll();
            int dCurr = d.poll();

//            int winner = Integer.min(rCurr, dCurr);
//            if(rCurr == winner) {
            if(rCurr < dCurr) {
                r.add(rCurr+senate.length());
            } else {
                d.add(dCurr+senate.length());
            }
        }

        if(r.isEmpty()) return "Dire";
        else return "Radiant";
    }
}
