package leet.leet2390;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.removeStars("leet**cod*e")); // "lecoe"
        System.out.println(m.removeStars("erase*****")); // ""
    }

    public String removeStars(String s) {
        Stack<String> stack = new Stack<>();
        String[] arr = s.split("");
        // Stack -> LIFO
        // LIFO -> *
        for(String el : arr) {
            if(el.equals("*")) {
                stack.pop();
            } else {
                stack.push(el);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(String el : stack) {
            sb.append(el);
        }

        return sb.toString();
    }
}
