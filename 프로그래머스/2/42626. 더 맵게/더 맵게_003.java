import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();        
        
        // 1) 최소힙에 스코빌 지수 모두 넣기
        for(int s : scoville){
            pq.offer(s);
        }
        
        int cnt = 0;
        
        // 2) 모든 음식의 스코빌 지수가 K 이상이 될때까지 Mix
        while(pq.peek() < K){
            
            // 섞어야되는데, 개수가 부족하여 섞을 수 없는 경우 
            if(pq.size() < 2){
                return -1;
            }
            
            // 스코빌 지수 뽑기
            int first = pq.poll();
            int second = pq.poll();
            
            // 섞기
            int mix = first + (second * 2);
            
            // 넣기
            pq.offer(mix);
            cnt++;
        }
        
        return cnt;
    }
}

/*
문제 조건:
- mix = min + (second_min * 2)
- scoville (스코빌 지수를 담은 배열)
- K (스코빌 지수)
- 모든 음식의 스코빌 지수를 K 이상으로 만들수 없는 경우: return -1

핵심:
- 가장 작은 수를 뽑아야 하므로, "최소 Heap" 사용

시퀀스:
- 1) 최소힙에 스코빌 지수 모두 넣기
- 2) 모든 음식의 스코빌 지수가 K 이상이 될때까지 Mix
*/