package leet.leet1768;

public class Second {
    public static void main(String[] args) {
        Second second = new Second();
        System.out.println(second.mergeAlternately("abc", "pqr"));
        System.out.println(second.mergeAlternately("ab", "pqrs"));
        System.out.println(second.mergeAlternately("abcd", "pq"));
    }

    public String mergeAlternately(String word1, String word2) {
        String[] chunks1 = word1.split("");
        String[] chunks2 = word2.split("");
        int loopSize = Integer.max(chunks1.length, chunks2.length);

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < loopSize; i++) {
            try {
                sb.append(chunks1[i]);
            } catch(Exception e) {}
            try {
                sb.append(chunks2[i]);
            } catch(Exception e) {}
        }

        return sb.toString();
    }
}
