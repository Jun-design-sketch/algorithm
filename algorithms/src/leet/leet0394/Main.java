package leet.leet0394;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.decodeString("3[a]2[bc]")); // "aaabcbc"
        System.out.println(m.decodeString("3[a2[c]]")); // "accaccacc"
        System.out.println(m.decodeString("2[abc]3[cd]ef")); // "abcabccdcdcdef"
    }

    // 資料構造：Stack(一番奥の数字がLI、かつFOである必要がある)
    // ループの構造 : 文字ごとのループ
    // 状態：数字入れ、数字出し、文字列製造、文字列コピー
    // 分岐：数字(stack入れ・出し）、a-z(文字列製造)
    // [ = 外側の作業を保存し、新たな奥の文字列合成を開始
    // ] = 奥の文字列合成が完了し、外側の作業にマージ
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        StringBuilder repeatCount = new StringBuilder();
        StringBuilder currentString = new StringBuilder();

        for(char el : s.toCharArray()) {
            int ascii = (int) el;
            if (47 < ascii && ascii < 58) {
                // 数字
                repeatCount.append(el);
            } else if ( ascii == 91 ) {
                // [
                countStack.push(Integer.valueOf(repeatCount.toString()));
                stringStack.push(currentString.toString());
                currentString = new StringBuilder();
                repeatCount = new StringBuilder();
            } else if ( ascii == 93 ) {
                // ]
                int count = countStack.pop();
                String str = stringStack.pop();
                currentString = new StringBuilder(
                        str + currentString.toString().repeat(count)
                );
            } else {
                // 英文字
                currentString.append(el);
            }
        }
        return currentString.toString();
    }
}
