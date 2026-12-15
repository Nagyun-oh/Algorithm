import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        
        int[] answer = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(int i=0;i<prices.length;i++){
            
            while(!stack.isEmpty()
                 && prices[stack.peek()] > prices[i]){
                
                int prev = stack.pop(); 
                answer[prev] = i-prev;
            }
            stack.push(i);
        }
        
        while(!stack.isEmpty()){
            
            int prev = stack.pop();
            int time = prices.length-1-prev;
            answer[prev] = time;
        }
        
        return answer;
        
    }
}