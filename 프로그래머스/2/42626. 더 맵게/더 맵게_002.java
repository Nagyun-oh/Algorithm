import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for(int value : scoville){
            pq.offer(value);
        }
        
        int ans = 0;
        int cnt = 0;
        while(!pq.isEmpty() && pq.peek() < K){
            
            // 더 섞을 수 없는 경우
            if(pq.size() < 2){
                return -1;
            }
            
            // 기본 동작
            int first = pq.poll();
            int second = pq.poll();
            
            ans = first + (second * 2);
            pq.offer(ans);
            cnt++;
        }
        
        return cnt;
    }
}

/*
Heap
- 최소힙: 값이 들어올때마다 자동으로 오름차순 정렬
- 최대힙: 값이 들어올때마다 자동으로 내림차순 정렬
*/