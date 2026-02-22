import java.util.*;

class Solution22 {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && 
                   prices[i] <= prices[stack.peek()]) {
                
                int index = stack.pop();
                prices[index] = prices[index] - prices[i];
            }
            
            stack.push(i);
        }

        return prices;
    }
}