import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        Deque<Integer> st = new ArrayDeque<>();
        
        int n = prices.length;
        int[] answer = new int[n];
        
        for(int i=0;i<n;i++){
            // 가격이 떨어진 경우
            while(!st.isEmpty() && prices[st.peek()] > prices[i]){
                int prev = st.poll();   // 초
                answer[prev] = i-prev;  // 떨어지지 않은 기간 계산
            }
            st.push(i); // 초 
        }
        
        // 가격이 떨어지지 않은 것들 처리
        while(!st.isEmpty()){
            int prev = st.poll();       // 초
            answer[prev] = n-1-prev;    // 떨어지지 않은 기간 계산
        }
        
        return answer;
    }
}

/*
- 배열 인덱스 = 초
- 배열 요소의 상태변화를 추적하므로, 스택 자료구조 사용
*/