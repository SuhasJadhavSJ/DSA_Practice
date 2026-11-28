package Stacks;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperature {
    public static int[] dailyTemperatures(int[] temperatures){
        Deque<Integer> stack = new ArrayDeque<>();
        int result[] = new int[temperatures.length];

        for(int i=0; i<temperatures.length; i++){
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int previousIndex = stack.pop();
                result[previousIndex] = i - previousIndex;
            }
            stack.push(i);
        }

        return result;
    }
    public static void main(String[] args) {
        
    }
}
