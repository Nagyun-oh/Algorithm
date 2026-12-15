import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        
        List<Integer> result = new ArrayList<>();
        
        for(int i=0;i<prices.length;i++){
            int time = 0;
            boolean flag = false;
            
            for(int j=i+1;j<prices.length;j++){
                
                // 가격이 떨어지면 초값 넣기
                time++;
                if(prices[i] > prices[j]){
                    result.add(time);
                    flag = true;
                    break;
                } 
            }
            // 끝까지 떨어지지 않은 경우
            if(!flag){
                result.add(time);
            }
            
        }
        
        // List -> int[]
        int[] answer = new int[result.size()];
        for(int i=0;i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        return answer;
        
    }
}

/*
2 <= prices.length <= 100,000 이므로, 2중 반복문은 불가능함.
*/
