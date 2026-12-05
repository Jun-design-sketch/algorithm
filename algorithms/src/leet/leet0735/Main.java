package leet.leet0735;

import java.util.Arrays;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(Arrays.toString(main.asteroidCollision(new int[]{5, 10, -5}))); // {5, 10}
        System.out.println(Arrays.toString(main.asteroidCollision(new int[]{8, -8}))); // {}
        System.out.println(Arrays.toString(main.asteroidCollision(new int[]{10, 2, -5}))); // {10}
        System.out.println(Arrays.toString(main.asteroidCollision(new int[]{3,5,-6,2,-1,4}))); // {-6, 2, 4}
    }

    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {
            boolean alive = true;

            while (alive && !stack.empty() && stack.peek() > 0 && asteroid < 0) {
                int whichIsBigger = Integer.compare(Math.abs(stack.peek()), Math.abs(asteroid));
                if (whichIsBigger < 0) stack.pop();
                else if (whichIsBigger > 0) alive = false;
                else { stack.pop(); alive = false; }
            }

            if (alive) {
                stack.push(asteroid);
            }
        }
        return stack.stream().mapToInt(Integer::intValue).toArray();
    }

    public int[] f2asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        stack.push(asteroids[0]);
        int idx = 1;
        boolean alive = true;
        while (true) {
            boolean collideCondition = Integer.signum(stack.peek()) == 1 && Integer.signum(asteroids[idx]) == -1;
            int whichIsBigger = Integer.compare(Math.abs(stack.peek()), Math.abs(asteroids[idx]));
            if(collideCondition) {
                if(whichIsBigger < 0) { stack.pop(); }
                else if(whichIsBigger > 0) { alive = false; }
                else { stack.pop(); alive = false; }
            }

            if(alive) stack.push(asteroids[idx]);
            if(!alive) break;
            idx++;
        }
        return stack.stream().mapToInt(Integer::intValue).toArray();
    }

    public int[] f1AsteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for(int asteroid : asteroids) {
            if(stack.empty()) {
                stack.push(asteroid);
                continue;
            }
            while(true) {
                boolean collideCondition = Integer.signum(stack.peek()) == 1 && Integer.signum(asteroid) == -1;
                if(collideCondition) {
                    int justBefore = Integer.compare(Math.abs(stack.peek()), Math.abs(asteroid));
                    if(justBefore > 0) {
                        break;
                    } else if(justBefore < 0) {
                        stack.pop();
                        stack.push(asteroid);
                    } else {
                        stack.pop();
                    }
                } else {
                    stack.push(asteroid);
                    break;
                }

                if(stack.empty()) break;
                boolean checkAnotherCollide = Integer.signum(stack.peek()) == 1 && Integer.signum(asteroid) == -1;
                if(!checkAnotherCollide) break;
            }
        }
        return stack.stream().mapToInt(Integer::intValue).toArray();
    }
}
