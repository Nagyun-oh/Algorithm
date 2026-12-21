import java.util.*;


// 인덱스 전범위 추적 -> 스택
class Solution {
    public int[] solution(int[] prices) {
        
        Deque<Integer> st = new ArrayDeque<>();
        int n = prices.length;
        int[] answer = new int[n];
        
        for(int i=0;i<n;i++){
            // 스택이 비어있지 않고, 감소가 있었는지 검사
            while(!st.isEmpty() && prices[st.peek()] > prices[i]){   
                // 감소가 있었다면
                int prevIdx = st.pop();
                answer[prevIdx] = i - prevIdx;
            }
            st.push(i);
        }
        
        // 감소가 없었던 것들 처리
        while(!st.isEmpty()){
            int prevIdx = st.pop();
            answer[prevIdx] = n-1-prevIdx;
        }
        
        return answer;
    }
}